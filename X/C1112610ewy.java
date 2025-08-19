package X;

import android.content.Intent;
import android.os.IBinder;
import com.ss.android.ugc.cut_ui.IBinderWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ewy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112610ewy {
    public static AbstractBinderC1112620ewz LIZ(Intent intent) {
        IBinder iBinder;
        Intrinsics.checkNotNullParameter(intent, "intent");
        IBinderWrapper iBinderWrapper = (IBinderWrapper) intent.getParcelableExtra("reporter");
        if (iBinderWrapper == null) {
            iBinder = null;
        } else {
            iBinder = iBinderWrapper.a;
        }
        if (!(iBinder instanceof AbstractBinderC1112620ewz)) {
            return null;
        }
        return (AbstractBinderC1112620ewz) iBinder;
    }
}
