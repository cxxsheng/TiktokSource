package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* renamed from: X.0Hgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451740Hgn {
    public int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final JSONObject LJ;
    public String LJFF;
    public String LJI;

    public final String toString() {
        if (this.LJ == null) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(this.LJFF)) {
                this.LJ.put(Scene.SCENE_SERVICE, this.LJFF);
            }
            if (!TextUtils.isEmpty(this.LJI)) {
                this.LJ.put("branch_scene", this.LJI);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.mo.RedbadgeBody", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            C450470Hek.LIZ("RedbadgeBody", O.C("error when toString:", th.getLocalizedMessage()));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C451740Hgn(org.json.JSONObject r6) {
        /*
            r5 = this;
            r5.<init>()
            r5.LJ = r6
            java.lang.String r0 = "content"
            java.lang.String r1 = r6.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L25
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L19
            r0 = -1
            if (r1 == r0) goto L2b
            goto L29
        L19:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.pul.ut.PullUtil"
            java.lang.String r0 = "fromStringToInt"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L25:
            r0 = 0
            r5.LIZ = r0
            goto L2d
        L29:
            if (r1 <= 0) goto L25
        L2b:
            r5.LIZ = r1
        L2d:
            java.lang.String r0 = "rule_id"
            long r0 = r6.optLong(r0)
            r5.LIZIZ = r0
            java.lang.String r0 = "allow_reuse"
            int r0 = r6.optInt(r0)
            r5.LIZLLL = r0
            java.lang.String r0 = "scene"
            java.lang.String r0 = r6.optString(r0)
            r5.LJFF = r0
            java.lang.String r0 = "branch_scene"
            java.lang.String r0 = r6.optString(r0)
            r5.LJI = r0
            java.lang.String r0 = "show_interval_after_background_in_second"
            long r0 = r6.optLong(r0)
            r5.LIZJ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C451740Hgn.<init>(org.json.JSONObject):void");
    }
}
