package X;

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
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* renamed from: X.1CWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2235891CWi extends LiveRecyclableWidget {
    public final C182W a;
    public final boolean c;
    public InterfaceC305350BrG i;

    /* renamed from: m, reason: collision with root package name */
    public LiveNumberPicker f4643m;
    public LiveNumberPicker n;
    public LiveNumberPicker o;
    public LinearLayout p;
    public HorizontalScrollView q;
    public LinearLayout r;
    public final boolean b = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 11));
    public final String e = "双击长按拖动可调节";
    public final Integer[] f = {0, 10, 20, 30, 40, 50};
    public final int g = 23;
    public final int h = 5;
    public final List<Date> j = new ArrayList();
    public final List<String> k = new ArrayList();
    public final List<C182Z> l = new ArrayList();
    public final List<TextView> s = new ArrayList();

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
        ((ArrayList) this.s).clear();
    }

    public final C2235931CWm Ig() {
        return (C2235931CWm) this.d.getValue();
    }

    public final void Jg() {
        C182Z c182z;
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            Object tag = ((View) it.next()).getTag();
            if ((tag instanceof C182Z) && (c182z = (C182Z) tag) != null && c182z.LIZIZ) {
                LiveNumberPicker liveNumberPicker = this.o;
                if (liveNumberPicker != null) {
                    liveNumberPicker.disablePickerFunc();
                    return;
                }
                return;
            }
        }
        LiveNumberPicker liveNumberPicker2 = this.o;
        if (liveNumberPicker2 != null) {
            liveNumberPicker2.setEnabled(true);
        }
    }

    public final void Kg(TextView textView) {
        C182Z c182z;
        Object tag = textView.getTag();
        if ((tag instanceof C182Z) && (c182z = (C182Z) tag) != null && c182z.LIZIZ) {
            textView.setTextColor(Ig().LIZJ);
            textView.setBackground(Ig().LJ);
        } else {
            textView.setTextColor(Ig().LIZLLL);
            textView.setBackground(Ig().LJFF);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.f4643m = (LiveNumberPicker) findViewById(R.id.kvl);
        this.n = (LiveNumberPicker) findViewById(R.id.q_v);
        this.o = (LiveNumberPicker) findViewById(R.id.fo7);
        this.p = (LinearLayout) findViewById(R.id.fo4);
        this.q = (HorizontalScrollView) findViewById(R.id.sr_);
        this.r = (LinearLayout) findViewById(R.id.pn2);
        OverScrollDecoratorHelper.setUpOverScroll(this.q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0313, code lost:
    
        r9.add(10, 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02fb  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2235891CWi.onLoad(java.lang.Object[]):void");
    }

    public C2235891CWi(C182W c182w, boolean z) {
        this.a = c182w;
        this.c = z;
    }
}
