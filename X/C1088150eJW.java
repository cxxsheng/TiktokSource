package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0eJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088150eJW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(C0CZB c0czb, RemoteImageView remoteImageView, C1088220eJd c1088220eJd, ViewGroup viewGroup) {
        C1HEP c1hep = new C1HEP(c0czb);
        c1hep.LIZIZ = remoteImageView;
        C1HEQ c1heq = c1088220eJd.LJ;
        if (c1heq != null) {
            c1hep.LIZ(c1heq, c1088220eJd.LIZIZ);
        }
        if (c1088220eJd.LIZLLL) {
            viewGroup.setAlpha(1.0f);
        } else {
            viewGroup.setAlpha(0.34f);
        }
        C1087050eHk c1087050eHk = new C1087050eHk(c0czb);
        C1085200eEl c1085200eEl = c1088220eJd.LJFF;
        if (c1085200eEl != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x0__res_0x7f0a9cc2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            c1087050eHk.LIZ(c1085200eEl, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.View] */
    public static void LIZ(View view, C1088220eJd c1088220eJd, C0CZB c0czb, InterfaceC1428105bg interfaceC1428105bg, boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d20e4, viewGroup, true);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(objectRef, interfaceC1428105bg, 1287));
        C1HEP c1hep = new C1HEP(c0czb);
        C10786043p.LIZ(view, (View) objectRef.element);
        c1hep.LIZIZ = (RemoteImageView) objectRef.element;
        C1HEQ c1heq = c1088220eJd.LJ;
        if (c1heq != null) {
            c1hep.LIZ(c1heq, c1088220eJd.LIZIZ);
        }
        if (c1088220eJd.LIZLLL) {
            viewGroup.setAlpha(1.0f);
        } else {
            viewGroup.setAlpha(0.34f);
        }
        if (c1088220eJd.LIZJ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x06)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        C1087050eHk c1087050eHk = new C1087050eHk(c0czb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1085200eEl c1085200eEl = c1088220eJd.LJFF;
        if (c1085200eEl != null) {
            c1087050eHk.LIZ(c1085200eEl, textView);
        }
        C1088970eKq c1088970eKq = C1088970eKq.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(view);
        String name = Button.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        c1088970eKq.LIZIZ(textView, name, listListOf);
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            if (C20647415k5.LIZIZ.enableElderMode()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 97, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                C20647315k4.LIZLLL(textView, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, android.view.View] */
    public static void LIZLLL(View view, C1088220eJd uiModel, C0CZB desc, InterfaceC1428105bg callBack, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        int i = uiModel.LIZ;
        if (i == ChannelUiKey.COMMON_HOR_TYPE.getKey()) {
            LIZ(view, uiModel, desc, callBack, z);
            return;
        }
        if (i == ChannelUiKey.LANDSCAPE_UI_TYPE.getKey()) {
            ViewGroup viewGroup = (ViewGroup) view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d20ef, viewGroup, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(callBack, 4665));
            C1HEP c1hep = new C1HEP(desc);
            c1hep.LIZIZ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1y);
            C1HEQ c1heq = uiModel.LJ;
            if (c1heq != null) {
                c1hep.LIZ(c1heq, uiModel.LIZIZ);
            }
            if (uiModel.LIZLLL) {
                viewGroup.setAlpha(1.0f);
            } else {
                viewGroup.setAlpha(0.34f);
            }
            C1087050eHk c1087050eHk = new C1087050eHk(desc);
            C1085200eEl c1085200eEl = uiModel.LJFF;
            if (c1085200eEl == null) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            c1087050eHk.LIZ(c1085200eEl, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return;
        }
        if (i == ChannelUiKey.COMMON_FULL_TYPE.getKey()) {
            LIZIZ(view, uiModel, desc, callBack, z);
            return;
        }
        if (i == ChannelUiKey.COMMON_HOR_TYPE_56.getKey()) {
            LIZIZ(view, uiModel, desc, callBack, z);
            return;
        }
        if (i == ChannelUiKey.COMMON_HOR_TYPE_V2.getKey()) {
            LIZ(view, uiModel, desc, callBack, z);
            return;
        }
        if (i == ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey()) {
            LIZJ(view, uiModel, desc, new C1088180eJZ(0, 0, 0, 0, 15), callBack, z);
            return;
        }
        if (i == ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey()) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3398, viewGroup2, true);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(objectRef, callBack, 1289));
            C10786043p.LIZ(view, (View) objectRef.element);
            C1HEP c1hep2 = new C1HEP(desc);
            c1hep2.LIZIZ = (RemoteImageView) objectRef.element;
            C1HEQ c1heq2 = uiModel.LJ;
            if (c1heq2 != null) {
                c1hep2.LIZ(c1heq2, uiModel.LIZIZ);
            }
            if (uiModel.LIZLLL) {
                viewGroup2.setAlpha(1.0f);
            } else {
                viewGroup2.setAlpha(0.34f);
            }
            C1087050eHk c1087050eHk2 = new C1087050eHk(desc);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            C1085200eEl c1085200eEl2 = uiModel.LJFF;
            if (c1085200eEl2 != null) {
                c1087050eHk2.LIZ(c1085200eEl2, textView);
            }
            C1088970eKq c1088970eKq = C1088970eKq.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(view);
            String name = Button.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            c1088970eKq.LIZIZ(textView, name, listListOf);
            return;
        }
        if (i == ChannelUiKey.COMMON_FILLED_TYPE_56.getKey()) {
            LIZJ(view, uiModel, desc, new C1088180eJZ(C689430QuI.LIZ(28), C689430QuI.LIZ(28), 0, 0, 12), callBack, z);
            return;
        }
        if (i == ChannelUiKey.COMMON_GRAY_TYPE_56.getKey()) {
            LIZJ(view, uiModel, desc, new C1088180eJZ(C689430QuI.LIZ(28), C689430QuI.LIZ(28), R.drawable.__res_0x7f085915, R.drawable.__res_0x7f085916), callBack, z);
            return;
        }
        if (i == ChannelUiKey.COMMON_GRAY_32_TYPE_56.getKey()) {
            LIZJ(view, uiModel, desc, new C1088180eJZ(0, 0, R.drawable.__res_0x7f085915, R.drawable.__res_0x7f085916, 3), callBack, z);
            return;
        }
        if (i == ChannelUiKey.VER_LONG_TYPE.getKey()) {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup3 = (ViewGroup) view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d33e7, viewGroup3, true);
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x01);
            LJ(desc, remoteImageView, uiModel, viewGroup3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(remoteImageView, textView2, callBack, 178));
            if (uiModel.LJI) {
                imageView.setVisibility(0);
                return;
            } else {
                imageView.setVisibility(8);
                return;
            }
        }
        LIZ(view, uiModel, desc, callBack, false);
    }

    public static void LIZIZ(View view, C1088220eJd c1088220eJd, C0CZB c0czb, InterfaceC1428105bg interfaceC1428105bg, boolean z) throws Throwable {
        boolean z2;
        C1088190eJa c1088190eJa = C1088190eJa.LIZIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJI = c1088190eJa.LJI(context);
        if (viewLJI != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView(viewLJI);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3361, (ViewGroup) view, true);
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
        if (z) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, 0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33p_res_0x7f0ac30a);
            C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
            if (c20647415k5.enableElderMode()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                if (textView != null) {
                    C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                }
                if (remoteImageView != null) {
                    C20647315k4.LIZLLL(remoteImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                if (textView2 != null) {
                    C20647315k4.LIZJ(textView2, Float.valueOf(13.0f));
                }
            } else {
                float bigFontScale = c20647415k5.getBigFontScale();
                if (bigFontScale == 1.15f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (c20647415k5.LIZ()) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                    } else {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (remoteImageView != null) {
                            C20647315k4.LIZLLL(remoteImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                    }
                    if (textView != null) {
                        C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                    }
                    if (textView2 != null) {
                        C20647315k4.LIZJ(textView2, Float.valueOf(12.0f));
                    }
                } else if (bigFontScale == 1.3f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("itemView = ");
                    sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    Log.i("BigMode", StringBuilderCache.release(sb));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    if (textView != null) {
                        C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                    }
                    if (remoteImageView != null) {
                        C20647315k4.LIZLLL(remoteImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                    if (textView2 != null) {
                        C20647315k4.LIZJ(textView2, Float.valueOf(13.0f));
                    }
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(remoteImageView, interfaceC1428105bg, 1288));
        C10786043p.LIZ(view, remoteImageView);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        LJ(c0czb, remoteImageView, c1088220eJd, (ViewGroup) view);
    }

    public static void LIZJ(View view, C1088220eJd c1088220eJd, C0CZB c0czb, C1088180eJZ c1088180eJZ, InterfaceC1428105bg interfaceC1428105bg, boolean z) throws Throwable {
        boolean z2;
        C1088190eJa c1088190eJa = C1088190eJa.LIZIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJFF = c1088190eJa.LJFF(context);
        if (viewLJFF != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView(viewLJFF);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d338c, (ViewGroup) view, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x07);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
        VisualMode visualMode = c1088220eJd.LIZIZ;
        if (visualMode == VisualMode.light) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c1088180eJZ.LIZJ);
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f0601ae));
            }
        } else if (visualMode == VisualMode.night) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c1088180eJZ.LIZLLL);
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f0601ad));
            }
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
        if (remoteImageView != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = c1088180eJZ.LIZ;
                layoutParams.height = c1088180eJZ.LIZIZ;
            }
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            }
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zl2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x08);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x09);
            C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
            if (c20647415k5.enableElderMode()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                if (textView != null) {
                    C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            } else {
                float bigFontScale = c20647415k5.getBigFontScale();
                if (bigFontScale == 1.15f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (c20647415k5.LIZ()) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                    } else {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                    }
                    if (textView != null) {
                        C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                    }
                } else if (bigFontScale == 1.3f) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    if (textView != null) {
                        C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                }
                if (remoteImageView != null) {
                    C20647315k4.LIZLLL(remoteImageView, null, null, null, true);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, null, null, null, true);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null, null, null, true);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, interfaceC1428105bg, 177));
        C10786043p.LIZ(view, remoteImageView);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        LJ(c0czb, remoteImageView, c1088220eJd, (ViewGroup) view);
    }
}
