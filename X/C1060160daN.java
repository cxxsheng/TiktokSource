package X;

import X.C1060170daO;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0daN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060160daN extends BaseCmtInputModule<C1060170daO, C1060130daK> implements InterfaceC1060230daU {
    public static final /* synthetic */ int u = 0;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f2869m;
    public ViewGroup n;
    public ImageView o;
    public ImageView p;
    public ImageView q;
    public ViewGroup r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f2870t;

    @Override // X.InterfaceC1060230daU
    public final Integer ZP0() {
        ImageView imageView = this.o;
        if (imageView != null) {
            return Integer.valueOf(imageView.getVisibility());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        ImageView imageView;
        InputFunctionConfig inputFunctionConfig;
        ViewGroup viewGroup;
        InputFunctionConfig inputFunctionConfig2;
        InputFunctionConfig inputFunctionConfig3;
        C1060170daO s = (C1060170daO) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        InputFunctionConfig inputFunctionConfig4 = null;
        if (this.a.dl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.fullpagebtn.FullPageBtnModule$renderState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1060170daO) obj).LJ;
            }
        })) {
            C1055690dTA c1055690dTA = this.e;
            if (c1055690dTA != null) {
                inputFunctionConfig2 = c1055690dTA.A;
            } else {
                inputFunctionConfig2 = null;
            }
            if (!C1059410dZA.LIZ(inputFunctionConfig2)) {
                C1055690dTA c1055690dTA2 = this.e;
                if (c1055690dTA2 != null) {
                    inputFunctionConfig3 = c1055690dTA2.A;
                } else {
                    inputFunctionConfig3 = null;
                }
                if (C1059410dZA.LIZ(inputFunctionConfig3)) {
                    ViewGroup viewGroup2 = this.r;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                } else {
                    ViewGroup viewGroup3 = this.r;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                    C1044620dBJ.LJJJJZI(this.p, null, null, 0, null, null, null);
                }
            }
        }
        Integer num = s.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            ImageView imageView2 = this.o;
            if (imageView2 != null) {
                imageView2.setVisibility(iIntValue);
            }
        }
        Integer num2 = s.LIZIZ;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            C1055690dTA c1055690dTA3 = this.e;
            if (c1055690dTA3 != null) {
                inputFunctionConfig = c1055690dTA3.A;
            } else {
                inputFunctionConfig = null;
            }
            if (C1059410dZA.LIZ(inputFunctionConfig) && (viewGroup = this.r) != null) {
                viewGroup.setVisibility(iIntValue2);
            }
        }
        Integer num3 = s.LIZJ;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            ImageView imageView3 = this.f2870t;
            if (imageView3 != null) {
                imageView3.setVisibility(iIntValue3);
            }
        }
        Integer num4 = s.LIZLLL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            C1055690dTA c1055690dTA4 = this.e;
            if (c1055690dTA4 != null) {
                inputFunctionConfig4 = c1055690dTA4.A;
            }
            if (C1059410dZA.LIZ(inputFunctionConfig4) && (imageView = this.s) != null) {
                imageView.setVisibility(iIntValue4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ViewGroup viewGroup;
        ImageView imageView;
        ImageView imageView2;
        ViewGroup viewGroup2;
        ImageView imageView3;
        CommentColorMode commentColorMode;
        CommentColorMode commentColorMode2;
        CommentColorMode commentColorMode3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fnr);
        this.n = viewGroup3;
        ViewGroup viewGroup4 = null;
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ct1);
        } else {
            viewGroup = null;
        }
        this.f2869m = viewGroup;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hri);
        } else {
            imageView = null;
        }
        this.p = imageView;
        ViewGroup viewGroup5 = this.f2869m;
        if (viewGroup5 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.hrj);
        } else {
            imageView2 = null;
        }
        this.q = imageView2;
        ViewGroup viewGroup6 = this.f2869m;
        if (viewGroup6 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.hrk);
        } else {
            viewGroup2 = null;
        }
        this.r = viewGroup2;
        this.o = C1059400dZ9.LIZ(this.e, this.p, this.q);
        this.f2870t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.h1p);
        ViewGroup viewGroup7 = this.f2869m;
        if (viewGroup7 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.hf0);
        } else {
            imageView3 = null;
        }
        this.s = imageView3;
        ImageView imageView4 = this.f2870t;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        ViewGroup viewGroup8 = this.n;
        if (viewGroup8 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.ct1);
        }
        this.f2869m = viewGroup4;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS42S0100000_4(this, 186));
        }
        ImageView imageView5 = this.p;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS42S0100000_4(this, 187));
        }
        ImageView imageView6 = this.q;
        if (imageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, new ACListenerS42S0100000_4(this, 188));
        }
        ImageView imageView7 = this.f2870t;
        if (imageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new ACListenerS42S0100000_4(this, 189));
        }
        ImageView imageView8 = this.s;
        if (imageView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView8, new ACListenerS42S0100000_4(this, BuildConfig.VERSION_CODE));
        }
        C1065250dia.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 71, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.r);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1065250dia.LIZIZ(iRoundToInt, iRoundToInt, this.f2870t);
        ImageView imageView9 = this.f2870t;
        if (imageView9 != null) {
            Context context = imageView9.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawable = imageView9.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            C1055690dTA c1055690dTA = this.e;
            if (c1055690dTA == null || (commentColorMode3 = c1055690dTA.g) == null) {
                commentColorMode3 = CommentColorMode.MODE_LIGHT;
            }
            CommentColorUtil.LIZLLL(context, drawable, R.color.TextPrimary, commentColorMode3);
        }
        ImageView imageView10 = this.s;
        if (imageView10 != null) {
            Context context2 = imageView10.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawable2 = imageView10.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
            C1055690dTA c1055690dTA2 = this.e;
            if (c1055690dTA2 == null || (commentColorMode2 = c1055690dTA2.g) == null) {
                commentColorMode2 = CommentColorMode.MODE_LIGHT;
            }
            CommentColorUtil.LIZLLL(context2, drawable2, R.color.TextPrimary, commentColorMode2);
        }
        ImageView imageView11 = this.o;
        if (imageView11 != null) {
            Context context3 = imageView11.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Drawable drawable3 = imageView11.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable3, "getDrawable(...)");
            C1055690dTA c1055690dTA3 = this.e;
            if (c1055690dTA3 == null || (commentColorMode = c1055690dTA3.g) == null) {
                commentColorMode = CommentColorMode.MODE_LIGHT;
            }
            CommentColorUtil.LIZLLL(context3, drawable3, R.color.TextPrimary, commentColorMode);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060160daN(C1055690dTA inputContext, C1060130daK viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1060230daU.class, this, fragment);
        }
    }
}
