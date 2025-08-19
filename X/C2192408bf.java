package X;

import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NavigatorInfoStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2192408bf extends FrameLayout implements InterfaceC1354870lFi {
    public Aweme a;
    public String b;
    public final ArrayList<C2053807uP> c;
    public final ArrayList<View> d;
    public int e;
    public int f;
    public C1046503wK g;
    public C1054303xa h;
    public int i;
    public int j;
    public float k;
    public Function1<? super Integer, Unit> l;

    @Override // X.InterfaceC1354870lFi
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1354870lFi
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1354870lFi
    public final void LIZ() {
        this.i = 0;
        this.k = 0.0f;
        C1054303xa c1054303xa = this.h;
        if (c1054303xa != null) {
            c1054303xa.setTranslationX(0.0f);
        }
    }

    @Override // X.InterfaceC1354870lFi
    public final void onPageSelected() {
        Aweme aweme = this.a;
        String str = this.b;
        if (str == null) {
            str = "";
        }
        C1027570cjo.LIZ(aweme, str, "other");
    }

    @Override // X.InterfaceC1354870lFi
    public void setPositionManualSelectedListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2192408bf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
    }

    @Override // X.InterfaceC1354870lFi
    public void setCurPosition(int i) {
        int i2;
        int i3 = this.f;
        if (i < i3) {
            i2 = 0;
        } else {
            i2 = (i - i3) + 1;
        }
        LJ(i2, i, false);
        if (i >= 0 && i < this.f) {
            this.j = i;
        }
    }

    public final void LIZJ(int i) {
        TextView textView;
        if (i >= 0 && i < this.f) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) this.d);
            if (objFirstOrNull instanceof DuxTextView) {
                textView = (TextView) objFirstOrNull;
            } else {
                textView = null;
            }
            C2053807uP c2053807uP = (C2053807uP) CollectionsKt___CollectionsKt.firstOrNull((List) this.c);
            if (c2053807uP != null) {
                int i2 = i + 1;
                if (i2 <= c2053807uP.LIZJ) {
                    c2053807uP.LIZLLL = i2;
                }
                if (textView != null) {
                    textView.setText(c2053807uP.LIZ());
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.tuw.ProductNavRV", "com_ss_android_ugc_aweme_commerce_sdk_feed_tuwen_ProductNavRV_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i, boolean z) {
        AppCompatTextView appCompatTextView;
        int i2;
        int i3;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if ((orNull instanceof DuxTextView) && (appCompatTextView = (AppCompatTextView) orNull) != null) {
            if (z) {
                i2 = R.color.__res_0x7f0601ad;
            } else {
                i2 = R.color.__res_0x7f060291;
            }
            if (z) {
                i3 = LivePhotoEditExperiments.DEFAULT;
            } else {
                i3 = 400;
            }
            synchronized (C840910Ws2.LIZJ()) {
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatTextView.setTextColor(C1392005Qd.LIZ(context, i2));
            appCompatTextView.setTypeface(null, 0);
            if (Integer.valueOf(i3) == null) {
                appCompatTextView.getPaint().setStrokeWidth(0.0f);
                appCompatTextView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            } else {
                appCompatTextView.getPaint().setStrokeWidth((Math.max(400, r0.intValue()) - 400) / 150);
                appCompatTextView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.03xa, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.03wK, android.view.View, android.widget.LinearLayout] */
    @Override // X.InterfaceC1354870lFi
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        String str;
        NavigatorInfoStruct navigatorInfoStruct;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null) {
            return;
        }
        this.a = aweme;
        this.b = enterFrom;
        this.c.clear();
        ArrayList<C2053807uP> arrayList = this.c;
        ArrayList arrayList2 = new ArrayList();
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                ImageExtraStruct imageExtraStruct = ((ImageUrlStruct) obj).imageExtra;
                if (imageExtraStruct == null || imageExtraStruct.navigatorInfo == null) {
                    arrayList3.add(obj);
                }
            }
            int size = arrayList3.size();
            this.f = size;
            if (size > 0) {
                arrayList2.add(new C2053807uP("商品图", true, size));
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ImageExtraStruct imageExtraStruct2 = ((ImageUrlStruct) it.next()).imageExtra;
                if (imageExtraStruct2 != null && imageExtraStruct2.navigatorInfo != null) {
                    if (imageExtraStruct2 == null || (navigatorInfoStruct = imageExtraStruct2.navigatorInfo) == null || (str = navigatorInfoStruct.navigatorName) == null) {
                        str = "";
                    }
                    arrayList2.add(new C2053807uP(str, false, 0));
                }
            }
        }
        arrayList.addAll(arrayList2);
        if (this.g == null) {
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ?? r2 = new LinearLayout(context) { // from class: X.03wK
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.tuw.NavLinearLayout", "com_ss_android_ugc_aweme_commerce_sdk_feed_tuwen_NavLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    int i3;
                    int childCount = getChildCount();
                    int size2 = View.MeasureSpec.getSize(i);
                    if (childCount >= 3) {
                        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), i2);
                        i3 = size2 / childCount;
                    } else if (childCount > 0) {
                        float f = size2 / 3.0f;
                        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec((int) (2 * f), 1073741824), i2);
                        i3 = (int) f;
                    } else {
                        return;
                    }
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                        }
                    }
                }
            };
            r2.setOrientation(0);
            r2.setBackgroundResource(R.drawable.__res_0x7f080de7);
            this.g = r2;
            addView((View) r2, new FrameLayout.LayoutParams(-2, -1));
        }
        if (!this.c.isEmpty()) {
            this.e = this.c.size();
            C1046503wK c1046503wK = this.g;
            if (c1046503wK != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1046503wK);
                this.d.clear();
                Iterator<C2053807uP> it2 = this.c.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C2053807uP next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Context context2 = c1046503wK.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    String strLIZ = next.LIZ();
                    DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                    duxTextView.setText(strLIZ);
                    duxTextView.setGravity(17);
                    duxTextView.setTextSize(1, 12.0f);
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060291));
                    synchronized (C840910Ws2.LIZJ()) {
                    }
                    c1046503wK.addView(duxTextView, new LinearLayout.LayoutParams(0, -1));
                    this.d.add(duxTextView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 4624));
                }
            }
            final int i = this.e;
            if (i == 2) {
                i = 3;
            }
            C1054303xa c1054303xa = this.h;
            if (c1054303xa == null) {
                final Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ?? r22 = new FrameLayout(context3, i) { // from class: X.03xa
                    public int a;

                    public final void setPart(int i2) {
                        if (i2 <= 0) {
                            return;
                        }
                        this.a = i2;
                        invalidate();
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.tuw.NavMaskView", "com_ss_android_ugc_aweme_commerce_sdk_feed_tuwen_NavMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context3, null, 0);
                        Intrinsics.checkNotNullParameter(context3, "context");
                        this.a = i;
                    }

                    @Override // android.widget.FrameLayout, android.view.View
                    public final void onMeasure(int i2, int i3) {
                        super.onMeasure(i2, i3);
                        if (this.a > 1) {
                            setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) / this.a, 1073741824), i3);
                        }
                    }
                };
                this.h = r22;
                r22.setBackgroundResource(R.drawable.__res_0x7f080de8);
                addView(r22);
            } else {
                c1054303xa.setPart(i);
            }
            LIZLLL(this.i, true);
        }
    }

    public final void LJ(int i, final int i2, boolean z) {
        if (i < 0) {
            return;
        }
        if (i != this.i) {
            String str = "";
            if (z) {
                Aweme aweme = this.a;
                String str2 = this.b;
                if (str2 != null) {
                    str = str2;
                }
                C1027570cjo.LIZ(aweme, str, "click_guide");
                if (i == 0) {
                    Function1<? super Integer, Unit> function1 = this.l;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(this.j));
                    }
                } else {
                    Function1<? super Integer, Unit> function12 = this.l;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf((this.f + i) - 1));
                    }
                }
            } else {
                Aweme aweme2 = this.a;
                String str3 = this.b;
                if (str3 != null) {
                    str = str3;
                }
                C1027570cjo.LIZ(aweme2, str, "other");
            }
            int i3 = this.i;
            int i4 = i - i3;
            int measuredWidth = 0;
            LIZLLL(i3, false);
            this.i = i;
            float f = this.k;
            C1054303xa c1054303xa = this.h;
            if (c1054303xa != null) {
                measuredWidth = c1054303xa.getMeasuredWidth();
            }
            this.k = f + (i4 * measuredWidth);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08bg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1054303xa c1054303xa2 = this.a.h;
                    if (c1054303xa2 == null) {
                        return;
                    }
                    ViewPropertyAnimator duration = c1054303xa2.animate().translationX(this.a.k).setDuration(250L);
                    final C2192408bf c2192408bf = this.a;
                    final int i5 = i2;
                    duration.setListener(new AnimatorListenerAdapter() { // from class: X.08bh
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c2192408bf.LIZJ(i5);
                        }
                    }).start();
                }
            });
            LIZLLL(i, true);
            return;
        }
        LIZJ(i2);
    }
}
