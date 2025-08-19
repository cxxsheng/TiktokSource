package X;

import Y.ACListenerS17S0200000_3;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0y5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848440y5n extends AbstractC1848830y6Q {
    public ViewGroup LIZ;
    public View LIZIZ;
    public InterfaceC1641806Of LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1848400y5j
    public final void dismiss() {
        this.LIZLLL = false;
        if (this.LIZIZ == null) {
            return;
        }
        InterfaceC1641806Of interfaceC1641806Of = this.LIZJ;
        if (interfaceC1641806Of != null) {
            interfaceC1641806Of.onHide();
        }
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1848400y5j
    public final void LIZIZ(C0UTZ params, Function2<? super Boolean, ? super C1848410y5k, Unit> block) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZLLL = true;
        C15HO.LIZ(System.currentTimeMillis() / 1000);
        PlatformAbility.LIZIZ.getAwemePush().LIZIZ(params, block);
    }

    @Override // X.InterfaceC1848400y5j
    public final void LIZJ(final C1848430y5m params, C1848390y5i c1848390y5i) throws Throwable {
        AppCompatImageView appCompatImageView;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LIZLLL) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        if (this.LIZIZ != null) {
            return;
        }
        this.LIZ = params.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(params.LIZ), R.layout.__res_0x7f0d1bed, params.LIZJ, false);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = Math.min(DuxUnitExtensionKt.LIZJ(params.LIZ) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(params.LIZLLL);
        }
        View view = this.LIZIZ;
        if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_left)) != null) {
            String strLIZIZ = params.LJ;
            if (strLIZIZ == null) {
                strLIZIZ = ImReplyFriendsPushExp.LIZ().LIZIZ();
            }
            textView2.setText(strLIZIZ);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.TextPrimary));
        }
        View view2 = this.LIZIZ;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_right)) != null) {
            String strLIZ = params.LJFF;
            if (strLIZ == null) {
                strLIZ = ImReplyFriendsPushExp.LIZ().LIZ();
            }
            textView.setText(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS17S0200000_3(c1848390y5i, this, 103));
        }
        View view3 = this.LIZIZ;
        if (view3 != null && (appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.nf__res_0x7f0a5a76)) != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082ecd);
            DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060198));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS17S0200000_3(c1848390y5i, this, 104));
        }
        View view4 = this.LIZIZ;
        if (view4 != null) {
            this.LIZJ = c1848390y5i;
            ViewGroup viewGroup = params.LIZJ;
            if (viewGroup != null) {
                viewGroup.addView(view4);
            }
            c1848390y5i.LIZIZ();
        }
        params.LIZIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0y5o
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                IMLog iMLog2 = IMLog.LIZ;
                this.a.dismiss();
                params.LIZIZ.getLifecycle().removeObserver(this);
            }
        });
    }
}
