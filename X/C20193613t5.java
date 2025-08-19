package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20193613t5 extends ViewPager2.OnPageChangeCallback {
    public final InterfaceC20192913sy a;

    public void LIZJ(Bundle bundle) {
    }

    public void LIZLLL() {
    }

    public void LJ(boolean z) {
    }

    public void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onDestroy() {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public final Fragment LIZIZ() {
        return this.a.getFragment();
    }

    public C20193613t5(C20140313kU feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
    }
}
