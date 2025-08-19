package X;

import bolts.Task;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2217781BkL implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final JSONObject b;
    public final C2217771BkK c;
    public final Task<TranscodingResponse> d;
    public final String e;
    public final String f;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2217781BkL.run():void");
    }

    public RunnableC2217781BkL(String originUrl, JSONObject jSONObject, C2217771BkK latch, Task<TranscodingResponse> apiResponse, String novalScript, String normalScript) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(latch, "latch");
        Intrinsics.checkNotNullParameter(apiResponse, "apiResponse");
        Intrinsics.checkNotNullParameter(novalScript, "novalScript");
        Intrinsics.checkNotNullParameter(normalScript, "normalScript");
        this.a = originUrl;
        this.b = jSONObject;
        this.c = latch;
        this.d = apiResponse;
        this.e = novalScript;
        this.f = normalScript;
    }
}
