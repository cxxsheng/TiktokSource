package com.bytedance.android.livesdk.chatroom.tetris.vr;

import X.C0XNL;
import X.C1660406Vj;
import Y.AObjectS65S0200000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceCursorView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes46.dex */
public final class VrAudienceCursorView extends FrameLayout {
    public static final /* synthetic */ int s = 0;
    public DataCenter a;
    public float b;
    public Map<String, Function1<C1660406Vj, Unit>> c;
    public Map<String, Function1<C1660406Vj, Unit>> d;
    public Disposable e;
    public LayoutInflater f;
    public ImageView g;
    public boolean h;
    public int i;
    public int j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6338m;
    public float n;
    public boolean o;
    public AObjectS65S0200000_3 p;
    public boolean q;
    public boolean r;

    public final void LIZIZ() {
        getViewSize();
    }

    public final boolean getCursorFocused() {
        return this.h;
    }

    public final float getCursorHeight() {
        return this.n;
    }

    public final boolean getCursorMoved() {
        return this.r;
    }

    public final boolean getCursorPosChanged() {
        return this.o;
    }

    public final float getCursorWidth() {
        return this.f6338m;
    }

    public final DataCenter getDataCenter() {
        return this.a;
    }

    public final Map<String, Function1<C1660406Vj, Unit>> getDragPosFilters() {
        return this.c;
    }

    public final Disposable getEventListener() {
        return this.e;
    }

    public final boolean getFirstMeasure() {
        return this.q;
    }

    public final Map<String, Function1<C1660406Vj, Unit>> getLandingPosFilters() {
        return this.d;
    }

    public final int getRootHeight() {
        return this.j;
    }

    public final float getRootLeft() {
        return this.k;
    }

    public final float getRootTop() {
        return this.l;
    }

    public final int getRootWidth() {
        return this.i;
    }

    public final ImageView getVrCursor() {
        return this.g;
    }

    public final float getVrCursorAngle() {
        return this.b;
    }

