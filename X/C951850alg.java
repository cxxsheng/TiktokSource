package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0alg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951850alg {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!C1569510qpu.LIZIZ(awemeRawAdLIZIZ) || (context instanceof IMainActivity) || !(context instanceof AnonymousClass1463)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r4, org.json.JSONObject r5) {
        /*
            java.lang.String r3 = "ad_extra_data"
            if (r5 == 0) goto La
            java.lang.String r2 = r5.optString(r3)     // Catch: java.lang.Throwable -> L48
            if (r2 != 0) goto Lc
        La:
            java.lang.String r2 = ""
        Lc:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L25
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r1.<init>()     // Catch: java.lang.Throwable -> L48
        L17:
            java.lang.String r2 = "event"
            java.lang.String r0 = "interactive_assistant_card"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "enter_from"
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.main.IMainActivity     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L2d
            goto L2b
        L25:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L48
            goto L17
        L2b:
            r0 = 1
            goto L34
        L2d:
            boolean r0 = r4 instanceof X.AnonymousClass1463     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L33
            r0 = 2
            goto L34
        L33:
            r0 = 0
        L34:
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L48
            if (r5 == 0) goto L3a
            goto L3c
        L3a:
            r0 = 0
            goto L44
        L3c:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Throwable -> L48
            org.json.JSONObject r0 = r5.put(r3, r0)     // Catch: java.lang.Throwable -> L48
        L44:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L48
            return
        L48:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.ut.aii"
            java.lang.String r2 = "puaicarpar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C951850alg.LIZIZ(android.content.Context, org.json.JSONObject):void");
    }
}
