package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1680006bD implements C078W {
    public final InterfaceC1680106bE a;
    public final LifecycleOwner b;
    public boolean c;
    public View d;
    public LottieAnimationView e;
    public int f;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
        View view = this.d;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1680006bD.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(int i) {
        if (!this.c) {
            return;
        }
        this.f = i;
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            if (i != 1) {
                if (i != 2) {
                    lottieAnimationView.clearAnimation();
                    LottieAnimationView lottieAnimationView2 = this.e;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setVisibility(0);
                        lottieAnimationView2.setImageResource(R.drawable.__res_0x7f08716d);
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("lf1-webcastcdn-tos.douyinstatic.com");
                sb.append("/obj/live-android/anchor_online.webp");
                ImageUtil.LIZJ(lottieAnimationView, StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
            sb2.append("/obj/live-android/anchor_waiting.webp");
            ImageUtil.LIZJ(lottieAnimationView, StringBuilderCache.release(sb2));
        }
    }

    public C1680006bD(InterfaceC1680106bE interfaceC1680106bE, LifecycleOwner mLifecycleOwner) {
        Intrinsics.checkNotNullParameter(mLifecycleOwner, "mLifecycleOwner");
        this.a = interfaceC1680106bE;
        this.b = mLifecycleOwner;
    }

    public static void LIZ(C1680006bD c1680006bD, View v) {
        c1680006bD.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC1680106bE interfaceC1680106bE = c1680006bD.a;
        if (interfaceC1680106bE != null) {
            interfaceC1680106bE.h7();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1680006bD.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.w.MediaToolbarLinkBehavior", "com_bytedance_android_livesdk_interactivity_medialink_widget_MediaToolbarLinkBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.d = view;
        view.getContext();
        this.e = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.na1);
        if (LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT.INSTANCE.getValue().booleanValue() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ty_res_0x7f0aae99)) != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118f72));
        }
        LottieAnimationView lottieAnimationView = this.e;
        boolean zBooleanValue = false;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setImageResource(R.drawable.__res_0x7f0868b6);
        }
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.c = zBooleanValue;
    }
}
