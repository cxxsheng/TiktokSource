package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedErrorCodeOpt;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.MonitorError;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1AZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2185741AZl {
    public int LIZ;
    public long LIZIZ;
    public int LIZLLL;
    public int LJFF;
    public long LJIIIZ;
    public int LJIIJ;
    public int LJIIL;
    public boolean LJIILIIL;
    public String LIZJ = "";
    public String LJ = "";
    public String LJI = "";
    public String LJII = "";
    public int LJIIIIZZ = -1;
    public String LJIIJJI = "";
    public long LJIILJJIL = -1;

    public abstract Map<String, Object> LIZ(int i);

    public abstract void LJFF(C1AZO c1azo);

    public abstract void LJI(C1B45 c1b45);

    public final void LIZIZ(final C09I5<MLViewChannelResponse> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        final Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LIZJ(new C1AZO(result, mapEmptyMap) { // from class: X.1AZM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((MLViewChannelResponse) ResultKt.LIZJ(result), result, mapEmptyMap);
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(mapEmptyMap, "extra");
            }
        });
    }

    public final void LJ(C1B45 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        LJI(requestParams);
        this.LIZIZ = System.currentTimeMillis();
        this.LIZLLL = requestParams.LIZIZ;
        this.LJIILIIL = requestParams.LJII;
        this.LJIILJJIL = C21331418Td.LJ();
        this.LJFF = !(requestParams instanceof OutFlowParams) ? 1 : 0;
        this.LJI = requestParams.LJFF.getValue();
        this.LJIIIIZZ = requestParams.LJI;
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    public final void LIZJ(C1AZO c1azo) {
        int i;
        String str;
        String strLJJLIIIJLJLI;
        int count;
        LogPbBean logPb;
        String imprId;
        String strLJJLIIIJLJLI2;
        int count2;
        LogPbBean logPb2;
        String imprId2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LJFF(c1azo);
        String str2 = "";
        if (((Boolean) MLChannelFeedErrorCodeOpt.LIZ.getValue()).booleanValue()) {
            C09I5<?> c09i5 = c1azo.LIZIZ;
            this.LJIIIZ = System.currentTimeMillis() - this.LIZIZ;
            if (c09i5 instanceof C09I9) {
                MLViewChannelResponse mLViewChannelResponse = c1azo.LIZ;
                if (mLViewChannelResponse == null || (strLJJLIIIJLJLI2 = mLViewChannelResponse.LJJLIIIJLJLI()) == null) {
                    strLJJLIIIJLJLI2 = "";
                }
                this.LIZJ = strLJJLIIIJLJLI2;
                MLViewChannelResponse mLViewChannelResponse2 = c1azo.LIZ;
                if (mLViewChannelResponse2 != null && (logPb2 = mLViewChannelResponse2.getLogPb()) != null && (imprId2 = logPb2.getImprId()) != null) {
                    str2 = imprId2;
                }
                this.LJ = str2;
                MLViewChannelResponse mLViewChannelResponse3 = c1azo.LIZ;
                if (mLViewChannelResponse3 != null) {
                    count2 = mLViewChannelResponse3.getCount();
                } else {
                    count2 = 0;
                }
                this.LJIIL = count2;
                this.LIZ = 0;
                if (count2 == 0) {
                    MonitorError monitorError = MonitorError.EMPTY_LIST_ERROR;
                    this.LJIIJ = monitorError.getCode();
                    this.LJIIJJI = monitorError.getMessage();
                }
            } else if (c09i5 instanceof C09IA) {
                this.LIZ = 1;
                C09IA c09ia = (C09IA) c09i5;
                BaseResponse baseResponse = c09ia.LIZJ;
                if (baseResponse != null) {
                    this.LJIIJ = baseResponse.status_code;
                    String str3 = baseResponse.status_msg;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    this.LJIIJJI = str2;
                } else {
                    LJII(c09ia.LIZIZ, true);
                }
            }
            LJIIIIZZ(c1azo);
            return;
        }
        C09I5<?> c09i52 = c1azo.LIZIZ;
        this.LJIIIZ = System.currentTimeMillis() - this.LIZIZ;
        if (c09i52 instanceof C09I9) {
            MLViewChannelResponse mLViewChannelResponse4 = c1azo.LIZ;
            if (mLViewChannelResponse4 == null || (strLJJLIIIJLJLI = mLViewChannelResponse4.LJJLIIIJLJLI()) == null) {
                strLJJLIIIJLJLI = "";
            }
            this.LIZJ = strLJJLIIIJLJLI;
            MLViewChannelResponse mLViewChannelResponse5 = c1azo.LIZ;
            if (mLViewChannelResponse5 != null && (logPb = mLViewChannelResponse5.getLogPb()) != null && (imprId = logPb.getImprId()) != null) {
                str2 = imprId;
            }
            this.LJ = str2;
            MLViewChannelResponse mLViewChannelResponse6 = c1azo.LIZ;
            if (mLViewChannelResponse6 != null) {
                count = mLViewChannelResponse6.getCount();
            } else {
                count = 0;
            }
            this.LJIIL = count;
            this.LIZ = 0;
        } else if (c09i52 instanceof C09IA) {
            BaseResponse baseResponse2 = ((C09IA) c09i52).LIZJ;
            if (baseResponse2 != null) {
                i = baseResponse2.status_code;
            } else {
                i = -1;
            }
            this.LJIIJ = i;
            if (baseResponse2 != null && (str = baseResponse2.status_msg) != null) {
                str2 = str;
            }
            this.LJIIJJI = str2;
            this.LIZ = 1;
        }
        LJIIIIZZ(c1azo);
    }

    public final void LJIIIIZZ(C1AZO c1azo) {
        String str;
        RelatedFeedExtraStruct relatedFeedExtraStructLJJLIIIJLLLLLLLZ;
        RelatedFeedExtraStruct relatedFeedExtraStructLJJLIIIJLLLLLLLZ2;
        String str2;
        Object objCreateFailure;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Integer num;
        Integer num2;
        Integer num3;
        C2185751AZm c2185751AZm = new C2185751AZm();
        MLViewChannelResponse mLViewChannelResponse = c1azo.LIZ;
        if (mLViewChannelResponse != null && (relatedFeedExtraStructLJJLIIIJLLLLLLLZ2 = mLViewChannelResponse.LJJLIIIJLLLLLLLZ()) != null && (str2 = relatedFeedExtraStructLJJLIIIJLLLLLLLZ2.clientMonitor) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Object objOpt = jSONObject.opt("total_cost");
                if ((objOpt instanceof Integer) && (num3 = (Integer) objOpt) != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = -1;
                }
                c2185751AZm.LIZ = iIntValue;
                Object objOpt2 = jSONObject.opt("pack_cost");
                if ((objOpt2 instanceof Integer) && (num2 = (Integer) objOpt2) != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = -1;
                }
                c2185751AZm.LIZIZ = iIntValue2;
                Object objOpt3 = jSONObject.opt("sort_cost");
                if ((objOpt3 instanceof Integer) && (num = (Integer) objOpt3) != null) {
                    iIntValue3 = num.intValue();
                } else {
                    iIntValue3 = -1;
                }
                c2185751AZm.LIZJ = iIntValue3;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.se.mon.net44", "senneteve7", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = kotlin.ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        Map<String, Object> mapLIZ = LIZ(this.LIZ);
        HashMap map = new HashMap(c1azo.LIZJ);
        map.putAll(mapLIZ);
        map.put("last_pull_type", this.LJII);
        int i = this.LIZ;
        int i2 = this.LJIIJ;
        String str3 = this.LJIIJJI;
        String str4 = this.LJ;
        int i3 = this.LIZLLL;
        String str5 = this.LIZJ;
        int i4 = this.LJFF;
        int i5 = this.LJIIL;
        long j = this.LJIIIZ;
        boolean z = this.LJIILIIL;
        int i6 = c2185751AZm.LIZ;
        int i7 = c2185751AZm.LIZIZ;
        int i8 = c2185751AZm.LIZJ;
        MLViewChannelResponse mLViewChannelResponse2 = c1azo.LIZ;
        if (mLViewChannelResponse2 == null || (relatedFeedExtraStructLJJLIIIJLLLLLLLZ = mLViewChannelResponse2.LJJLIIIJLLLLLLLZ()) == null || (str = relatedFeedExtraStructLJJLIIIJLLLLLLLZ.respFrom) == null) {
            str = "";
        }
        C2203141B4j.LJ(i, i2, str3, str4, i3, str5, i4, i5, j, z, i6, i7, i8, str, this.LJI, this.LJIIIIZZ, -1L, this.LJIILJJIL, PageMonitor.LJJII ? 1 : 0, map);
        this.LIZ = 0;
        this.LIZIZ = 0L;
        this.LIZJ = "";
        this.LIZLLL = 0;
        this.LJ = "";
        this.LJFF = 0;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0;
        this.LJIIJJI = "";
        this.LJIIL = 0;
        this.LJII = this.LJI;
        this.LJI = "";
        this.LJIIIIZZ = -1;
    }

    public final void LJII(Throwable th, boolean z) {
        String strLIZ;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            this.LJIIJ = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
            this.LJIIJJI = errorMsg;
            return;
        }
        if (th instanceof IllegalArgumentException) {
            MonitorError monitorError = MonitorError.DATA_PROCESSING_ERROR;
            this.LJIIJ = monitorError.getCode();
            this.LJIIJJI = monitorError.getMessage();
            return;
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            int statusCode = cronetIOException.getStatusCode();
            if (statusCode == 0) {
                statusCode = cronetIOException.getCronetInternalErrorCode();
            }
            this.LJIIJ = statusCode;
            this.LJIIJJI = MonitorError.RESPONSE_HTTP_CODE_ERROR.getMessage();
            return;
        }
        if (th instanceof NetworkNotAvailabeException) {
            MonitorError monitorError2 = MonitorError.NETWORK_NOT_AVAILABLE;
            this.LJIIJ = monitorError2.getCode();
            this.LJIIJJI = monitorError2.getMessage();
            return;
        }
        this.LJIIJ = -C2178201A6l.LIZIZ(th, null);
        String message = th.getMessage();
        if (message == null || (strLIZ = StringExtKt.LIZ(CameraPositionSearchWaitTime.DEFAULT, message)) == null) {
            strLIZ = "";
        }
        this.LJIIJJI = strLIZ;
        if (this.LJIIJ != -1 || !z || th.getCause() == null) {
            return;
        }
        Throwable cause = th.getCause();
        Intrinsics.checkNotNull(cause);
        LJII(cause, false);
    }

    public final void LIZLLL(final MLViewChannelResponse mLViewChannelResponse, final C09I5<?> result, final Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZJ(new C1AZO(mLViewChannelResponse, result, extra) { // from class: X.1AZN
            {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }
        });
    }
}
