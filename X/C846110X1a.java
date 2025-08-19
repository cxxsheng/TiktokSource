package X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846110X1a extends AccessibilityDelegateCompat {
    public final float a;
    public final float b;
    public final Function0<Float> c;
    public Function2<? super View, ? super Integer, Unit> d;
    public Function0<String> e;

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        float fFloatValue = this.c.invoke().floatValue();
        if (host.isEnabled()) {
            if (fFloatValue > this.a) {
                info.addAction(8192);
            }
            if (fFloatValue < this.b) {
                info.addAction(4096);
            }
        }
        info.setRangeInfo(new C0FNB(AccessibilityNodeInfo.RangeInfo.obtain(0, this.a, this.b, fFloatValue)));
        info.setClassName(SeekBar.class.getName());
        Function0<String> function0 = this.e;
        if (function0 != null) {
            info.setContentDescription(function0.invoke());
        }
    }

    public C846110X1a(float f, float f2, Function0<Float> getCurrPosition) {
        Intrinsics.checkNotNullParameter(getCurrPosition, "getCurrPosition");
        this.a = f;
        this.b = f2;
        this.c = getCurrPosition;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!host.isEnabled()) {
            return false;
        }
        if (i != 4096 && i != 8192) {
            return super.performAccessibilityAction(host, i, bundle);
        }
        Function2<? super View, ? super Integer, Unit> function2 = this.d;
        if (function2 != null) {
            function2.invoke(host, Integer.valueOf(i));
            return true;
        }
        return true;
    }
}