    public final LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.f;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inflater");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void getViewSize() {
        this.i = getMeasuredWidth();
        this.j = getMeasuredHeight();
        this.k = LayoutParamExtensionsKt.LJFF(this);
        this.l = LayoutParamExtensionsKt.LJII(this);
        if (this.g != null) {
            this.f6338m = r1.getMeasuredWidth();
            this.n = r1.getMeasuredHeight();
        }
        ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 109);
        this.c.put("edge", aLambdaS933S0100000_49);
        this.d.put("edge", aLambdaS933S0100000_49);
    }

    public final void setCursorFocused(boolean z) {
        this.h = z;
    }

    public final void setCursorHeight(float f) {
        this.n = f;
    }

    public final void setCursorMoved(boolean z) {
        this.r = z;
    }

    public final void setCursorPosChanged(boolean z) {
        this.o = z;
    }

    public final void setCursorWidth(float f) {
        this.f6338m = f;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    public final void setEventListener(Disposable disposable) {
        this.e = disposable;
    }

    public final void setFirstMeasure(boolean z) {
        this.q = z;
    }

    public final void setRootHeight(int i) {
        this.j = i;
    }

    public final void setRootLeft(float f) {
        this.k = f;
    }

    public final void setRootTop(float f) {
        this.l = f;
    }

    public final void setRootWidth(int i) {
        this.i = i;
    }

    public final void setVrCursor(ImageView imageView) {
        this.g = imageView;
    }

    public final void setDragPosFilters(Map<String, Function1<C1660406Vj, Unit>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.c = map;
    }

    public final void setInflater(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<set-?>");
        this.f = layoutInflater;
    }

    public final void setLandingPosFilters(Map<String, Function1<C1660406Vj, Unit>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.d = map;
    }

    public final void setVrAngle(final float f) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceCursorView.setVrAngle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                VrAudienceCursorView.this.setVrCursorAngle(f);
                return Unit.INSTANCE;
            }
        });
    }

    public final void setVrCursorAngle(float f) {
        this.b = f;
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setRotation(f);
        }
    }

    public final void LIZ(C1660406Vj pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        float f = 2;
        float f2 = (pos.LIZ - (this.f6338m / f)) - this.k;
        float f3 = (pos.LIZIZ - (this.n / f)) - this.l;
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setTranslationX(f2);
            imageView.setTranslationY(f3);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceCursorView", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceCursorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth != this.i || measuredHeight != this.j) {
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.1ESS
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    this.a.LIZIZ();
                    VrAudienceCursorView vrAudienceCursorView = this.a;
                    if (vrAudienceCursorView.f6338m > 0.0f && vrAudienceCursorView.n > 0.0f && vrAudienceCursorView.i > 0 && vrAudienceCursorView.j > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        VrAudienceCursorView vrAudienceCursorView2 = this.a;
                        if (vrAudienceCursorView2.q) {
                            vrAudienceCursorView2.q = false;
                            Ref.IntRef intRef = new Ref.IntRef();
                            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                            if (currentClient != null) {
                                AObjectS65S0200000_3 aObjectS65S0200000_3 = new AObjectS65S0200000_3(vrAudienceCursorView2, intRef, 8);
                                currentClient.getEventHub().getVrViewAngleChange().observeForever(aObjectS65S0200000_3);
                                vrAudienceCursorView2.p = aObjectS65S0200000_3;
                            }
                        }
                        if (!vrAudienceCursorView2.r) {
                            float f = vrAudienceCursorView2.f6338m;
                            float f2 = 2;
                            vrAudienceCursorView2.LIZ(new C1660406Vj((f / f2) + vrAudienceCursorView2.k, (vrAudienceCursorView2.j + vrAudienceCursorView2.l) - (vrAudienceCursorView2.n / f2), f));
                        } else {
                            ImageView imageView = vrAudienceCursorView2.g;
                            if (imageView != null) {
                                vrAudienceCursorView2.LIZLLL(imageView.getTranslationX() + (imageView.getMeasuredWidth() / 2), imageView.getTranslationY() + (imageView.getMeasuredHeight() / 2));
                            }
                        }
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VrAudienceCursorView(Context context, AttributeSet attrs) throws Throwable {
        ViewGroup viewGroup;
        ImageView imageView;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        setInflater(layoutInflaterFrom);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getInflater(), R.layout.__res_0x7f0d432d, this, true);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            Object objLast = SequencesKt___SequencesKt.last(UtilityKotlinExtentionsKt.LJII(viewGroup));
            if ((objLast instanceof ImageView) && (imageView = (ImageView) objLast) != null) {
                this.g = imageView;
            }
        }
        this.q = true;
    }

    public final boolean LIZJ(float f, float f2) {
        if (this.g == null) {
            return false;
        }
        getViewSize();
        ImageView imageView = this.g;
        Intrinsics.checkNotNull(imageView);
        if (f < imageView.getTranslationX() + this.k) {
            return false;
        }
        ImageView imageView2 = this.g;
        Intrinsics.checkNotNull(imageView2);
        if (f2 < imageView2.getTranslationY() + this.l) {
            return false;
        }
        ImageView imageView3 = this.g;
        Intrinsics.checkNotNull(imageView3);
        float translationX = imageView3.getTranslationX() + this.k;
        Intrinsics.checkNotNull(this.g);
        if (f > translationX + r0.getMeasuredWidth()) {
            return false;
        }
        ImageView imageView4 = this.g;
        Intrinsics.checkNotNull(imageView4);
        float translationY = imageView4.getTranslationY() + this.l;
        Intrinsics.checkNotNull(this.g);
        if (f2 > translationY + r0.getMeasuredHeight()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(float f, float f2) {
        if (this.g == null) {
            return;
        }
        float f3 = this.f6338m;
        C1660406Vj c1660406Vj = new C1660406Vj(f, f2, f3);
        float f4 = c1660406Vj.LIZ;
        float f5 = this.k;
        float f6 = f4 - f5;
        int i = this.i;
        if (f6 < i / 2) {
            c1660406Vj.LIZ = (f3 / 2) + f5;
        } else {
            c1660406Vj.LIZ = (i + f5) - (f3 / 2);
        }
        Iterator<Map.Entry<String, Function1<C1660406Vj, Unit>>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().invoke(c1660406Vj);
        }
        LIZ(c1660406Vj);
    }
}
