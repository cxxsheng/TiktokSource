package X;

import Y.ACListenerS69S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.barrage.setting.InterceptConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0riI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1603230riI extends AbstractC1603240riJ implements View.OnClickListener {
    public ImageView c;
    public TextView d;
    public View e;
    public ImageView f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ee4;
    }

    @Override // X.AbstractC1603240riJ, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // X.AbstractC1603240riJ
    public final void Jg(BarrageSetting barrageSetting) {
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        this.a = barrageSetting;
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(barrageSetting.isGiftOpen());
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setSelected(this.a.isCarnivalBarrageOpen());
        }
    }

    @Override // X.AbstractC1603240riJ
    public final void Kg(boolean z) {
        InterceptConstraintLayout interceptConstraintLayout;
        float f;
        View view = this.contentView;
        if ((view instanceof InterceptConstraintLayout) && (interceptConstraintLayout = (InterceptConstraintLayout) view) != null) {
            interceptConstraintLayout.setmIsIntercept(z);
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            interceptConstraintLayout.setAlpha(f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Lg(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1603230riI.class.getName());
            Lg(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (ImageView) findViewById(R.id.o17);
        this.d = (TextView) findViewById(R.id._09e_res_0x7f0ab10a);
        this.e = findViewById(R.id.o12);
        this.f = (ImageView) findViewById(R.id.o11);
        findViewById(R.id.o13);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1591810rPs roomDataContext;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0riL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC1603230riI viewOnClickListenerC1603230riI = this.a;
                    TextView textView = viewOnClickListenerC1603230riI.d;
                    if (textView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, viewOnClickListenerC1603230riI);
                    }
                    ImageView imageView = viewOnClickListenerC1603230riI.c;
                    if (imageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, viewOnClickListenerC1603230riI);
                    }
                    ViewOnClickListenerC1603230riI viewOnClickListenerC1603230riI2 = this.a;
                    ImageView imageView2 = viewOnClickListenerC1603230riI2.c;
                    if (imageView2 != null) {
                        imageView2.setSelected(viewOnClickListenerC1603230riI2.a.isGiftOpen());
                    }
                }
            });
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE) && C06AH.LIZ().LIZLLL()) {
            View view = this.e;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            View view2 = this.e;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS69S0100000_32(this, 9));
            }
        } else {
            View view3 = this.e;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view3);
            }
            View view4 = this.e;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, null);
            }
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setSelected(this.a.isCarnivalBarrageOpen());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1603230riI(BarrageSetting barrageSetting, InterfaceC1603220riH callback) {
        super(barrageSetting, callback);
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public static void Lg(ViewOnClickListenerC1603230riI viewOnClickListenerC1603230riI, View view) {
        String simpleName;
        ImageView imageView = viewOnClickListenerC1603230riI.c;
        if (imageView != null) {
            imageView.setSelected(!imageView.isSelected());
            viewOnClickListenerC1603230riI.a.setGiftOpen(imageView.isSelected());
            viewOnClickListenerC1603230riI.b.storeLocal(viewOnClickListenerC1603230riI.a);
            viewOnClickListenerC1603230riI.Ig();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1603230riI.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.set.vs.BarrageSettingBlockWidget", "com_bytedance_android_livesdk_interactivity_barrage_setting_vs_BarrageSettingBlockWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
