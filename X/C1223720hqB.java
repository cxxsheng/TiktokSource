package X;

import Y.ACListenerS43S0100000_6;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.HpPinTopAdaptPadExp;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223720hqB extends AbsPinTopUI {
    public final FragmentActivity LIZLLL;
    public final PopupWindow LJ;
    public final View LJFF;
    public final View LJI;
    public final ViewGroup LJII;
    public C0BNO LJIIIIZZ;
    public Observer<BreakPointUpdate> LJIIIZ;
    public int LJIIJ;

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final boolean LIZIZ() {
        return this.LJ.isShowing();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZLLL() {
        View contentView;
        if (LIZIZ()) {
            return;
        }
        C0BNO c0bno = this.LJIIIIZZ;
        if (c0bno != null) {
            c0bno.cancel();
        }
        C0BNO c0bno2 = this.LJIIIIZZ;
        if (c0bno2 != null) {
            CallbackContextCarrier.captureAndSet(c0bno2);
            c0bno2.start();
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (bottomTabAbility != null && (contentView = bottomTabAbility.getContentView()) != null && contentView.getVisibility() == 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView, iArr);
            int iMin = Math.min(DuxUnitExtensionKt.LIZJ(this.LIZLLL) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.LJIIJ = iMin;
            this.LJFF.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), 0);
            PopupWindow popupWindow = this.LJ;
            popupWindow.setWidth(this.LJIIJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, contentView, 49, 0, (iArr[1] - popupWindow.getContentView().getMeasuredHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).onShow();
        }
        if (HpPinTopAdaptPadExp.LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Window window = this.LIZLLL.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hqA
                /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    View contentView2;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    C1223720hqB c1223720hqB = this.a;
                    DuxPopupNotice.Companion.getClass();
                    c1223720hqB.LJIIJ = ((Number) DuxPopupNotice.LJIILJJIL.invoke(this.a.LIZLLL, breakPointUpdate)).intValue();
                    C1223720hqB c1223720hqB2 = this.a;
                    c1223720hqB2.LJFF.measure(View.MeasureSpec.makeMeasureSpec(c1223720hqB2.LJIIJ, 1073741824), 0);
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null && (contentView2 = bottomTabAbility2.getContentView()) != null) {
                        C1223720hqB c1223720hqB3 = this.a;
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView2, iArr2);
                        c1223720hqB3.LJ.update(0, (iArr2[1] - c1223720hqB3.LJFF.getMeasuredHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), c1223720hqB3.LJIIJ, -2);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.LJIIIZ = DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
            this.LJ.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0hqC
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                    Observer<BreakPointUpdate> observer = this.a.LJIIIZ;
                    duxWindowAdaptManager2.getClass();
                    DuxWindowAdaptManager.LJIJ(observer);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZ(PinTopDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZIZ()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJ);
        C0BNO c0bno = this.LJIIIIZZ;
        if (c0bno != null) {
            c0bno.cancel();
        }
        this.LJIIIIZZ = null;
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).LJFF(reason);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZJ(Configuration newConfig) {
        IHomeBottomTabAbility bottomTabAbility;
        final View contentView;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (LIZIZ() && HpPinTopAdaptPadExp.LIZ() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (contentView = bottomTabAbility.getContentView()) != null && contentView.getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(contentView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hq9
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView, iArr);
                    C1223720hqB c1223720hqB = this.a;
                    int iMin = Math.min(c1223720hqB.LJIIJ, DuxUnitExtensionKt.LIZJ(c1223720hqB.LIZLLL));
                    this.a.LJFF.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), 0);
                    C1223720hqB c1223720hqB2 = this.a;
                    c1223720hqB2.LJ.update(0, (iArr[1] - c1223720hqB2.LJFF.getMeasuredHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iMin, -2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(contentView.getViewTreeObserver(), this);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0BNO] */
    public C1223720hqB(FragmentActivity context, C1BYR config) {
        int i;
        int iIntValue;
        float fApplyDimension;
        final long jPow;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (DuxConfig.LIZ && HpPinTopAdaptPadExp.LIZ()) {
            i = R.layout.__res_0x7f0d1591;
        } else {
            i = R.layout.__res_0x7f0d1590;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJFF = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yns);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJII = viewGroup;
        View view = config.LIZLLL;
        View view2 = view;
        if (view == null) {
            if (config.LIZJ != null) {
                SmartImageView smartImageView = new SmartImageView(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
                smartImageView.getHierarchy().setFadeDuration(0);
                smartImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(config.LIZJ));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0824b0);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0csT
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
        CharSequence charSequence = config.LIZIZ;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        Integer num = config.LJ;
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
            this.LJIIIIZZ = new CountDownTimer(jIntValue, jPow) { // from class: X.0BNO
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS43S0100000_6(this, 484));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 485));
        viewInflate.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0LsO
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view3, Outline outline) {
                Drawable background;
                Rect rect = new Rect();
                if (view3 != null && (background = view3.getBackground()) != null) {
                    background.copyBounds(rect);
                }
                if (outline != null) {
                    outline.setRoundRect(rect, TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        });
        PopupWindow popupWindow = new PopupWindow(viewInflate, 0, -2);
        if (HpPinTopAdaptPadExp.LIZ()) {
            fApplyDimension = 0.0f;
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        popupWindow.setElevation(fApplyDimension);
        popupWindow.setAnimationStyle(R.style.__res_0x7f1204cf);
        this.LJ = popupWindow;
    }
}
