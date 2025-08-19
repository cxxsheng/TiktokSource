package X;

import Y.AObjectS492S0100000_10;
import android.app.Activity;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441860HEf {
    public final Activity LIZ;
    public final Function0<Unit> LIZIZ;
    public C880370YYu LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 33 && TargetSdkAdaptKt.needAdaptToTarget33()) {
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

    public C441860HEf(FragmentActivity activity, Function0 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = callback;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS492S0100000_10(this, 6));
    }
}
