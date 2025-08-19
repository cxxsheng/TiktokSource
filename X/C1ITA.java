package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_friends_text_mend_v1")
/* renamed from: X.1ITA, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITA {
    public static final C1ITA LIZ = new C1ITA();

    @Group(isDefault = true, value = "对照组")
    public static final C1ITB LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;

    static {
        String strLJII;
        String strLIZLLL;
        String strLJFF;
        String strLJI;
        String strLIZJ;
        String strLJ = null;
        String strLIZIZ = null;
        C1ITB c1itb = new C1ITB(true, "开启消息通知", "及时接收对方消息", "开启", "开启消息通知，及时接收对方消息", "去开启", "可能认识的人", "互关的人", "你与互相关注的人可在分享栏和聊天页查看对方近期在线状态，可在「设置」-「隐私设置」中关闭自己的在线状态。");
        LIZIZ = c1itb;
        try {
            C1ITB c1itb2 = (C1ITB) SettingsManager.getInstance().getValueSafely("im_friends_text_mend_v1", C1ITB.class, c1itb);
            if (c1itb2 != null) {
                c1itb = c1itb2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImFriendsTextMendSettingV1", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1itb = LIZIZ;
        }
        c1itb.getClass();
        C1ITA c1ita = LIZ;
        String strLJIIIIZZ = null;
        if (c1itb.LIZ() && c1ita != null) {
            strLJII = c1itb.LJII();
        } else {
            strLJII = null;
        }
        LIZJ = strLJII;
        if (c1itb.LIZ() && c1ita != null) {
            strLIZLLL = c1itb.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        LIZLLL = strLIZLLL;
        if (c1itb.LIZ() && c1ita != null) {
            strLJFF = c1itb.LJFF();
        } else {
            strLJFF = null;
        }
        LJ = strLJFF;
        if (c1itb.LIZ() && c1ita != null) {
            strLJI = c1itb.LJI();
        } else {
            strLJI = null;
        }
        LJFF = strLJI;
        if (c1itb.LIZ() && c1ita != null) {
            strLJ = c1itb.LJ();
        }
        LJI = strLJ;
        if (strLJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJI);
            sb.append("  {{1}}");
            StringBuilderCache.release(sb);
        }
        LJII = strLJ;
        if (c1itb.LIZ() && c1ita != null) {
            strLIZJ = c1itb.LIZJ();
        } else {
            strLIZJ = null;
        }
        LJIIIIZZ = strLIZJ;
        if (c1itb.LIZ() && c1ita != null) {
            strLIZIZ = c1itb.LIZIZ();
        }
        LJIIIZ = strLIZIZ;
        if (c1itb.LIZ() && c1ita != null) {
            strLJIIIIZZ = c1itb.LJIIIIZZ();
        }
        LJIIJ = strLJIIIIZZ;
    }
}
