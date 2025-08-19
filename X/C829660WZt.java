package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.templateui.SideBarRouteManager;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829660WZt extends RoundedLinearLayout implements InterfaceC849650XEq<Object> {
    public final C849860XFl b;
    public View.OnClickListener c;
    public final View d;
    public SideBarRouteManager e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxImageView h;
    public final DuxBadgeView i;
    public AbstractC829770Wa4 j;
    public final FrameLayout k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, View> f2375m;
    public boolean n;

    @Override // X.InterfaceC849650XEq
    public final boolean LJLLJ() {
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return this.j;
    }

    @Override // X.InterfaceC849650XEq
    public DuxTextView getSubTitleView() {
        return this.g;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // X.InterfaceC849650XEq
    public final void LLIL() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SideBarRouteManager sideBarRouteManager = this.e;
        if (sideBarRouteManager != null) {
            Disposable disposable = sideBarRouteManager.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            sideBarRouteManager.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC849650XEq
    public final void y0() {
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxImageView duxImageView = this.h;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        DuxBadgeView duxBadgeView = this.i;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Drawable drawable;
        int i;
        int i2;
        int i3;
        DuxTextView duxTextView;
        String str;
        super.onAttachedToWindow();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = new SideBarRouteManager(context, this.b.LIZJ);
        if (!this.l && (duxTextView = this.f) != null) {
            Object obj = this.b.LJ.get(MiPushMessage.KEY_TITLE);
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            duxTextView.setText(str);
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            Context context2 = getContext();
            if (this.b.LIZIZ) {
                i3 = R.color.__res_0x7f060e04;
            } else {
                i3 = R.color.__res_0x7f060e05;
            }
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i3));
        }
        DuxTextView duxTextView3 = this.g;
        if (duxTextView3 != null) {
            Context context3 = getContext();
            if (this.b.LIZIZ) {
                i2 = R.color.__res_0x7f060e22;
            } else {
                i2 = R.color.__res_0x7f060e23;
            }
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, i2));
        }
        DuxImageView duxImageView = this.h;
        if (duxImageView != null && (drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00)) != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            Context context4 = getContext();
            if (this.b.LIZIZ) {
                i = R.color.__res_0x7f060098;
            } else {
                i = R.color.__res_0x7f06016f;
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, i));
            duxImageView.setImageDrawable(drawableMutate);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
    }

    @Override // X.InterfaceC849650XEq
    public final View LJJLIIIJLJLI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (View) ((LinkedHashMap) this.f2375m).get(key);
    }

    @Override // X.InterfaceC849650XEq
    public final void j(SmartImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null) {
            frameLayout2.addView(view);
        }
    }

    @Override // X.InterfaceC849650XEq
    public void setOnMoreClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, listener);
        }
        DuxImageView duxImageView = this.h;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, listener);
        }
        DuxBadgeView duxBadgeView = this.i;
        if (duxBadgeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxBadgeView, listener);
        }
    }

    @Override // X.InterfaceC849650XEq
    public final void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (title.length() > 0) {
            this.l = true;
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                duxTextView.setText(title);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.CardModuleView", "com_ss_android_ugc_aweme_sidebar_templateui_CardModuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sidebar updateDotTip show:");
        sb.append(z);
        sb.append(", bizId:");
        sb.append(this.b.LIZJ);
        c1bqx.LIZLLL("CardModuleView", StringBuilderCache.release(sb));
        DuxBadgeView duxBadgeView = this.i;
        if (duxBadgeView.getVisibility() != 0 || duxBadgeView.getMode() == 1) {
            duxBadgeView.setUseDefaultDraw(true);
            duxBadgeView.setMode(1);
            if (z) {
                duxBadgeView.setVisibility(0);
                this.j = C829800Wa7.LIZ;
            } else {
                duxBadgeView.hide();
                this.j = C829780Wa5.LIZ;
            }
        }
        C849930XFs.LIZ.LIZLLL(this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829660WZt(C849860XFl sideBarContext) {
        super(sideBarContext.LIZ.requireContext(), null, 0);
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        this.b = sideBarContext;
        this.j = C829780Wa5.LIZ;
        this.f2375m = new LinkedHashMap();
        float f = 12;
        setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setOrientation(1);
        if (SideBarLoadOptV1AB.LIZJ()) {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d15a0, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d15a0, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 175));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vx1);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rht);
        this.f = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zgx);
        this.g = duxTextView2;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3__res_0x7f0a0b53);
        this.h = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bma);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (DuxBadgeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0y6_res_0x7f0aaf6e);
        C849930XFs c849930XFs = C849930XFs.LIZ;
        C829720WZz c829720WZzLIZIZ = c849930XFs.LIZIZ();
        c849930XFs.LIZ(duxTextView, c829720WZzLIZIZ.LIZLLL());
        c849930XFs.LIZ(duxTextView2, c829720WZzLIZIZ.LIZJ());
        c849930XFs.LJI(c829720WZzLIZIZ.LIZ(), duxImageView);
    }

    @Override // X.InterfaceC849650XEq
    public final void LLLIL(View view, String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        addView(view);
        this.f2375m.put(key, view);
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        SideBarRouteManager sideBarRouteManager;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = this.b.LIZ.getActivity();
        if (activity != null && (sideBarRouteManager = this.e) != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            boolean z = this.b.LJ.get("dependent_plugins") instanceof List;
            sideBarRouteManager.LIZIZ(schema, activity, bundle);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sidebar updateNumberDotTips number:");
        sb.append(i);
        sb.append(", bizId:");
        sb.append(this.b.LIZJ);
        c1bqx.LIZLLL("CardModuleView", StringBuilderCache.release(sb));
        DuxBadgeView duxBadgeView = this.i;
        if (i > 0) {
            duxBadgeView.setUseDefaultDraw(false);
            duxBadgeView.setMode(2);
            if (num != null) {
                num.intValue();
                duxBadgeView.setMaxNumberInCount(num.intValue());
            }
            duxBadgeView.LJJIFFI(i);
            this.j = C829790Wa6.LIZ;
        } else {
            duxBadgeView.setUseDefaultDraw(true);
            duxBadgeView.setMode(1);
            duxBadgeView.hide();
            this.j = C829780Wa5.LIZ;
        }
        C849930XFs.LIZ.LIZLLL(this.i);
    }
}
