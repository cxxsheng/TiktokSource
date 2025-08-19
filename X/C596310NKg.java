package X;

import X.C596310NKg;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0NKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596310NKg<T> extends LinearLayout {
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final int h;
    public final int a;
    public final int b;
    public final Function1<T, View> c;
    public final List<List<T>> d;
    public final List<C596310NKg<T>.b> e;
    public final C596330NKi f;

    public final Function1<T, View> getItemCreator() {
        return this.c;
    }

    /* renamed from: X.0NKg$b */
    public final class b extends LinearLayout {
        public static final /* synthetic */ KProperty<Object>[] b;
        public final C596320NKh a;

        public final List<T> getData() {
            return (List) getValue(this, b[0]);
        }

        static {
            MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(b.class, "data", "getData()Ljava/util/List;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl);
            b = new KProperty[]{mutablePropertyReference1Impl};
        }

        public final void setData(List<T> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            setValue(this, b[0], list);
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
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.MultiLineLayout$SingleLineLayout", "com_bytedance_android_ec_store_search_MultiLineLayout$SingleLineLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r0v2, types: [X.0NKh] */
        public b(final C596310NKg c596310NKg, Context context) {
            super(context, null);
            Intrinsics.checkNotNullParameter(context, "context");
            final ArrayList arrayList = new ArrayList();
            this.a = new ObservableProperty<List<Object>>(arrayList) { // from class: X.0NKh
                @Override // kotlin.properties.ObservableProperty
                public final void afterChange(KProperty<?> property, List<Object> list, List<Object> list2) {
                    Intrinsics.checkNotNullParameter(property, "property");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        View view = (View) c596310NKg.getItemCreator().invoke(it.next());
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new LinearLayout.LayoutParams(-1, C596310NKg.h);
                        }
                        this.addView(view, layoutParams);
                    }
                }
            };
            setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public final List<T> getData() {
        return (List) getValue(this, g[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C596310NKg.class, "data", "getData()Ljava/util/List;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        g = new KProperty[]{mutablePropertyReference1Impl};
        h = C357840Dtj.LIZIZ(38);
    }

    public final void setData(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        setValue(this, g[0], list);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.MultiLineLayout", "com_bytedance_android_ec_store_search_MultiLineLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NKi] */
    public C596310NKg(Context context, int i, Function1 itemCreator) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemCreator, "itemCreator");
        this.a = 2;
        this.b = i;
        this.c = itemCreator;
        ArrayList arrayList = new ArrayList(2);
        int i2 = 0;
        do {
            arrayList.add(new ArrayList());
            i2++;
        } while (i2 < 2);
        this.d = arrayList;
        int i3 = this.a;
        ArrayList arrayList2 = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList2.add(new b(this, context));
        }
        this.e = arrayList2;
        final ArrayList arrayList3 = new ArrayList();
        this.f = new ObservableProperty<List<Object>>(arrayList3) { // from class: X.0NKi
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, List<Object> list, List<Object> list2) {
                Intrinsics.checkNotNullParameter(property, "property");
                List<Object> list3 = list2;
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((List) it.next()).clear();
                }
                int i5 = 0;
                int i6 = 0;
                for (Object obj : list3) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C596310NKg c596310NKg = this;
                    ((List) ((ArrayList) c596310NKg.d).get(i6 % c596310NKg.a)).add(obj);
                    i6 = i7;
                }
                for (Object obj2 : this.d) {
                    int i8 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((C596310NKg.b) ((ArrayList) this.e).get(i5)).setData((List) obj2);
                    i5 = i8;
                }
            }
        };
        Iterator it = arrayList2.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            layoutParams.leftMargin = this.b;
            if (i5 == 0) {
                layoutParams.leftMargin = 0;
            }
            addView(view, layoutParams);
            i5 = i6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
    }
}
