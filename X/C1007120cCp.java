package X;

import Y.ACListenerS18S0200000_4;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.data.DitoIconData;
import com.bytedance.locallife.dito.common.data.DitoImageTextData;
import com.bytedance.locallife.dito.common.data.DitoTextData;
import com.bytedance.locallife.dito.common.data.DitoToolbarStyle;
import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.locallife.dito.common.view.DitoToolbarData;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0cCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007120cCp extends BaseDitoView<C977080bQN> implements InterfaceC1007140cCr {
    public InterfaceC1007130cCq v;
    public View w;

    @Override // X.InterfaceC1007140cCr
    public final void LJJII() {
        C1007210cCy.LIZIZ(this.w);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1007130cCq interfaceC1007130cCq = this.v;
        if (interfaceC1007130cCq != null) {
            interfaceC1007130cCq.LIZIZ(this);
        }
    }

    public static boolean LJJJJJ() {
        Dito dito = Dito.LIZ;
        InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
        if (interfaceC1007190cCwLIZ != null) {
            return Intrinsics.areEqual(((C1905200zZL) interfaceC1007190cCwLIZ).LIZIZ("groupon_collect_list_large_mode"), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0bc8, this);
        getDataCenter().LJJJJZI(1, "dito_toolbar_update").observe(this, new AObserverS238S0100000_4(this, 2));
        Dito dito = Dito.LIZ;
        InterfaceC1007130cCq interfaceC1007130cCq = (InterfaceC1007130cCq) Dito.LIZ().LIZ(InterfaceC1007130cCq.class);
        if (interfaceC1007130cCq != null) {
            this.v = interfaceC1007130cCq;
            interfaceC1007130cCq.LIZ(this);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        DitoToolbarData ditoToolbarDataLIZJ;
        String content;
        DitoTextData text;
        super.LJJIL();
        C977080bQN model = getModel();
        if (model != null && (ditoToolbarDataLIZJ = model.LIZJ()) != null) {
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.status_bar);
            TextView title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vx1);
            final LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lnf);
            final LinearLayout linearLayout3 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r5__res_0x7f0a77b1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v3q);
            int i = 0;
            if (ditoToolbarDataLIZJ.getBackGround() == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(0);
            } else {
                boolean z = C1910470zhq.LIZ;
                Integer numLJFF = C1910470zhq.LJFF(ditoToolbarDataLIZJ.getBackGround());
                if (numLJFF != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(numLJFF.intValue());
                }
            }
            if (LJJJJJ()) {
                Intrinsics.checkNotNullExpressionValue(title, "title");
                C1111104Gc.LIZJ(title, 17.0f);
            }
            DitoImageTextData title2 = ditoToolbarDataLIZJ.getTitle();
            if (title2 == null || (text = title2.getText()) == null || (content = text.getContent()) == null) {
                content = "";
            }
            title.setText(content);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
            List<DitoImageTextData> leftContainer = ditoToolbarDataLIZJ.getLeftContainer();
            if (leftContainer != null) {
                for (DitoImageTextData ditoImageTextData : leftContainer) {
                    View view = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(C1906080zal.LIZIZ(16), 0));
                    linearLayout2.addView(view);
                    linearLayout2.addView(LJJJJJL(ditoImageTextData));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
            List<DitoImageTextData> rightContainer = ditoToolbarDataLIZJ.getRightContainer();
            if (rightContainer != null) {
                Iterator<T> it = rightContainer.iterator();
                while (it.hasNext()) {
                    linearLayout3.addView(LJJJJJL((DitoImageTextData) it.next()));
                    View view2 = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(C1906080zal.LIZIZ(16), 0));
                    linearLayout3.addView(view2);
                }
            }
            if (!ditoToolbarDataLIZJ.getShouldShowLine()) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            if (!Intrinsics.areEqual(ditoToolbarDataLIZJ.getNotFitStatusBar(), ProfileManager.VERSION)) {
                C1007210cCy.LIZIZ(this.w);
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03cU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout4;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    if (linearLayout3.getWidth() > linearLayout2.getWidth()) {
                        linearLayout4 = linearLayout3;
                    } else {
                        linearLayout4 = linearLayout2;
                    }
                    int width = linearLayout4.getWidth();
                    LinearLayout linearLayout5 = linearLayout;
                    ViewGroup.LayoutParams layoutParams = linearLayout5.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.setMargins(width, 0, width, 0);
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, marginLayoutParams2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1007120cCp(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static int LJJJJL(int i) {
        if (LJJJJJ()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return C1906080zal.LIZIZ(Integer.valueOf(i));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.dit40", "com_bytedance_locallife_dito_common_view_DitoToolbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final View LJJJJJL(DitoImageTextData ditoImageTextData) {
        Drawable drawableLIZ;
        String color;
        String content;
        String content2;
        int type = ditoImageTextData.getType();
        if (type != 0) {
            String str = "";
            if (type != 1) {
                if (type != 2) {
                    return new View(getContext());
                }
                LinearLayout linearLayout = new LinearLayout(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -2));
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(linearLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new FrameLayout.LayoutParams(LJJJJL(20), LJJJJL(20)));
                LJJJJIZL(simpleDraweeView, ditoImageTextData);
                linearLayout.addView(simpleDraweeView);
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-2, C1906080zal.LIZIZ(24)));
                if (LJJJJJ()) {
                    C1111104Gc.LIZJ(duxTextView, 10.0f);
                } else {
                    duxTextView.setTextSize(10.0f);
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.TextPrimary));
                DitoTextData text = ditoImageTextData.getText();
                if (text != null && (content2 = text.getContent()) != null) {
                    str = content2;
                }
                duxTextView.setText(str);
                linearLayout.addView(duxTextView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS18S0200000_4(this, ditoImageTextData, 63));
                return linearLayout;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            DuxTextView duxTextView2 = new DuxTextView(context2, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new FrameLayout.LayoutParams(-2, C1906080zal.LIZIZ(28)));
            duxTextView2.setGravity(17);
            if (LJJJJJ()) {
                C1111104Gc.LIZJ(duxTextView2, 15.0f);
            } else {
                duxTextView2.setTextSize(15.0f);
            }
            DitoTextData text2 = ditoImageTextData.getText();
            if (text2 != null && (content = text2.getContent()) != null) {
                str = content;
            }
            duxTextView2.setText(str);
            DitoTextData text3 = ditoImageTextData.getText();
            if (text3 != null && (color = text3.getColor()) != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView2.getContext().getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(duxTextView2.getContext().getResources(), color, "color", duxTextView2.getContext().getPackageName())));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS18S0200000_4(this, ditoImageTextData, 62));
            DitoToolbarStyle style = ditoImageTextData.getStyle();
            if (style == null) {
                return duxTextView2;
            }
            try {
                drawableLIZ = C835750Wji.LIZ(new ALambdaS496S0200000_23(style, duxTextView2, 23));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.dit40", "seba", "java/lang/Exception", ProfileManager.VERSION);
                drawableLIZ = null;
            }
            duxTextView2.setBackground(drawableLIZ);
            return duxTextView2;
        }
        SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, new FrameLayout.LayoutParams(LJJJJL(24), LJJJJL(24)));
        LJJJJIZL(simpleDraweeView2, ditoImageTextData);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, new ACListenerS18S0200000_4(this, ditoImageTextData, 61));
        return simpleDraweeView2;
    }

    public static void LJJJJIZL(SimpleDraweeView imageView, DitoImageTextData ditoImageTextData) {
        String imageType;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (ditoImageTextData == null) {
            return;
        }
        Dito dito = Dito.LIZ;
        InterfaceC1007180cCv interfaceC1007180cCvLJIIL = C1912680zlP.LJIIL();
        UrlModel imageUrl = null;
        if (interfaceC1007180cCvLJIIL != null) {
            DitoIconData icon = ditoImageTextData.getIcon();
            if (icon != null) {
                imageType = icon.getImageType();
            } else {
                imageType = null;
            }
            Integer numLIZLLL = ((C1917500ztB) interfaceC1007180cCvLJIIL).LIZLLL(imageType);
            if (numLIZLLL != null) {
                imageView.setActualImageResource(numLIZLLL.intValue());
                return;
            }
        }
        if (imageView.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(0, 0));
        }
        if (ditoImageTextData.getHeight() > 0) {
            imageView.getLayoutParams().height = LJJJJL(ditoImageTextData.getHeight());
        }
        if (ditoImageTextData.getWidth() > 0) {
            imageView.getLayoutParams().width = LJJJJL(ditoImageTextData.getWidth());
        }
        DitoIconData icon2 = ditoImageTextData.getIcon();
        if (icon2 != null) {
            imageUrl = icon2.getImageUrl();
        }
        C677520Qb5.LIZ(imageView, imageUrl);
    }
}
