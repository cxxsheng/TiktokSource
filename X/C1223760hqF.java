package X;

import Y.ACListenerS43S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223760hqF extends AbsPinTopUI {
    public final FragmentActivity LIZLLL;
    public final PopupWindow LJ;
    public final View LJFF;
    public final View LJI;
    public final View LJII;
    public final ViewGroup LJIIIIZZ;
    public C0BNM LJIIIZ;

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final boolean LIZIZ() {
        return this.LJ.isShowing();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZLLL() {
        View containerView;
        View containerView2;
        int iRoundToInt;
        if (LIZIZ()) {
            return;
        }
        C0BNM c0bnm = this.LJIIIZ;
        if (c0bnm != null) {
            c0bnm.cancel();
        }
        C0BNM c0bnm2 = this.LJIIIZ;
        if (c0bnm2 != null) {
            CallbackContextCarrier.captureAndSet(c0bnm2);
            c0bnm2.start();
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (containerView = bottomTabAbility.getContainerView()) != null && containerView.getVisibility() == 0) {
            View containerView3 = null;
            if (1 != 0) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    containerView2 = topTabAbility.getContainerView();
                } else {
                    containerView2 = null;
                }
                int[] iArr = new int[2];
                if (containerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(containerView2, iArr);
                }
                int i = iArr[1];
                if (containerView2 != null) {
                    iRoundToInt = containerView2.getMeasuredHeight();
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                int i2 = i + iRoundToInt;
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    containerView3 = bottomTabAbility2.getContainerView();
                }
                int[] iArr2 = new int[2];
                if (containerView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(containerView3, iArr2);
                }
                Pair pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(iArr2[1]));
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                int i3 = iIntValue2 - iIntValue;
                PopupWindow popupWindow = this.LJ;
                popupWindow.setWidth(DuxUnitExtensionKt.LIZJ(this.LIZLLL));
                popupWindow.setHeight(i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, containerView, 49, 0, iIntValue2 - i3);
            }
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZ(PinTopDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZIZ()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJ);
        C0BNM c0bnm = this.LJIIIZ;
        if (c0bnm != null) {
            c0bnm.cancel();
        }
        this.LJIIIZ = null;
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).LJFF(reason);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0BNM] */
    public C1223760hqF(FragmentActivity context, C1BYQ config) {
        int iIntValue;
        final long jPow;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d158f, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJFF = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIIZZ = viewGroup;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewInflate, new ATListenerS616S0100000_6(this, 11));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnTouchListener() { // from class: X.0hqG
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        View view = config.LJ;
        View view2 = view;
        if (view == null) {
            if (config.LIZLLL != null) {
                SmartImageView smartImageView = new SmartImageView(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
                smartImageView.getHierarchy().setFadeDuration(0);
                smartImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(config.LIZLLL));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0824b2);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0csU
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view3, Throwable th) {
                    }
                });
                view2 = smartImageView;
                viewGroup.addView(view2);
            }
        } else {
            viewGroup.addView(view2);
        }
        String str = config.LIZ;
        if (str != null) {
            textView2.setText(str);
        }
        String str2 = config.LIZIZ;
        if (str2 != null) {
            textView3.setText(str2);
        }
        CharSequence charSequence = config.LIZJ;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        Integer num = config.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10;
        }
        if (Integer.valueOf(iIntValue).intValue() > 0) {
            final long jIntValue = r1.intValue() * 1000;
            if (jIntValue / 10 == 0) {
                jPow = 1;
            } else {
                jPow = (long) Math.pow(10.0d, ((int) Math.log10(jIntValue)) - 1);
            }
            this.LJIIIZ = new CountDownTimer(jIntValue, jPow) { // from class: X.0BNM
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ(PinTopDismissReason.DISMISS_AUTO);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS43S0100000_6(this, 488));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 486));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(this, 487));
        this.LJ = new PopupWindow(viewInflate);
    }
}
