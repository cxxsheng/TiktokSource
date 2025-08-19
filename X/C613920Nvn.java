package X;

import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Nvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613920Nvn {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LIZIZ() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C613920Nvn.LIZIZ():java.lang.Integer");
    }

    public C613920Nvn(int i) {
        this.LIZ = i;
    }

    public final void LIZ(boolean z) {
        int i;
        int i2;
        String strSubstringBefore;
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.LIZIZ;
            String str2 = "";
            if (str != null && (strSubstringBefore = StringsKt__StringsKt.substringBefore(str, "?", "")) != null) {
                str2 = strSubstringBefore;
            }
            jSONObject.putOpt("url", str2);
            int i3 = 1;
            if (this.LIZLLL) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("enable_preload_gecko", Integer.valueOf(i));
            if (this.LJ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("enable_native_prefetch", Integer.valueOf(i2));
            if (!z) {
                i3 = 0;
            }
            Result.m1866constructorimpl(jSONObject.putOpt("success", Integer.valueOf(i3)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.preprocessor.ECPreProcessor", "m", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eCEventService.logV3("ies_ecommerce_perf_preprocessor_jsb_monitor", jSONObject);
    }
}
