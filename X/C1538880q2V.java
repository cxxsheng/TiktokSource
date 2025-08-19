package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538880q2V {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final AbstractC1432180nGP LIZIZ(C1539170q2y configModel, final ViewGroup parent, final Context context, String bizKey) {
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        ((InterfaceC1539300q3B) Annie.LJIIIZ(InterfaceC1539300q3B.class, bizKey)).LJLL(context, parent);
        return new AbstractC1432180nGP(context, parent) { // from class: X.0nQs
            public View LIZLLL;
            public TextView LJ;

            @Override // X.AbstractC1438710nQw
            public final void LIZJ() {
                super.LIZJ();
                View view = this.LIZLLL;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animationView");
                    view = null;
                }
                view.setVisibility(8);
            }

            @Override // X.AbstractC1438710nQw
            public final void LIZLLL() {
                super.LIZLLL();
                View view = this.LIZLLL;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animationView");
                    view = null;
                }
                view.setVisibility(0);
            }

            @Override // X.AbstractC1438710nQw
            public final View LIZIZ() throws Throwable {
                View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0247, this.LIZIZ, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ek7);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.double_loading_view)");
                this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gb4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.double_loading_text)");
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                Intrinsics.checkNotNullParameter(textView, "<set-?>");
                this.LJ = textView;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                return view;
            }

            @Override // X.AbstractC1432180nGP
            public final void LJ(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                TextView textView = this.LJ;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textView");
                    textView = null;
                }
                textView.setText(text);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, parent);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    @JvmStatic
    public static final FailSubFragmentProxy LIZ(final ViewGroup parent, final Context context, Map<String, String> params, String bizKey) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        ((InterfaceC1539300q3B) Annie.LJIIIZ(InterfaceC1539300q3B.class, bizKey)).LJJIFFI(context, parent);
        String str = params.get("theme");
        if (Intrinsics.areEqual(str, "sjb")) {
            return new FailSubFragmentProxy(context, parent) { // from class: X.05CF
                @Override // X.AbstractC1438710nQw
                public final View LIZIZ() throws Throwable {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0252, this.LIZIZ, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(\n …_sjb, parent, false\n    )");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, parent);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }

                @Override // com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy
                public final void LJFF(View view, Function0<Unit> function0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_d_res_0x7f0aca69)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(function0, 40));
                    }
                }
            };
        }
        if (Intrinsics.areEqual(str, "dark")) {
            FailSubFragmentProxy failSubFragmentProxy = new FailSubFragmentProxy(context, parent) { // from class: X.05CG
                @Override // X.AbstractC1438710nQw
                public final View LIZIZ() throws Throwable {
                    int i;
                    boolean zLIZJ = C1538640q27.LIZJ();
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
                    if (!zLIZJ) {
                        i = R.layout.__res_0x7f0d024e;
                    } else {
                        i = R.layout.__res_0x7f0d024f;
                    }
                    View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this.LIZIZ, false);
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    LJI(R.drawable.__res_0x7f080474, view);
                    return view;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, parent);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }

                @Override // com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy
                public final void LJFF(View view, Function0<Unit> function0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_d_res_0x7f0aca69)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(function0, 38));
                    }
                }
            };
            ((HashMap) failSubFragmentProxy.LJI).clear();
            ((HashMap) failSubFragmentProxy.LJI).putAll(params);
            return failSubFragmentProxy;
        }
        FailSubFragmentProxy failSubFragmentProxy2 = new FailSubFragmentProxy(context, parent) { // from class: X.05CH
            @Override // X.AbstractC1438710nQw
            public final View LIZIZ() throws Throwable {
                int i;
                boolean zLIZJ = C1538640q27.LIZJ();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
                if (!zLIZJ) {
                    i = R.layout.__res_0x7f0d0250;
                } else {
                    i = R.layout.__res_0x7f0d0251;
                }
                View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this.LIZIZ, false);
                Intrinsics.checkNotNullExpressionValue(view, "view");
                LJI(R.drawable.__res_0x7f080473, view);
                return view;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, parent);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }

            @Override // com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy
            public final void LJFF(View view, Function0<Unit> function0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_d_res_0x7f0aca69)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(function0, 39));
                }
            }
        };
        ((HashMap) failSubFragmentProxy2.LJI).clear();
        ((HashMap) failSubFragmentProxy2.LJI).putAll(params);
        return failSubFragmentProxy2;
    }
}
