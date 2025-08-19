package X;

import Y.ACListenerS542S0100000_15;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSX {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final MusicPanel LJ() {
        KtvCoreController value;
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL()) {
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ == null) {
                return null;
            }
            return (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) c307620BuvLIZIZ.Zk1());
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1() && (value = C0PWP.LJI().nl1().getValue()) != null && value.LJIIIIZZ != null) {
            KtvCoreController value2 = C0PWP.LJI().nl1().getValue();
            if (value2 == null) {
                return null;
            }
            return value2.LJIIIIZZ;
        }
        return C269950AbG.LIZ(C0PWP.LJI());
    }

    @JvmStatic
    public static final long LIZJ() {
        C0PVZ curState;
        C0PWA c0pwa;
        C0PVZ curState2;
        C0PWB c0pwb;
        C0PWD c0pwd;
        MusicPanel musicPanel;
        MusicPanel musicPanel2;
        KtvMusic music;
        C0PWD c0pwd2;
        Long lLJ;
        KtvContext.L1.getClass();
        long jVm = 0;
        KtvMusic music2 = null;
        if (C0PWP.LJI().Fl1()) {
            KtvMusic.Companion companion = KtvMusic.I;
            MusicPanel musicPanelLJ = LJ();
            if (musicPanelLJ != null) {
                music2 = musicPanelLJ.getMusic();
            }
            KtvCoreController value = C0PWP.LJI().nl1().getValue();
            if (value != null && (lLJ = value.LJ()) != null) {
                jVm = lLJ.longValue();
            }
            return companion.getRealProgress(music2, jVm);
        }
        InterfaceC649360PSh value2 = C0PWP.LJI().ol1().getValue();
        if (value2 != null) {
            curState = value2.getCurState();
        } else {
            curState = null;
        }
        if (curState instanceof C0PWA) {
            c0pwa = (C0PWA) curState;
        } else {
            c0pwa = null;
        }
        InterfaceC649360PSh value3 = C0PWP.LJI().ol1().getValue();
        if (value3 != null) {
            curState2 = value3.getCurState();
        } else {
            curState2 = null;
        }
        if (curState2 instanceof C0PWB) {
            c0pwb = (C0PWB) curState2;
        } else {
            c0pwb = null;
        }
        if (((c0pwa != null && (c0pwd = c0pwa.LIZLLL) != null) || (c0pwb != null && (c0pwd = c0pwb.LIZJ) != null)) && c0pwd.LIZ != 0) {
            if ((c0pwa != null && (c0pwd2 = c0pwa.LIZLLL) != null) || (c0pwb != null && (c0pwd2 = c0pwb.LIZJ) != null)) {
                jVm = c0pwd2.LIZ;
            }
        } else {
            InterfaceC649360PSh value4 = C0PWP.LJI().ol1().getValue();
            if (value4 != null) {
                jVm = value4.Vm();
            }
        }
        KtvMusic.Companion companion2 = KtvMusic.I;
        if (c0pwa != null && (musicPanel2 = c0pwa.LIZIZ) != null && (music = musicPanel2.getMusic()) != null) {
            music2 = music;
        } else if (c0pwb != null && (musicPanel = c0pwb.LIZIZ) != null) {
            music2 = musicPanel.getMusic();
        }
        return companion2.getRealProgress(music2, jVm);
    }

    @JvmStatic
    public static final long LIZLLL() {
        long currentMusicDuration;
        KtvCoreController value;
        Long lLJFF;
        Long lLJFF2;
        MusicPanel musicPanel;
        C307620Buv.f.getClass();
        KtvMusic music = null;
        if (C269530Aaa.LIZLLL()) {
            KtvMusic.Companion companion = KtvMusic.I;
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ != null && (musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) c307620BuvLIZIZ.Zk1())) != null) {
                music = musicPanel.getMusic();
            }
            currentMusicDuration = companion.getCurrentMusicDuration(music);
        } else {
            KtvContext.L1.getClass();
            if (C0PWP.LJI().Fl1() && (value = C0PWP.LJI().nl1().getValue()) != null && (lLJFF = value.LJFF()) != null && lLJFF.longValue() != 0) {
                KtvCoreController value2 = C0PWP.LJI().nl1().getValue();
                if (value2 == null || (lLJFF2 = value2.LJFF()) == null) {
                    return 0L;
                }
                return lLJFF2.longValue();
            }
            KtvMusic.Companion companion2 = KtvMusic.I;
            MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
            if (musicPanelLIZ != null) {
                music = musicPanelLIZ.getMusic();
            }
            currentMusicDuration = companion2.getCurrentMusicDuration(music);
        }
        return 1000 * currentMusicDuration;
    }

    @JvmStatic
    public static final boolean LIZ(MusicPanel musicPanel) {
        KtvMusic music;
        MusicPanel musicPanelLIZ;
        KtvMusic music2;
        KtvMusic music3;
        KtvContext.L1.getClass();
        MusicPanel musicPanelLIZ2 = C269950AbG.LIZ(C0PWP.LJI());
        Long lValueOf = null;
        if (musicPanelLIZ2 != null && (music3 = musicPanelLIZ2.getMusic()) != null) {
            lValueOf = Long.valueOf(music3.LJIILIIL());
        }
        if (lValueOf == null || musicPanel == null || (music = musicPanel.getMusic()) == null || Long.valueOf(music.LJIILIIL()) == null || (musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI())) == null || (music2 = musicPanelLIZ.getMusic()) == null || music2.LJIILIIL() != musicPanel.getMusic().LJIILIIL()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(MusicPanel musicPanel) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        OrderInfo orderInfo = musicPanel.getOrderInfo();
        String currentUserIdStr = null;
        if (orderInfo != null && (interactiveSongUserInfo = orderInfo.topUser) != null && interactiveSongUserInfo.getIdString() != null && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && iMiddlewareUserCenterUser.getCurrentUserIdStr() != null) {
            OrderInfo orderInfo2 = musicPanel.getOrderInfo();
            if (orderInfo2 != null && (interactiveSongUserInfo2 = orderInfo2.topUser) != null) {
                idString = interactiveSongUserInfo2.getIdString();
            } else {
                idString = null;
            }
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser2.getCurrentUserIdStr();
            }
            if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJI(Context context, boolean z, int i) {
        String strLJJIII;
        String strLJJIII2;
        if ((i & 4) != 0) {
            z = false;
        }
        C298690BgW.f.getClass();
        if (C271160AdD.LIZLLL()) {
            if (C271160AdD.LJ() && C270760AcZ.LJIIIIZZ()) {
                return;
            }
            KtvContext.L1.getClass();
            if (!C0PWP.LIZLLL() && !C271160AdD.LIZJ() && !z) {
                return;
            }
            PluginProperty<Boolean> pluginProperty = C0C07.LJJIIJZLJL;
            if (pluginProperty.LIZ().booleanValue()) {
                return;
            }
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            if (C0PWP.LIZLLL()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e65);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e66);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            } else if (!C271160AdD.LIZJ() && !z) {
                strLJJIII = "";
                strLJJIII2 = "";
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e56);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e64);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            }
            Activity activityLIZ = C1295704vQ.LIZ(context);
            if (activityLIZ == null || activityLIZ.isFinishing() || context == null) {
                return;
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZJ = strLJJIII;
            c297850BfA.LIZLLL = strLJJIII2;
            c297850BfA.LJIIJ = false;
            c297850BfA.LJIIJJI = false;
            builder.LJ(16.0f);
            builder.LIZIZ(0, R.string.__res_0x7f119a57, new ACListenerS542S0100000_15(null, 6));
            builder.LIZLLL(0, true);
            LiveDialog liveDialogLIZ = builder.LIZ();
            if (liveDialogLIZ == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
        }
    }

    @JvmStatic
    public static final LiveDialog LJFF(Context context, String title, String content, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        if (context == null) {
            return null;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZJ = title;
        c297850BfA.LIZLLL = content;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LJ(16.0f);
        builder.LIZIZ(0, R.string.__res_0x7f119414, new ACListenerS542S0100000_15(function0, 7));
        builder.LIZLLL(0, true);
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS542S0100000_15(function02, 8));
        return builder.LIZ();
    }
}
