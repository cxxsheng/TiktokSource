package cn.ever.cloud.network_impl.api;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.network.auth.ITokenProvider;
import cn.ever.cloud.network.entity.NResponse;
import cn.ever.cloud.network.error.ServerError;
import cn.ever.cloud.support.cronet.EpCronetExceptionParser;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.ErrorCode;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.InterruptedIOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ExceptionsKt;

/* loaded from: classes6.dex */
public final class ApiExecutor {
    public static final Companion Companion = new Companion();
    public final ITokenProvider tokenProvider;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.network_impl.api.ApiExecutor", f = "ApiExecutor.kt", i = {0, 0, 0, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_12, 70}, m = "execute", n = {"this", "call", "retryCounter", "this", "call", "retryCounter"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    /* renamed from: cn.ever.cloud.network_impl.api.ApiExecutor$execute$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ApiExecutor.this.execute(null, this);
        }
    }

    public ApiExecutor(ITokenProvider tokenProvider) {
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        this.tokenProvider = tokenProvider;
    }

    private final Integer safetyToInt(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    private final boolean isRecoverableError(int i) {
        if (i != ErrorCode.CLIENT_TIMEOUT.getCode() && i != ErrorCode.CLIENT_NETWORK_CHANGED.getCode() && i != ErrorCode.CLIENT_TTNET_APP_UPLOAD_EXCEPTION.getCode() && i != ErrorCode.CLIENT_BAD_GATEWAY.getCode() && i != ErrorCode.CLIENT_INTERNAL_SERVER_ERROR.getCode() && i != ErrorCode.CLIENT_GATEWAY_TIMEOUT.getCode() && i != ErrorCode.CLIENT_SERVICE_UNAVAILABLE.getCode() && i != ErrorCode.SERVER_INTERNAL.getCode() && i != ErrorCode.SERVER_SERVER_BUS.getCode() && i != ErrorCode.SERVER_FLOW_CONTROL.getCode()) {
            return false;
        }
        return true;
    }

    private final <RESP> void checkResponse(SsResponse<RESP> ssResponse) {
        ErrorCode errorCodeFindByCode;
        Integer numSafetyToInt;
        Integer numSafetyToInt2;
        int iIntValue;
        if (ssResponse != null) {
            int iCode = ssResponse.code();
            if (ssResponse.isSuccessful()) {
                String strHeadersGet = headersGet(ssResponse, "x-code");
                if (strHeadersGet != null && (numSafetyToInt2 = safetyToInt(strHeadersGet)) != null && (iIntValue = numSafetyToInt2.intValue()) != 0) {
                    throw ServerError.Companion.fromCode(iCode, iIntValue);
                }
                RESP respBody = ssResponse.body();
                if (respBody != null) {
                    if (respBody instanceof NResponse) {
                        NResponse nResponse = (NResponse) respBody;
                        if (nResponse.code != 0) {
                            throw ServerError.Companion.fromResponse(iCode, nResponse);
                        }
                        return;
                    }
                    return;
                }
                throw ClientError.Companion.networkClientError();
            }
            if (500 > iCode) {
                if (iCode == 403) {
                    String strHeadersGet2 = headersGet(ssResponse, "x-everphoto-code");
                    Integer numSafetyToInt3 = null;
                    if (strHeadersGet2 != null && (numSafetyToInt = safetyToInt(strHeadersGet2)) != null) {
                        errorCodeFindByCode = ErrorCode.Companion.findByCode(numSafetyToInt.intValue());
                    } else {
                        errorCodeFindByCode = null;
                    }
                    if (errorCodeFindByCode != ErrorCode.SERVER_NO_AUTH) {
                        String strHeadersGet3 = headersGet(ssResponse, "x-everphoto-code");
                        if (strHeadersGet3 != null) {
                            numSafetyToInt3 = safetyToInt(strHeadersGet3);
                        }
                        LogHelper logHelper = LogHelper.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unexpected error, status code is ");
                        sb.append(iCode);
                        sb.append(" and x-everphoto-code is ");
                        sb.append(numSafetyToInt3);
                        sb.append('.');
                        logHelper.e("ApiExecutor", StringBuilderCache.release(sb));
                        throw ServerError.Companion.serverInternal(iCode);
                    }
                    throw new ServerError(iCode, errorCodeFindByCode);
                }
                if (iCode == 401) {
                    throw new ServerError(iCode, ErrorCode.SERVER_NO_AUTH);
                }
                return;
            }
            if (599 >= iCode) {
                throw ServerError.Companion.serverInternal(iCode);
            }
            return;
        }
        throw ClientError.Companion.networkClientError();
    }

    private final void monitorSuccess(String str, int i) {
        MonitorKit.INSTANCE.network("request", str, Integer.valueOf(i), "success");
    }

    private final <T> String headersGet(SsResponse<T> ssResponse, String str) {
        T next;
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "this.headers()");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Header it2 = (Header) next;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (Intrinsics.areEqual(it2.getName(), str)) {
                    break;
                }
            } else {
                next = (T) null;
                break;
            }
        }
        Header header = next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Thread] */
    public final /* synthetic */ <RESP> Object suspendCall(Call<RESP> call, Continuation<? super SsResponse<RESP>> continuation) {
        SsResponse<RESP> ssResponseExecute;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS897S0100000_13(objectRef, 10));
        try {
            objectRef.element = ThreadMethodProxy.currentThread();
            if (!call.isExecuted()) {
                ssResponseExecute = call.execute();
            } else {
                ssResponseExecute = call.m625clone().execute();
            }
            objectRef.element = null;
            Result.m1866constructorimpl(ssResponseExecute);
            cancellableContinuationImpl.resumeWith(ssResponseExecute);
        } catch (Exception e) {
            if (!(e instanceof InterruptedException) && !(e instanceof InterruptedIOException)) {
                Object objCreateFailure = ResultKt.createFailure(EpCronetExceptionParser.INSTANCE.toEpError(e));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuationImpl.resumeWith(objCreateFailure);
            } else {
                LogHelper logHelper = LogHelper.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(call);
                sb.append(" is cancelled");
                logHelper.i("ApiExecutor", StringBuilderCache.release(sb));
                Object objCreateFailure2 = ResultKt.createFailure(ExceptionsKt.CancellationException("call has been cancelled", e));
                Result.m1866constructorimpl(objCreateFailure2);
                cancellableContinuationImpl.resumeWith(objCreateFailure2);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:12))(0)|7|(1:(1:(1:11)(2:13|14))(7:15|72|29|30|(1:32)(1:34)|33|71))(2:16|(1:22)(2:20|21))|74|23|(1:25)(1:37)|26|(2:28|70)|30|(0)(0)|33|71) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d8, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[Catch: EpError -> 0x00d8, TryCatch #1 {EpError -> 0x00d8, blocks: (B:23:0x0068, B:25:0x0079, B:26:0x007d), top: B:74:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5 A[Catch: EpError -> 0x00d4, TryCatch #0 {EpError -> 0x00d4, blocks: (B:30:0x009a, B:32:0x00c5, B:33:0x00c9, B:29:0x0097), top: B:72:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0138  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0186 -> B:74:0x0068). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <RESP> java.lang.Object execute(com.bytedance.retrofit2.Call<RESP> r14, kotlin.coroutines.Continuation<? super RESP> r15) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.network_impl.api.ApiExecutor.execute(com.bytedance.retrofit2.Call, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void monitorError(String str, int i, String str2) {
        MonitorKit.INSTANCE.network("request", str, Integer.valueOf(i), str2);
    }
}
