package X;

import Y.ACListenerS4S0300000_2;
import Y.AObjectS142S0100000_2;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.05Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1412505Ya extends AbstractC430600Gnn {
    public static final /* synthetic */ int i = 0;
    public final View b;
    public final boolean c;
    public final int d;
    public C1412605Yb e;
    public C430550Gni f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.AbstractC430600Gnn
    public final void i2(CoCreatorModel coCreatorModel) {
        ((AppCompatTextView) this.g.getValue()).setCompoundDrawables(null, null, (Drawable) this.h.getValue(), null);
        FragmentActivity fragmentActivityH2 = h2();
        if (fragmentActivityH2 == null) {
            return;
        }
        this.e = (C1412605Yb) ViewModelProviders.of(fragmentActivityH2).get(C1412605Yb.class);
        FragmentActivity fragmentActivityH22 = h2();
        if (fragmentActivityH22 == null) {
            return;
        }
        this.f = (C430550Gni) ViewModelProviders.of(fragmentActivityH22).get(C430550Gni.class);
        C1412605Yb c1412605Yb = this.e;
        if (c1412605Yb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityVM");
            c1412605Yb = null;
        }
        NextLiveData<Unit> nextLiveData = c1412605Yb.b;
        FragmentActivity fragmentActivityH23 = h2();
        if (fragmentActivityH23 == null) {
            return;
        }
        nextLiveData.observe(fragmentActivityH23, new AObjectS142S0100000_2(this, 99));
        C1412605Yb c1412605Yb2 = this.e;
        if (c1412605Yb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityVM");
            c1412605Yb2 = null;
        }
        c1412605Yb2.b.setValue(Unit.INSTANCE);
        String string = this.b.getContext().getString(R.string.__res_0x7f1171e0, Integer.valueOf(this.d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence message = C0JM6.LIZ(StringsKt__IndentKt.trimMargin$default(string, null, 1, null), new Regex("(《抖音共创投稿须知》)"), new ClickableSpan() { // from class: X.05iu
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                String str;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                C1412505Ya c1412505Ya = this.a;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                if (!c1412505Ya.c) {
                    str = "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/co_creation/fc8905e8-257f-471c-934a-89666c9469cb.html";
                } else {
                    str = "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/81c30f58-02ac-4618-b9ea-dafed4593c3e.html";
                }
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
                SmartRouter.buildRoute(this.a.h2(), str).open();
            }
        });
        C05YW c05yw = new C05YW();
        Intrinsics.checkNotNullParameter(message, "message");
        c05yw.LIZ = message;
        DuxTextView duxTextView = c05yw.LIZIZ;
        if (duxTextView != null) {
            duxTextView.setText(message);
        }
        DuxTextView duxTextView2 = (DuxTextView) this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(duxTextView2, "<get-toolTipTextView>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS4S0300000_2(duxTextView2, this, c05yw, 148));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1412505Ya(int i2, View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        this.c = z;
        this.d = i2;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 401));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 400));
    }
}
