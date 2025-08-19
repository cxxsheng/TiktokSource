package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* renamed from: X.0ig7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255920ig7 extends AbstractC1249960iWV<C1255890ig4> {
    public String LJIIJ;
    public final AtomicBoolean LJIIJJI;
    public String LJIIL;
    public final AtomicBoolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Request LJIILLIIL;
    public final Response LJIIZILJ;

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIIZZ() {
        return (Map) this.LJIILJJIL.getValue();
    }

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIZ() {
        return (Map) this.LJIILL.getValue();
    }

    @Override // X.InterfaceC1242370iKG
    public final Object getExtra(String str) {
        return null;
    }

    @Override // X.InterfaceC1242590iKc
    public final Map<String, List<String>> LJ() {
        return LJIIIZ();
    }

    @Override // X.InterfaceC1242310iKA
    public final Map<String, List<String>> getRequestHeaders() {
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZ() {
        String strMethod = this.LJIILLIIL.method();
        Intrinsics.checkExpressionValueIsNotNull(strMethod, "request.method()");
        return strMethod;
    }

    @Override // X.InterfaceC1242590iKc
    public final String LIZLLL() {
        String strMessage;
        Response response = this.LJIIZILJ;
        if (response != null && (strMessage = response.message()) != null) {
            return strMessage;
        }
        return "";
    }

    @Override // X.InterfaceC1242590iKc
    public final Integer getStatusCode() {
        Response response = this.LJIIZILJ;
        if (response != null) {
            return Integer.valueOf(response.code());
        }
        return null;
    }

    @Override // X.InterfaceC1242590iKc
    public final String LJFF() {
        if (this.LJIIZILJ == null) {
            return "";
        }
        if (this.LJIILIIL.compareAndSet(false, true)) {
            this.LJIIL = null;
        }
        String str = this.LJIIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZJ() {
        Object objCreateFailure;
        if (this.LJIILLIIL.body() != null) {
            if (this.LJIIJJI.compareAndSet(false, true)) {
                try {
                    objCreateFailure = LJIIL();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ok.v2.OkHttpNetworkCallData", "getRequestBody", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                this.LJIIJ = (String) objCreateFailure;
            }
            String str = this.LJIIJ;
            if (str != null) {
                return str;
            }
            return "";
        }
        return "";
    }

    public final String LJIIL() {
        MediaType mediaTypeContentType;
        RequestBody requestBodyBody = this.LJIILLIIL.body();
        if (requestBodyBody != null) {
            mediaTypeContentType = requestBodyBody.contentType();
        } else {
            mediaTypeContentType = null;
        }
        if (!C1255930ig8.LIZ(mediaTypeContentType)) {
            return null;
        }
        Buffer buffer = new Buffer();
        try {
            RequestBody requestBodyBody2 = this.LJIILLIIL.newBuilder().build().body();
            if (requestBodyBody2 != null) {
                requestBodyBody2.writeTo(buffer);
            }
            String utf8 = buffer.readUtf8();
            CloseableKt.closeFinally(buffer, null);
            return utf8;
        } finally {
            th = th;
        }
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJ(String str) {
        this.LJIIJ = str;
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJJI(String str) {
        this.LJIIL = str;
    }

    public C1255920ig7(Request request, Response response) {
        C1255890ig4 c1255890ig4 = new C1255890ig4();
        String string = request.url().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "request.url().toString()");
        super(c1255890ig4, "okhttp", string);
        this.LJIILLIIL = request;
        this.LJIIZILJ = response;
        this.LJIIJJI = new AtomicBoolean();
        this.LJIILIIL = new AtomicBoolean();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 103));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 104));
    }
}
