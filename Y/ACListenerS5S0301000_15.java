package Y;

import X.C0C7H;
import X.C0XNL;
import X.C659990Pnu;
import X.InterfaceC649100PRh;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.view.adapter.SoloMvListVh;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ACListenerS5S0301000_15 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS5S0301000_15 aCListenerS5S0301000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S0301000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0301000_15.class.getName());
            LIZ$0(aCListenerS5S0301000_15, view);
        }
    }

    public static final void onClick$1(ACListenerS5S0301000_15 aCListenerS5S0301000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S0301000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0301000_15.class.getName());
            LIZ$1(aCListenerS5S0301000_15, view);
        }
    }

    public static void LIZ$0(ACListenerS5S0301000_15 aCListenerS5S0301000_15, View view) {
        String simpleName;
        SoloMvListVh soloMvListVh = (SoloMvListVh) aCListenerS5S0301000_15.l0;
        if (soloMvListVh.b == null) {
            soloMvListVh.a.LIZLLL(aCListenerS5S0301000_15.i3, (C659990Pnu) aCListenerS5S0301000_15.l1);
            View view2 = ((SoloMvListVh) aCListenerS5S0301000_15.l0).c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ((SoloMvListVh) aCListenerS5S0301000_15.l0).j2();
            if (!((SoloMvListVh) aCListenerS5S0301000_15.l0).a.LIZJ((KtvMVInfo) aCListenerS5S0301000_15.l2)) {
                ((SoloMvListVh) aCListenerS5S0301000_15.l0).i2();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0301000_15.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.ada.SoloMvListVh$bind$3", "com_bytedance_android_live_ktv_common_view_adapter_SoloMvListVh$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS5S0301000_15 aCListenerS5S0301000_15, View view) {
        String str;
        String idString;
        String simpleName;
        InteractiveSongUserInfo interactiveSongUserInfo;
        if (aCListenerS5S0301000_15.i3 == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f119e77);
        } else {
            ((InterfaceC649100PRh) aCListenerS5S0301000_15.l0).LIZ((MusicPanel) aCListenerS5S0301000_15.l1);
        }
        if (((KtvRoomSelectedMusicViewHolder) aCListenerS5S0301000_15.l2).t2()) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                str = "guest";
            } else {
                str = "user";
            }
        }
        String strLJIJJ = ((MusicPanel) aCListenerS5S0301000_15.l1).getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        long jLJIILIIL = ((MusicPanel) aCListenerS5S0301000_15.l1).getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = ((MusicPanel) aCListenerS5S0301000_15.l1).getMusic().LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        String strLIZLLL = KSongOrderSongUtilKt.LIZLLL((MusicPanel) aCListenerS5S0301000_15.l1);
        String artistIdsString = ((MusicPanel) aCListenerS5S0301000_15.l1).getArtistIdsString();
        String strLJIIJ = ((MusicPanel) aCListenerS5S0301000_15.l1).getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        KtvLoggerHelper.LJJJJLL("sticky", strLJIJJ, jLJIILIIL, idString, str, strLIZLLL, artistIdsString, strLJIIJ, Intrinsics.areEqual(((MusicPanel) aCListenerS5S0301000_15.l1).isFromPlayAll(), Boolean.TRUE), null, (MusicPanel) aCListenerS5S0301000_15.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0301000_15.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.di.selected.KtvRoomSelectedMusicViewHolder$updateState$2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_dialog_selected_KtvRoomSelectedMusicViewHolder$updateState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S0301000_15(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
