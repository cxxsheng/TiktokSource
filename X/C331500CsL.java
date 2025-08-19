package X;

import Y.ACListenerS20S0200000_7;
import Y.ACListenerS5S0201000_7;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantNative;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.TabClickType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0CsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331500CsL extends FrameLayout implements InterfaceC331050Crc<HeaderPendantNative>, InterfaceC331600CsV {
    public static final /* synthetic */ int o = 0;
    public final InterfaceC330420Cqb a;
    public boolean b;
    public Boolean c;
    public boolean d;
    public int e;
    public List<C331490CsK> f;
    public final AnonymousClass0424 g;
    public C331510CsM h;
    public C331490CsK i;
    public boolean j;
    public boolean k;
    public HeaderPendantNative l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f1474m;
    public final RectF n;

    static {
        new C2222808gZ();
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZIZ() {
        int i;
        if (getVisibility() != 8) {
            Device.LIZ.getClass();
            if (Device.LIZ() && !this.a.LJFF() && !this.a.isExpanded()) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
    }

    public final boolean LJIIIIZZ() {
        int size;
        int iIntValue;
        Integer maxTabNum;
        List<C331490CsK> list = this.f;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        HeaderPendantNative headerPendantNative = this.l;
        if (headerPendantNative != null && (maxTabNum = headerPendantNative.getMaxTabNum()) != null) {
            iIntValue = maxTabNum.intValue();
        } else {
            iIntValue = 4;
        }
        if (size <= iIntValue) {
            return false;
        }
        Device.LIZ.getClass();
        if (Device.LIZ() && !this.a.LJFF()) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        int i;
        final C331490CsK c331490CsK;
        boolean z;
        boolean z2;
        TextView textView;
        int i2;
        boolean z3;
        String strLIZLLL;
        C331490CsK c331490CsK2;
        List<C331490CsK> list = this.f;
        if (list != null) {
            i = 0;
            for (Object obj : list) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C331490CsK c331490CsK3 = (C331490CsK) obj;
                if (this.e >= c331490CsK3.LJ() && this.e < c331490CsK3.LJ() + c331490CsK3.LJI()) {
                    break;
                } else {
                    i = i3;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        List<C331490CsK> list2 = this.f;
        if (list2 != null) {
            c331490CsK = (C331490CsK) CollectionsKt___CollectionsKt.getOrNull(list2, i);
        } else {
            c331490CsK = null;
        }
        if (c331490CsK == null) {
            setVisibility(8);
            return;
        }
        if (getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        setVisibility(0);
        String strLIZIZ = c331490CsK.LIZIZ(this.e);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((this.e - c331490CsK.LJ()) + 1);
            sb.append('/');
            sb.append(c331490CsK.LJI());
            strLIZIZ = StringBuilderCache.release(sb);
            List<C331490CsK> list3 = this.f;
            if (list3 == null || list3.size() != 1) {
                if (c331490CsK.LJI() > 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c331490CsK.LIZLLL());
                    sb2.append(strLIZIZ);
                    strLIZIZ = StringBuilderCache.release(sb2);
                } else {
                    strLIZIZ = c331490CsK.LIZLLL();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                }
            }
        }
        if (this.b || (this.a.getAnchorV4VM().pl1().LJJ && LJIIIIZZ())) {
            Boolean bool = this.c;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                this.c = bool2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this.g);
            }
            AnonymousClass0424 anonymousClass0424 = this.g;
            if (anonymousClass0424.getChildCount() == 0) {
                Context context = anonymousClass0424.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TextView textViewLIZ = C2222808gZ.LIZ(context, strLIZIZ);
                ViewGroup.LayoutParams layoutParams = textViewLIZ.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                }
                layoutParams.width = -2;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewLIZ, layoutParams);
                textViewLIZ.setBackgroundResource(R.drawable.__res_0x7f080439);
                anonymousClass0424.addView(textViewLIZ);
                if (this.a.getAnchorV4VM().pl1().LJJ && LJIIIIZZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3 && !this.k) {
                    Context context2 = anonymousClass0424.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ImageView imageView = new ImageView(context2);
                    imageView.setImageResource(R.drawable.__res_0x7f08197e);
                    int iDip2Px = (int) UIUtils.dip2Px(context2, 4.0f);
                    imageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS20S0200000_7(anonymousClass0424, this, 11));
                    anonymousClass0424.addView(imageView, -2, -1);
                } else {
                    Context context3 = anonymousClass0424.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    ImageView imageView2 = new ImageView(context3);
                    imageView2.setImageResource(R.drawable.__res_0x7f081971);
                    int iDip2Px2 = (int) UIUtils.dip2Px(context3, 4.0f);
                    imageView2.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
                    anonymousClass0424.addView(imageView2, -2, -1);
                }
            }
            View childAt = anonymousClass0424.getChildAt(1);
            if (childAt != null) {
                List<C331490CsK> list4 = this.f;
                if (list4 != null && list4.size() == 1) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                childAt.setVisibility(i2);
            }
            View childAt2 = anonymousClass0424.getChildAt(0);
            if ((childAt2 instanceof TextView) && (textView = (TextView) childAt2) != null) {
                textView.setText(strLIZIZ);
            }
            C331510CsM c331510CsM = this.h;
            if (c331510CsM != null) {
                c331510CsM.setVisibility(8);
            }
        } else {
            Boolean bool3 = this.c;
            Boolean bool4 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool3, bool4)) {
                this.c = bool4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this.g);
            }
            if (this.h == null) {
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C331510CsM c331510CsM2 = new C331510CsM(context4);
                c331510CsM2.setBackgroundResource(R.drawable.__res_0x7f080439);
                this.h = c331510CsM2;
                addView(c331510CsM2, 0, new FrameLayout.LayoutParams(0, 0));
            }
            C331510CsM c331510CsM3 = this.h;
            if (c331510CsM3 != null) {
                c331510CsM3.setVisibility(0);
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            final AnonymousClass0424 anonymousClass04242 = this.g;
            List<C331490CsK> list5 = this.f;
            if (list5 == null || list5.size() != anonymousClass04242.getChildCount()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(anonymousClass04242);
                List<C331490CsK> list6 = this.f;
                if (list6 != null) {
                    int i4 = 0;
                    for (Object obj2 : list6) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C331490CsK c331490CsK4 = (C331490CsK) obj2;
                        Context context5 = anonymousClass04242.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String strLIZLLL2 = c331490CsK4.LIZLLL();
                        if (strLIZLLL2 == null) {
                            strLIZLLL2 = "";
                        }
                        TextView textViewLIZ2 = C2222808gZ.LIZ(context5, strLIZLLL2);
                        textViewLIZ2.setTag(c331490CsK4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZ2, new ACListenerS5S0201000_7(i4, c331490CsK4, this, 3));
                        anonymousClass04242.addView(textViewLIZ2);
                        i4 = i5;
                    }
                }
            }
            int childCount = anonymousClass04242.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt3 = anonymousClass04242.getChildAt(i6);
                Intrinsics.checkNotNull(childAt3, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView2 = (TextView) childAt3;
                if (!Intrinsics.areEqual(textView2.getTag(), c331490CsK)) {
                    Object tag = textView2.getTag();
                    if (!(tag instanceof C331490CsK) || (c331490CsK2 = (C331490CsK) tag) == null || (strLIZLLL = c331490CsK2.LIZLLL()) == null) {
                        strLIZLLL = "";
                    }
                    textView2.setText(strLIZLLL);
                } else {
                    intRef.element = i6;
                    textView2.setText(strLIZIZ);
                }
            }
            if (anonymousClass04242.getHasMeasuredButNotLayout()) {
                TimonTransmit.android_view_View_post(anonymousClass04242, new Runnable() { // from class: X.0CsS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int childCount2 = anonymousClass04242.getChildCount();
                        for (int i7 = 0; i7 < childCount2; i7++) {
                            anonymousClass04242.getChildAt(i7).requestLayout();
                        }
                        anonymousClass04242.invalidate();
                        this.LIZJ(intRef.element, c331490CsK, false, true);
                    }
                });
            }
            LIZJ(intRef.element, c331490CsK, !z, false);
        }
        if (!Intrinsics.areEqual(c331490CsK, this.i) && this.i != null) {
            LJII(i, false);
        }
        this.i = c331490CsK;
        if (!this.j) {
            this.j = true;
            List<C331490CsK> list7 = this.f;
            if (list7 != null) {
                Iterator<T> it = list7.iterator();
                int i7 = 0;
                while (it.hasNext()) {
                    it.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    this.a.getLogAbility().LJII(LJFF(i7));
                    i7 = i8;
                }
            }
        }
        LIZIZ();
    }

    @Override // X.InterfaceC331600CsV
    public final void LJIIJ(boolean z) {
        if (LJIIIIZZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this.g);
            LJIIJJI();
        }
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZLLL(boolean z) {
        if (getVisibility() == 0) {
            if (z) {
                C337470D4s.LIZJ(3, this, false);
            } else {
                C337470D4s.LJIIIZ(this);
            }
        }
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZ(HeaderPendantNative headerPendantNative) {
        List<C331490CsK> headerTabs;
        this.l = headerPendantNative;
        if (headerPendantNative != null) {
            headerTabs = headerPendantNative.getHeaderTabs();
        } else {
            headerTabs = null;
        }
        this.f = headerTabs;
        if (this.d) {
            boolean z = false;
            this.d = false;
            if (headerPendantNative != null && headerPendantNative.getExpand()) {
                z = true;
            }
            this.b = !z;
        }
        LJIIJJI();
    }

    public final Map<String, Object> LJFF(int i) {
        C331490CsK c331490CsK;
        Map<String, Object> mapLJII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C331490CsK> list = this.f;
        if (list != null && (c331490CsK = (C331490CsK) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (mapLJII = c331490CsK.LJII()) != null) {
            linkedHashMap.putAll(mapLJII);
            linkedHashMap.put("tab_rank", Integer.valueOf(i + 1));
        }
        return linkedHashMap;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.FoldableTabIndicatorLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_pendant_FoldableTabIndicatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = getHeight() / 2.0f;
        float dpFloat = DimensUtilKt.getDpFloat(Double.valueOf(0.5d));
        this.n.set(0.0f, 0.0f, getWidth(), getHeight());
        this.n.inset(dpFloat, dpFloat);
        this.f1474m.setStyle(Paint.Style.FILL);
        this.f1474m.setColor(1461065763);
        canvas.drawRoundRect(this.n, height, height, this.f1474m);
        float f = (-dpFloat) / 2;
        this.n.inset(f, f);
        this.f1474m.setStyle(Paint.Style.STROKE);
        this.f1474m.setStrokeWidth(dpFloat);
        this.f1474m.setColor(536870911);
        canvas.drawRoundRect(this.n, height, height, this.f1474m);
        super.onDraw(canvas);
    }

    @Override // X.InterfaceC331600CsV
    public final void onPageSelected(int i) {
        this.e = i;
        boolean zBooleanValue = true;
        if (!this.a.J9().isEmpty()) {
            Boolean bool = this.a.J9().get(Integer.valueOf(this.e));
            zBooleanValue = bool != null ? bool.booleanValue() : this.b;
        } else {
            HeaderPendantNative headerPendantNative = this.l;
            if (headerPendantNative != null && headerPendantNative.getExpand()) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue != this.b) {
            this.b = zBooleanValue;
            this.k = zBooleanValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
        }
        LJIIJJI();
    }

    @Override // X.InterfaceC331600CsV
    public final void LJ(int i, boolean z) {
        if (this.e == i && z != this.b) {
            this.k = z;
            this.b = z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this.g);
            LJIIJJI();
        }
    }

    public final void LJII(int i, boolean z) {
        TabClickType tabClickType;
        List<C331490CsK> list = this.f;
        if (list != null && CollectionsKt___CollectionsKt.getOrNull(list, i) != null) {
            C331230Cru logAbility = this.a.getLogAbility();
            if (z) {
                tabClickType = TabClickType.TYPE_CLICK;
            } else {
                tabClickType = TabClickType.TYPE_DRAW;
            }
            logAbility.LJI(tabClickType.getType(), LJFF(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C331500CsL(Context context, InterfaceC330420Cqb headAbility) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
        this.b = true;
        this.d = true;
        this.e = headAbility.getCurrentPosition();
        AnonymousClass0424 anonymousClass0424 = new AnonymousClass0424(context);
        this.g = anonymousClass0424;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f1474m = paint;
        this.n = new RectF();
        addView(anonymousClass0424, new FrameLayout.LayoutParams(-2, -1));
        setWillNotDraw(false);
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    public final void LIZJ(int i, C331490CsK c331490CsK, boolean z, boolean z2) {
        final View childAt;
        final boolean z3;
        final C331510CsM c331510CsM = this.h;
        if (c331510CsM != null && (childAt = this.g.getChildAt(i)) != null) {
            if (!z2 && Intrinsics.areEqual(c331510CsM.getTag(), c331490CsK)) {
                return;
            }
            if (c331510CsM.getTag() != null && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            c331510CsM.setTag(c331490CsK);
            View view = c331510CsM.a;
            if (view != null) {
                view.removeOnLayoutChangeListener(c331510CsM.b);
            }
            childAt.addOnLayoutChangeListener(c331510CsM.b);
            c331510CsM.a = childAt;
            c331510CsM.LIZ(childAt, false);
            TimonTransmit.android_view_View_post(c331510CsM, new Runnable() { // from class: X.0CsT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c331510CsM.animate().cancel();
                    if (z3) {
                        c331510CsM.animate().translationX(childAt.getX()).setDuration(250L).start();
                    } else {
                        c331510CsM.setTranslationX(childAt.getX());
                    }
                }
            });
        }
    }
}
