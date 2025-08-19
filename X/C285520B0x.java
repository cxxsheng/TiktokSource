package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285520B0x {
    public static boolean LIZ(InterfaceC285530B0y interfaceC285530B0y, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC285540B0z viewPagerTouchDelegate = interfaceC285530B0y.getViewPagerTouchDelegate();
        if (viewPagerTouchDelegate != null && viewPagerTouchDelegate.onTouchEvent(ev)) {
            return true;
        }
        InterfaceC285540B0z seekBarTouchDelegate = interfaceC285530B0y.getSeekBarTouchDelegate();
        if (seekBarTouchDelegate == null) {
            return false;
        }
        return seekBarTouchDelegate.onTouchEvent(ev);
    }

    public static boolean LIZIZ(InterfaceC285530B0y interfaceC285530B0y, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC285540B0z viewPagerTouchDelegate = interfaceC285530B0y.getViewPagerTouchDelegate();
        if (viewPagerTouchDelegate != null && viewPagerTouchDelegate.onTouchEvent(ev)) {
            return true;
        }
        InterfaceC285540B0z seekBarTouchDelegate = interfaceC285530B0y.getSeekBarTouchDelegate();
        if (seekBarTouchDelegate == null) {
            return false;
        }
        return seekBarTouchDelegate.onTouchEvent(ev);
    }
}
