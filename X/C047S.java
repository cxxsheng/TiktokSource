package X;

import android.util.TypedValue;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047S, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047S {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics());
    }
}
