package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431470GpC<T> extends C694510R5y<T> {
    @Override // X.C694510R5y
    public final void LJFF(T t2) {
        if (!Intrinsics.areEqual(LIZLLL(), t2)) {
            super.LJFF(t2);
        }
    }

    @Override // X.C694510R5y
    public final void LJI(T t2) {
        if (!Intrinsics.areEqual(LIZLLL(), t2)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                super.LJI(t2);
            } else {
                super.LJFF(t2);
            }
        }
    }
}
