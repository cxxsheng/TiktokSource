package Y;

import X.AnonymousClass0567;
import X.C0XNL;
import X.C1118050f5k;
import X.C1432250nGW;
import X.C1432420nGn;
import X.C19UQ;
import X.C21379918ew;
import X.C21590619Uv;
import X.C21591019Uz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class ACListenerS0S0401000_2 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0401000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0401000_2.class.getName());
            LIZ$0(aCListenerS0S0401000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0401000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0401000_2.class.getName());
            LIZ$1(aCListenerS0S0401000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0401000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0401000_2.class.getName());
            LIZ$2(aCListenerS0S0401000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S0401000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0401000_2.class.getName());
            LIZ$3(aCListenerS0S0401000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        String simpleName;
        C1432250nGW.LJJII((C1432250nGW) aCListenerS0S0401000_2.l0, aCListenerS0S0401000_2.i4, (CharSequence) aCListenerS0S0401000_2.l1, (C1432420nGn) aCListenerS0S0401000_2.l2, (LoadingStatusView) aCListenerS0S0401000_2.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0401000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerComposerPageAdapterKt$generateNormalPageView$2", "com_bytedance_android_live_effect_sticker_ui_LiveStickerComposerPageAdapterKt$generateNormalPageView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        String simpleName;
        String strLIZ;
        aCListenerS0S0401000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            ((Function0) aCListenerS0S0401000_2.l0).invoke();
            C1118050f5k c1118050f5k = (C1118050f5k) aCListenerS0S0401000_2.l1;
            if (c1118050f5k != null && (strLIZ = c1118050f5k.LIZ()) != null) {
                C21379918ew.LIZJ(aCListenerS0S0401000_2.i4, (Boolean) aCListenerS0S0401000_2.l2, "get_reward");
                SmartRouter.buildRoute((Context) aCListenerS0S0401000_2.l3, strLIZ).open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0401000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.ada.RedPacketReceivedAdapter$RedPacketReceivedVH$initListener$2", "com_ss_android_ugc_aweme_base_redpacket_adapter_RedPacketReceivedAdapter$RedPacketReceivedVH$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0401000_2.l0)) {
            C21591019Uz c21591019Uz = (C21591019Uz) aCListenerS0S0401000_2.l1;
            C19UQ c19uq = (C19UQ) aCListenerS0S0401000_2.l2;
            int i = aCListenerS0S0401000_2.i4;
            C21590619Uv c21590619Uv = (C21590619Uv) aCListenerS0S0401000_2.l3;
            boolean z = false;
            if (c21591019Uz.e.getItemViewType(0) == 2) {
                z = true;
            }
            c21591019Uz.k2(c19uq, i, c21590619Uv, z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0401000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterDetailViewHolder$updateRightIconWhenSelected$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterDetailViewHolder$updateRightIconWhenSelected$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S0401000_2 aCListenerS0S0401000_2, View view) {
        ImageView imageView;
        ((ImageView) aCListenerS0S0401000_2.l0).setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) ((View) aCListenerS0S0401000_2.l1), ((AnonymousClass0567) aCListenerS0S0401000_2.l2).LIZJ);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.iv_icon)) != null) {
            imageView.setVisibility(8);
        }
        AnonymousClass0567 anonymousClass0567 = (AnonymousClass0567) aCListenerS0S0401000_2.l2;
        anonymousClass0567.LIZJ = aCListenerS0S0401000_2.i4;
        anonymousClass0567.LIZIZ.invoke((AttachmentType) aCListenerS0S0401000_2.l3);
        DuxBasicPanel duxBasicPanel = ((AnonymousClass0567) aCListenerS0S0401000_2.l2).LIZLLL;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        String simpleName = null;
        ((AnonymousClass0567) aCListenerS0S0401000_2.l2).LIZLLL = null;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0401000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity$ItemTypeSelector$initContent$1$1", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity$ItemTypeSelector$initContent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0401000_2(int i, Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i4 = i;
        this.l3 = obj4;
    }
}
