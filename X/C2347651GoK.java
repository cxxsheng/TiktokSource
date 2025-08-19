package X;

import android.app.Activity;
import android.os.Build;
import androidx.core.content.ContextCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347651GoK {
    public final Activity LIZ;
    public final InterfaceC441840HEd LIZIZ;
    public C2347661GoL LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 33 && this.LIZ.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
            if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_MEDIA_IMAGES") == 0) {
                return true;
            }
            return false;
        }
        if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    public C2347651GoK(Activity activity, C2347641GoJ c2347641GoJ) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = c2347641GoJ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 159));
    }
}
