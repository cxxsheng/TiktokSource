package com.bytedance.android.livesdk.announcement.time;

import X.C182W;
import X.C182Z;
import X.C2235941CWn;
import X.InterfaceC305340BrF;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.overscroll.OverScrollDecoratorHelper;
import com.bytedance.android.livesdk.widget.LiveNumberPicker;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes43.dex */
public final class AnnouncementTimeSelectWidget extends LiveRecyclableWidget {
    public final C182W a;
    public final boolean b;
    public final boolean c;
    public InterfaceC305340BrF h;
    public LiveNumberPicker l;

    /* renamed from: m, reason: collision with root package name */
    public LiveNumberPicker f6232m;
    public LiveNumberPicker n;
    public LinearLayout o;
    public HorizontalScrollView p;
    public LinearLayout q;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 12));
    public final Integer[] e = {0, 10, 20, 30, 40, 50};
    public final int f = 23;
    public final int g = 5;
    public final List<Date> i = new ArrayList();
    public final List<String> j = new ArrayList();
    public final List<C182Z> k = new ArrayList();
    public final List<TextView> r = new ArrayList();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ((ArrayList) this.r).clear();
    }

    public final C2235941CWn Jg() {
        return (C2235941CWn) this.d.getValue();
    }

    public final void Kg() {
        C182Z c182z;
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            Object tag = ((View) it.next()).getTag();
            if ((tag instanceof C182Z) && (c182z = (C182Z) tag) != null && c182z.LIZIZ) {
                LiveNumberPicker liveNumberPicker = this.n;
                if (liveNumberPicker != null) {
                    liveNumberPicker.disablePickerFunc();
                    return;
                }
                return;
            }
        }
        LiveNumberPicker liveNumberPicker2 = this.n;
        if (liveNumberPicker2 != null) {
            liveNumberPicker2.setEnabled(true);
        }
    }

    public final C182W Ig() {
        int currentNumber;
        int iIntValue;
        String currentText;
        Integer intOrNull;
        String currentText2;
        Integer intOrNull2;
        int iIntValue2 = 0;
        C182W c182w = new C182W(0);
        c182w.LIZIZ.addAll(this.k);
        Calendar calendar = Calendar.getInstance();
        List<Date> list = this.i;
        LiveNumberPicker liveNumberPicker = this.n;
        if (liveNumberPicker != null) {
            currentNumber = liveNumberPicker.getCurrentNumber();
        } else {
            currentNumber = 0;
        }
        calendar.setTime((Date) ((ArrayList) list).get(currentNumber));
        LiveNumberPicker liveNumberPicker2 = this.l;
        if (liveNumberPicker2 != null && (currentText2 = liveNumberPicker2.getCurrentText()) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(currentText2)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 0;
        }
        calendar.set(11, iIntValue);
        LiveNumberPicker liveNumberPicker3 = this.f6232m;
        if (liveNumberPicker3 != null && (currentText = liveNumberPicker3.getCurrentText()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(currentText)) != null) {
            iIntValue2 = intOrNull.intValue();
        }
        calendar.set(12, iIntValue2);
        c182w.LIZ = calendar.getTime();
        return c182w;
    }

    public final void Lg(TextView textView) {
        C182Z c182z;
        Object tag = textView.getTag();
        if ((tag instanceof C182Z) && (c182z = (C182Z) tag) != null && c182z.LIZIZ) {
            textView.setTextColor(Jg().LIZJ);
            textView.setBackground(Jg().LJ);
        } else {
            textView.setTextColor(Jg().LIZLLL);
            textView.setBackground(Jg().LJFF);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.l = (LiveNumberPicker) findViewById(R.id.kvl);
        this.f6232m = (LiveNumberPicker) findViewById(R.id.q_v);
        this.n = (LiveNumberPicker) findViewById(R.id.fo7);
        this.o = (LinearLayout) findViewById(R.id.fo4);
        this.p = (HorizontalScrollView) findViewById(R.id.sr_);
        this.q = (LinearLayout) findViewById(R.id.pn2);
        OverScrollDecoratorHelper.setUpOverScroll(this.p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0313, code lost:
    
        r8.add(10, 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0383 A[PHI: r5
      0x0383: PHI (r5v1 java.util.Date) = (r5v0 java.util.Date), (r5v5 java.util.Date), (r5v5 java.util.Date) binds: [B:81:0x02b4, B:83:0x02ba, B:85:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSelectWidget.onLoad(java.lang.Object[]):void");
    }

    public AnnouncementTimeSelectWidget(C182W c182w, boolean z, boolean z2) {
        this.a = c182w;
        this.b = z;
        this.c = z2;
    }
}
