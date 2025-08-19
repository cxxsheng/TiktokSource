package com.bytedance.android.ec.core.widget;

import X.C041E;
import X.C0XNL;
import X.C1G2J;
import X.RunnableC1358020lKn;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnvImpl;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ECHotAtmosphereView extends LinearLayout {
    public boolean a;
    public boolean b;
    public ECDraweeView c;
    public ECDraweeView d;
    public C041E e;
    public ViewGroup f;
    public Animator g;
    public Integer h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final LinkedList<ECHotAtmosphere> l;

    /* renamed from: m, reason: collision with root package name */
    public ECHotAtmosphere f5298m;
    public ECHotAtmosphere n;
    public boolean o;
    public Function0<Integer> p;
    public TextView q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5299t;
    public final Lazy u;
    public boolean v;
    public IHotAtmosphereViewCallback w;
    public boolean x;
    public C1G2J y;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasTransientState() {
        return false;
    }

    private final Paint getBorderPaint() {
        return (Paint) this.u.getValue();
    }

    private final RunnableC1358020lKn getHideHotAtmosphereAction() {
        return (RunnableC1358020lKn) this.r.getValue();
    }

    private final Path getPath() {
        return (Path) this.s.getValue();
    }

    private final Paint getSolidPaint() {
        return (Paint) this.f5299t.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback = this.w;
        if (iHotAtmosphereViewCallback != null) {
            iHotAtmosphereViewCallback.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback = this.w;
        if (iHotAtmosphereViewCallback != null) {
            iHotAtmosphereViewCallback.onDetachedFromWindow();
        }
        this.x = false;
    }

    public final void resetState() {
        this.l.clear();
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
        SystemClock.elapsedRealtime();
        this.i = false;
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f5298m = null;
    }

    public final void cancelAnimation() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator listener2;
        animate().setListener(null).cancel();
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && (viewPropertyAnimatorAnimate2 = viewGroup.animate()) != null && (listener2 = viewPropertyAnimatorAnimate2.setListener(null)) != null) {
            listener2.cancel();
        }
        ECDraweeView eCDraweeView = this.c;
        if (eCDraweeView != null && (viewPropertyAnimatorAnimate = eCDraweeView.animate()) != null && (listener = viewPropertyAnimatorAnimate.setListener(null)) != null) {
            listener.cancel();
        }
    }

    public final void LIZ() {
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback;
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback2;
        ECHotAtmosphere eCHotAtmospherePeek = this.l.peek();
        ECHotAtmosphere eCHotAtmosphere = this.f5298m;
        if (eCHotAtmosphere == null) {
            if (eCHotAtmospherePeek != null && (iHotAtmosphereViewCallback2 = this.w) != null) {
                iHotAtmosphereViewCallback2.LIZ(eCHotAtmospherePeek);
            }
        } else if (eCHotAtmospherePeek != null && eCHotAtmosphere != null) {
            if (eCHotAtmospherePeek.type != eCHotAtmosphere.type) {
                IHotAtmosphereViewCallback iHotAtmosphereViewCallback3 = this.w;
                if (iHotAtmosphereViewCallback3 != null) {
                    iHotAtmosphereViewCallback3.LIZ(eCHotAtmospherePeek);
                }
            } else {
                String str = eCHotAtmospherePeek.num;
                String str2 = eCHotAtmosphere.num;
                if (str != null && str2 != null && str.length() > 0 && str2.length() > 0 && !Intrinsics.areEqual(str, str2) && (iHotAtmosphereViewCallback = this.w) != null) {
                    iHotAtmosphereViewCallback.LIZ(eCHotAtmospherePeek);
                }
            }
        }
        ECHotAtmosphere eCHotAtmosphere2 = this.f5298m;
        ECHotAtmosphere eCHotAtmospherePeek2 = this.l.peek();
        if (eCHotAtmosphere2 != null && eCHotAtmospherePeek2 != null && eCHotAtmosphere2.type != eCHotAtmospherePeek2.type) {
            if (!this.j && !this.k) {
                IHotAtmosphereViewCallback iHotAtmosphereViewCallback4 = this.w;
                if (iHotAtmosphereViewCallback4 != null) {
                    iHotAtmosphereViewCallback4.onSwitchType(this.l.peek());
                }
                this.j = true;
                ViewPropertyAnimator duration = animate().alpha(0.0f).setDuration(300L);
                AnimatorUtilsKt.doOnEnd(duration, new ALambdaS934S0100000_50(this, 32));
                duration.start();
                return;
            }
            return;
        }
        if (this.l.size() <= 0) {
            return;
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            ECHotAtmosphere eCHotAtmospherePeekFirst = this.l.peekFirst();
            if (eCHotAtmospherePeekFirst != null) {
                LJIIIZ(eCHotAtmospherePeekFirst);
            }
        }
        if (!this.i) {
            return;
        }
        LJI(false);
    }

    public final void setCallback(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        this.w = iHotAtmosphereViewCallback;
    }

    public final void setDegradeModeCallback(Function0<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.p = callback;
    }

    public final void setMaxWidth(int i) {
        this.h = Integer.valueOf(i);
    }

    public final float LIZJ(float f) {
        return UIUtils.dip2Px(getContext(), f);
    }

    public final void LJIIIIZZ(boolean z) {
        if (this.o) {
            setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            if (z) {
                viewGroup.setVisibility(8);
                return;
            }
            viewGroup.animate().cancel();
            viewGroup.setVisibility(0);
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationX(0.0f);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ech20", "com_bytedance_android_ec_core_widget_ECHotAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(boolean z) {
        long j;
        Animator animator = this.g;
        if ((animator != null && animator.isRunning()) || this.j) {
            return;
        }
        ECHotAtmosphere eCHotAtmosphere = this.f5298m;
        ECHotAtmosphere eCHotAtmospherePeekFirst = this.l.peekFirst();
        if (eCHotAtmosphere != null && eCHotAtmospherePeekFirst != null && eCHotAtmosphere.type != eCHotAtmospherePeekFirst.type && !z) {
            return;
        }
        ECHotAtmosphere eCHotAtmospherePoll = this.l.poll();
        ViewGroup viewGroup = this.f;
        if (eCHotAtmospherePoll != null && viewGroup != null) {
            ECHotAtmosphere eCHotAtmosphere2 = eCHotAtmospherePoll;
            this.f5298m = eCHotAtmosphere2;
            LJIIIIZZ(false);
            TimonTransmit.android_view_View_removeCallbacks(this, getHideHotAtmosphereAction());
            Function0<Integer> function0 = this.p;
            if (function0 != null && function0.invoke().intValue() >= 2) {
                LJI(false);
            } else {
                AnimatorSet animatorSetLIZ = AnimatorUtilsKt.LIZ(viewGroup, 1.0f, 1.3f, 1.0f);
                animatorSetLIZ.setDuration(250L);
                AnimatorUtilsKt.doOnEnd(animatorSetLIZ, new ALambdaS934S0100000_50(this, 33));
                animatorSetLIZ.start();
                this.g = animatorSetLIZ;
            }
            LJIIIZ(eCHotAtmosphere2);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        if (this.o) {
            if (this.a) {
                j = 2000;
            } else {
                j = 1000;
            }
            TimonTransmit.android_view_View_removeCallbacks(this, getHideHotAtmosphereAction());
            TimonTransmit.android_view_View_postDelayed(this, getHideHotAtmosphereAction(), j);
        }
    }

    public final void LJIIIZ(ECHotAtmosphere eCHotAtmosphere) {
        int i;
        SpannableStringBuilderEnvImpl spannableStringBuilderEnvImpl;
        SpannedString spannedStringBuildSpannableString;
        TextView textView;
        String strString;
        boolean z;
        ECHotAtmosphere eCHotAtmosphere2;
        ECDraweeView eCDraweeView = this.c;
        if (eCDraweeView != null) {
            if (this.o) {
                String str = eCHotAtmosphere.img;
                if (str == null) {
                    str = "";
                }
                eCDraweeView.setImageURI(Uri.parse(str));
            } else {
                Object tag = eCDraweeView.getTag();
                if (!(tag instanceof ECHotAtmosphere) || (eCHotAtmosphere2 = (ECHotAtmosphere) tag) == null || eCHotAtmosphere2.type != eCHotAtmosphere.type) {
                    eCDraweeView.setTag(eCHotAtmosphere);
                    Function0<Integer> function0 = this.p;
                    if (function0 != null && function0.invoke().intValue() >= 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    eCDraweeView.setAutoPlayAnimation(!z);
                    ECFrescoHelper.bindImage(eCDraweeView, eCHotAtmosphere.img);
                }
            }
        }
        String str2 = eCHotAtmosphere.topImg;
        if (str2 != null && str2.length() > 0) {
            ECDraweeView eCDraweeView2 = this.d;
            if (eCDraweeView2 != null) {
                eCDraweeView2.setVisibility(0);
            }
            ECFrescoHelper.bindImage(this.d, eCHotAtmosphere.topImg);
        } else {
            ECDraweeView eCDraweeView3 = this.d;
            if (eCDraweeView3 != null) {
                eCDraweeView3.setVisibility(8);
            }
        }
        if (this.o && (textView = this.q) != null) {
            if (StringUtilsKt.isNonNullOrEmpty(eCHotAtmosphere.prefix)) {
                strString = eCHotAtmosphere.prefix;
            } else {
                int i2 = eCHotAtmosphere.type;
                if (i2 != 10001) {
                    if (i2 != 10002) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        strString = PluginResourcesKt.string(context, R.string.__res_0x7f11829c);
                    } else {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        strString = PluginResourcesKt.string(context2, R.string.__res_0x7f1182a1);
                    }
                } else {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    strString = PluginResourcesKt.string(context3, R.string.__res_0x7f11829c);
                }
            }
            textView.setText(strString);
        }
        C041E c041e = this.e;
        if (c041e != null) {
            int numInt = eCHotAtmosphere.getNumInt();
            int i3 = 20;
            int i4 = 11;
            if (this.o) {
                SpannableStringBuilderEnvImpl spannableStringBuilderEnvImpl2 = new SpannableStringBuilderEnvImpl(new SpannableStringBuilder());
                if (this.a) {
                    i4 = 14;
                }
                spannableStringBuilderEnvImpl2.LJ(i4, new ALambdaS891S0100000_7(this, 35));
                SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl2, (int) LIZJ(2.0f), 0, null, 6, null);
                if (!this.a) {
                    i3 = 15;
                }
                spannableStringBuilderEnvImpl2.LJ(i3, new ALambdaS112S0101000_7(this, numInt, 0));
                spannedStringBuildSpannableString = spannableStringBuilderEnvImpl2.buildSpannableString();
            } else {
                SpannableStringBuilderEnvImpl spannableStringBuilderEnvImpl3 = new SpannableStringBuilderEnvImpl(new SpannableStringBuilder());
                int i5 = eCHotAtmosphere.type;
                if (i5 == 2 || i5 == 1) {
                    C1G2J c1g2j = this.y;
                    if (c1g2j != null) {
                        i = c1g2j.LIZJ;
                    } else if (this.a) {
                        i = 12;
                    } else {
                        i = 11;
                    }
                    spannableStringBuilderEnvImpl3.LJ(i, AFLambdaS410S0000000_50.get$arr$(11));
                    SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl3, (int) LIZJ(1.0f), 0, null, 6, null);
                }
                C1G2J c1g2j2 = this.y;
                if (c1g2j2 != null) {
                    i3 = c1g2j2.LIZLLL;
                } else if (!this.a) {
                    i3 = 15;
                }
                spannableStringBuilderEnvImpl3.LJ(i3, new ALambdaS94S0201000_50(eCHotAtmosphere, numInt, this, 3));
                if (eCHotAtmosphere.type == 2 && eCHotAtmosphere.uiType == 2 && (eCHotAtmosphere.getNumInt() < 500 || eCHotAtmosphere.getNumInt() >= 10000)) {
                    spannableStringBuilderEnvImpl = spannableStringBuilderEnvImpl3;
                    SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl3, (int) LIZJ(2.5f), 0, null, 6, null);
                    C1G2J c1g2j3 = this.y;
                    if (c1g2j3 != null) {
                        i4 = c1g2j3.LJ;
                    } else if (this.a) {
                        i4 = 13;
                    }
                    spannableStringBuilderEnvImpl.LJ(i4, new ALambdaS522S0200000_50(eCHotAtmosphere, this, 8));
                } else {
                    spannableStringBuilderEnvImpl = spannableStringBuilderEnvImpl3;
                }
                spannedStringBuildSpannableString = spannableStringBuilderEnvImpl.buildSpannableString();
            }
            c041e.setText(spannedStringBuildSpannableString);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        boolean z;
        boolean z2;
        int iColor;
        int[] cacheBgColors;
        int i;
        int iColor2;
        int i2;
        float[] fArr;
        char c;
        char c2;
        boolean z3;
        float[] fArr2;
        ECHotAtmosphere eCHotAtmosphere;
        ECHotAtmosphere eCHotAtmosphere2;
        List<String> list;
        Object objFirstOrNull;
        List<String> list2;
        Object objFirstOrNull2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ECHotAtmosphere eCHotAtmospherePeek = this.f5298m;
        if (eCHotAtmospherePeek == null && (eCHotAtmospherePeek = this.l.peek()) == null) {
            return;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), eCHotAtmospherePeek.leftMargin);
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0.0f;
        }
        float width = getWidth() - fDip2Px;
        float height2 = getHeight() - height;
        if (!this.v && (eCHotAtmosphere2 = this.n) != null && eCHotAtmosphere2.type == eCHotAtmospherePeek.type && eCHotAtmosphere2.leftMargin == eCHotAtmospherePeek.leftMargin && (list = eCHotAtmosphere2.bgColors) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null && (list2 = eCHotAtmospherePeek.bgColors) != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null && Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2)) {
            z = false;
        } else {
            z = true;
        }
        if (!this.v && (eCHotAtmosphere = this.n) != null && eCHotAtmosphere.leftMargin == eCHotAtmospherePeek.leftMargin) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.n = eCHotAtmospherePeek;
        int i3 = eCHotAtmospherePeek.uiType;
        int[] cacheBorderColors = null;
        if (i3 != 1) {
            if (i3 != 2) {
                i = 2;
                cacheBgColors = null;
            } else {
                cacheBgColors = eCHotAtmospherePeek.getCacheBgColors();
                i = 2;
            }
        } else {
            C1G2J c1g2j = this.y;
            if (c1g2j != null && c1g2j.LJFF) {
                cacheBgColors = eCHotAtmospherePeek.getCacheBgColors();
                i = 2;
            } else {
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String str = eCHotAtmospherePeek.bgColor;
                eCColorUtils.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                if (numLIZIZ != null) {
                    iColor = numLIZIZ.intValue();
                } else {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iColor = PluginResourcesKt.color(context, R.color.__res_0x7f061a10);
                }
                float f = 255;
                i = 2;
                cacheBgColors = new int[]{ColorUtils.setAlphaComponent(iColor, (int) (0.8f * f)), ColorUtils.setAlphaComponent(iColor, (int) (f * 0.6f)), 0};
            }
        }
        int i4 = eCHotAtmospherePeek.uiType;
        if (i4 != 1) {
            if (i4 == i) {
                cacheBorderColors = eCHotAtmospherePeek.getCacheBorderColors();
            }
        } else {
            C1G2J c1g2j2 = this.y;
            if (c1g2j2 != null && c1g2j2.LJFF) {
                cacheBorderColors = eCHotAtmospherePeek.getCacheBorderColors();
            } else {
                ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
                String str2 = eCHotAtmospherePeek.borderColor;
                eCColorUtils2.getClass();
                Integer numLIZIZ2 = ECColorUtils.LIZIZ(str2);
                if (numLIZIZ2 != null) {
                    iColor2 = numLIZIZ2.intValue();
                } else {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iColor2 = PluginResourcesKt.color(context2, R.color.__res_0x7f061a10);
                }
                float f2 = 255;
                cacheBorderColors = new int[]{ColorUtils.setAlphaComponent(iColor2, (int) (0.8f * f2)), ColorUtils.setAlphaComponent(iColor2, (int) (0.6f * f2)), 0};
            }
        }
        C1G2J c1g2j3 = this.y;
        if (c1g2j3 != null && (fArr = c1g2j3.LJI) != null) {
            i2 = 3;
        } else {
            i2 = 3;
            fArr = new float[]{0.0f, 0.8f, 1.0f};
        }
        if (z) {
            if (cacheBgColors != null && cacheBgColors.length == i2 && cacheBorderColors != null && cacheBorderColors.length == i2) {
                c = 2;
                c2 = 3;
                getSolidPaint().setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, cacheBgColors, fArr, Shader.TileMode.CLAMP));
                getBorderPaint().setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, cacheBorderColors, fArr, Shader.TileMode.CLAMP));
            } else {
                c = 2;
                c2 = 3;
                getSolidPaint().setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, -1728053248, 0, Shader.TileMode.CLAMP));
            }
        } else {
            c = 2;
            c2 = 3;
        }
        if (z2) {
            float height3 = getHeight() / 2.0f;
            getPath().reset();
            C1G2J c1g2j4 = this.y;
            if (c1g2j4 != null && (fArr2 = c1g2j4.LJII) != null) {
                if (fArr2.length == 0) {
                    getPath().addRect(fDip2Px, height2, fDip2Px + width, height2 + height, Path.Direction.CW);
                } else {
                    getPath().addRoundRect(new RectF(fDip2Px, height2, width + fDip2Px, height + height2), fArr2, Path.Direction.CW);
                }
            } else {
                Path path = getPath();
                RectF rectF = new RectF(fDip2Px, height2, width + fDip2Px, height + height2);
                float[] fArr3 = new float[8];
                fArr3[0] = height3;
                fArr3[1] = height3;
                fArr3[c] = 0.0f;
                fArr3[c2] = 0.0f;
                fArr3[4] = 0.0f;
                fArr3[5] = 0.0f;
                fArr3[6] = height3;
                fArr3[7] = height3;
                path.addRoundRect(rectF, fArr3, Path.Direction.CW);
            }
        }
        C1G2J c1g2j5 = this.y;
        if (c1g2j5 != null && c1g2j5.LJIIJ) {
            z3 = true;
        } else {
            z3 = true;
            canvas.drawPath(getPath(), getSolidPaint());
        }
        C1G2J c1g2j6 = this.y;
        if ((c1g2j6 != null && c1g2j6.LJIIJJI == z3) || cacheBorderColors == null || cacheBorderColors.length <= 0) {
            return;
        }
        canvas.drawPath(getPath(), getBorderPaint());
    }

    public final void setVisibleToUser(boolean z, boolean z2) {
        this.i = z;
        if (z2) {
            LJI(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHotAtmosphereView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new LinkedList<>();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 32));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(212));
        this.f5299t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 5));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 4));
        this.v = true;
        setWillNotDraw(false);
        setClipToPadding(false);
        setOrientation(1);
    }

    public static String LIZLLL(int i, int i2) {
        if (i2 != 2) {
            if (i >= 9999) {
                return "9999+";
            }
            return String.valueOf(i);
        }
        if (i > 9999) {
            if ((i / 1000) % 10 == 0) {
                return String.valueOf(i / 10000);
            }
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i / 10000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return String.valueOf(i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C041E c041e;
        int measuredWidth;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int measuredWidth2 = 0;
        if (this.b && !this.a && !this.x) {
            this.x = true;
            LIZIZ(0, this, false);
        }
        Integer numValueOf = this.h;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(View.MeasureSpec.getSize(i));
        }
        if (getLayoutParams().width != -1) {
            i = View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE);
        }
        if (!this.a) {
            ECDraweeView eCDraweeView = this.d;
            if (eCDraweeView != null && eCDraweeView.getVisibility() != 8) {
                i3 = -eCDraweeView.getMeasuredHeight();
            } else {
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.topMargin != i3) {
                marginLayoutParams.topMargin = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > numValueOf.intValue()) {
            setMeasuredDimension(numValueOf.intValue(), getMeasuredHeight());
        }
        if (getMeasuredWidth() > 0 && (c041e = this.e) != null) {
            int measuredWidth3 = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
            ECDraweeView eCDraweeView2 = this.c;
            if (eCDraweeView2 != null) {
                measuredWidth = eCDraweeView2.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i4 = measuredWidth3 - measuredWidth;
            TextView textView = this.q;
            if (textView != null) {
                measuredWidth2 = textView.getMeasuredWidth();
            }
            int i5 = i4 - measuredWidth2;
            if (c041e.getMeasuredWidth() != 0) {
                float measuredWidth4 = i5 / c041e.getMeasuredWidth();
                if (measuredWidth4 < 1.0f && measuredWidth4 > 0.0f) {
                    c041e.setScaleX(measuredWidth4);
                    c041e.setScaleY(measuredWidth4);
                    c041e.setPivotX(0.0f);
                    c041e.setPivotY(c041e.getMeasuredHeight() / 2.0f);
                    return;
                }
            }
            c041e.setScaleX(1.0f);
            c041e.setScaleY(1.0f);
        }
    }

    public static void LIZIZ(int i, View view, boolean z) {
        View view2;
        if (!z && i <= 4 && view != null) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            LIZIZ(i + 1, view2, view instanceof RecyclerView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setHotAtmosphere(com.bytedance.android.ec.model.response.ECHotAtmosphere r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.facebook.imagepipeline.core.ImagePipeline r2 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            if (r2 == 0) goto L38
            java.lang.String r0 = r6.img
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L38
            java.lang.String r0 = r6.img     // Catch: java.lang.Throwable -> L25
            com.facebook.imagepipeline.request.ImageRequest r1 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)     // Catch: java.lang.Throwable -> L25
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.Throwable -> L25
            com.facebook.datasource.DataSource r0 = r2.prefetchToDiskCache(r1, r0)     // Catch: java.lang.Throwable -> L25
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L25
            goto L38
        L25:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.w.ech20"
            java.lang.String r0 = "pre3ic"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L38:
            if (r7 == 0) goto Lcc
            com.bytedance.android.ec.model.response.ECHotAtmosphere r3 = r6.copy()
            java.lang.String r0 = "copy(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.util.LinkedList<com.bytedance.android.ec.model.response.ECHotAtmosphere> r0 = r5.l
            java.lang.Object r0 = r0.peek()
            com.bytedance.android.ec.model.response.ECHotAtmosphere r0 = (com.bytedance.android.ec.model.response.ECHotAtmosphere) r0
            r2 = 1
            if (r0 == 0) goto Lc6
            int r1 = r0.type
            int r0 = r3.type
            if (r1 != r0) goto Lc6
        L54:
            java.util.LinkedList<com.bytedance.android.ec.model.response.ECHotAtmosphere> r0 = r5.l
            java.lang.Object r4 = r0.peekLast()
            com.bytedance.android.ec.model.response.ECHotAtmosphere r4 = (com.bytedance.android.ec.model.response.ECHotAtmosphere) r4
            if (r4 != 0) goto L60
            com.bytedance.android.ec.model.response.ECHotAtmosphere r4 = r5.f5298m
        L60:
            boolean r0 = r5.o
            if (r0 == 0) goto L7c
            java.lang.String r0 = r3.prefix
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L7c
            boolean r0 = r3.isEquals(r4)
        L70:
            r2 = r2 ^ r0
            if (r2 == 0) goto L78
        L73:
            java.util.LinkedList<com.bytedance.android.ec.model.response.ECHotAtmosphere> r0 = r5.l
            r0.offer(r3)
        L78:
            r5.LIZ()
            return
        L7c:
            int r1 = r3.type
            r0 = 2
            if (r1 == r0) goto L9f
            r0 = 4
            if (r1 == r0) goto L92
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r1 == r0) goto L8d
            r0 = 10002(0x2712, float:1.4016E-41)
            if (r1 == r0) goto L8d
            goto L73
        L8d:
            boolean r0 = r3.isEquals(r4)
            goto L70
        L92:
            if (r4 == 0) goto L73
            int r1 = r4.getNumInt()
            int r0 = r3.getNumInt()
            if (r1 >= r0) goto L78
            goto L73
        L9f:
            if (r4 == 0) goto L73
            int r1 = r4.getNumInt()
            int r0 = r3.getNumInt()
            if (r1 >= r0) goto L78
            int r1 = r4.getNumInt()
            int r0 = r4.uiType
            java.lang.String r2 = LIZLLL(r1, r0)
            int r1 = r3.getNumInt()
            int r0 = r4.uiType
            java.lang.String r0 = LIZLLL(r1, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L78
            goto L73
        Lc6:
            java.util.LinkedList<com.bytedance.android.ec.model.response.ECHotAtmosphere> r0 = r5.l
            r0.clear()
            goto L54
        Lcc:
            java.util.LinkedList<com.bytedance.android.ec.model.response.ECHotAtmosphere> r0 = r5.l
            r0.clear()
            r5.cancelAnimation()
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.setAlpha(r0)
            r5.f5298m = r6
            r5.LJIIIIZZ(r8)
            r5.LJIIIZ(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.widget.ECHotAtmosphereView.setHotAtmosphere(com.bytedance.android.ec.model.response.ECHotAtmosphere, boolean, boolean):void");
    }

    public final void LJ(boolean z, boolean z2, C1G2J c1g2j) {
        Float f;
        float fLIZJ;
        float f2;
        float f3;
        this.y = c1g2j;
        this.a = z;
        this.o = z2;
        int i = 1;
        this.b = true;
        if (getChildCount() == 0) {
            if (c1g2j != null) {
                f = c1g2j.LJIIIZ;
            } else {
                f = null;
            }
            float f4 = 20.0f;
            if (f != null) {
                fLIZJ = LIZJ(c1g2j.LJIIIZ.floatValue());
            } else if (z) {
                fLIZJ = LIZJ(8.0f);
            } else {
                fLIZJ = LIZJ(20.0f);
            }
            setPadding(0, 0, (int) fLIZJ, 0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
            eCDraweeView.setAdjustMode(1);
            this.d = eCDraweeView;
            eCDraweeView.setAutoPlayAnimation(true);
            if (c1g2j != null) {
                f2 = c1g2j.LIZ;
            } else if (z) {
                f2 = 14.0f;
            } else {
                f2 = 11.67f;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new LinearLayout.LayoutParams(-1, (int) LIZJ(f2)));
            addView(eCDraweeView);
            if (c1g2j != null) {
                f4 = c1g2j.LIZIZ;
            } else if (z) {
                f4 = 24.0f;
            }
            int iLIZJ = (int) LIZJ(f4);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            if (z2) {
                linearLayout.setGravity(16);
                int iLIZJ2 = (int) LIZJ(18.0f);
                Context context2 = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ECDraweeView eCDraweeView2 = new ECDraweeView(context2, null, 0);
                this.c = eCDraweeView2;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZJ2, iLIZJ2);
                eCDraweeView2.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(iLIZJ2 / 2.0f));
                layoutParams.leftMargin = (int) LIZJ(3.0f);
                layoutParams.rightMargin = (int) LIZJ(3.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams);
                linearLayout.addView(eCDraweeView2);
                TextView textView = new TextView(linearLayout.getContext());
                this.q = textView;
                textView.setIncludeFontPadding(false);
                textView.setTextColor(-1);
                textView.setTextSize(1, 10.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
                linearLayout.addView(textView);
            } else {
                linearLayout.setGravity(80);
                Context context3 = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ECDraweeView eCDraweeView3 = new ECDraweeView(context3, null, 0);
                this.c = eCDraweeView3;
                eCDraweeView3.setAdjustMode(1);
                eCDraweeView3.setAutoPlayAnimation(true);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, iLIZJ);
                layoutParams2.gravity = 80;
                if (c1g2j != null) {
                    f3 = c1g2j.LJIIIIZZ;
                } else {
                    f3 = 0.0f;
                }
                layoutParams2.rightMargin = (int) LIZJ(f3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView3, layoutParams2);
                linearLayout.addView(eCDraweeView3);
            }
            FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
            this.f = frameLayout;
            frameLayout.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, iLIZJ));
            Context context4 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            C041E c041e = new C041E(context4);
            this.e = c041e;
            c041e.setIncludeFontPadding(false);
            if (z2) {
                i = 3;
            }
            c041e.setTypeface(null, i);
            c041e.setTextColor(-1);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c041e, layoutParams3);
            frameLayout.addView(c041e);
            linearLayout.addView(frameLayout);
            addView(linearLayout);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding((int) LIZJ(2.0f), 0, 0, 0);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.v = true;
        }
    }
}
