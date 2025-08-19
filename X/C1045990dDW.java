package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0dDW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045990dDW {
    public static final C1045990dDW LIZIZ = new C1045990dDW();
    public C1046030dDa LIZ;

    public final C1046030dDa LIZ() {
        C1046030dDa c1046030dDa = this.LIZ;
        if (c1046030dDa != null) {
            return c1046030dDa;
        }
        try {
            this.LIZ = (C1046030dDa) SettingsManager.getInstance().getValue("mutual_friend_comment", C1046030dDa.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.mut4", "gmut2fri1com1str5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.LIZ == null) {
            C1046030dDa c1046030dDa2 = new C1046030dDa();
            this.LIZ = c1046030dDa2;
            c1046030dDa2.LIZ = "作品下评论仅允许好友间互相可见";
            c1046030dDa2.LIZIZ = "开启后，你作品下的评论将只有评论者、评论者的好友和你可见。";
            c1046030dDa2.LIZJ = "设置评论仅好友间互相可见";
            c1046030dDa2.LIZLLL = "前往隐私设置";
            c1046030dDa2.LJ = "当前评论仅好友间互相可见";
            c1046030dDa2.LJFF = "因作者设置，你只能看到朋友的评论哦";
        }
        return this.LIZ;
    }
}
