package X;

import android.content.Context;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.TempoContextVM;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991480bnb {
    public static C1870200yet LIZ(Context context) {
        C1870200yet c1870200yet;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHashMap<Context, C1870200yet> weakHashMap = TempoContextVM.LIZJ;
        synchronized (weakHashMap) {
            c1870200yet = weakHashMap.get(context);
            if (c1870200yet == null) {
                c1870200yet = new C1870200yet(context);
                weakHashMap.put(context, c1870200yet);
            }
        }
        return c1870200yet;
    }

    public static C1870200yet LIZIZ(Context context) {
        C1870200yet c1870200yet;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHashMap<Context, C1870200yet> weakHashMap = TempoContextVM.LIZJ;
        synchronized (weakHashMap) {
            c1870200yet = weakHashMap.get(context);
        }
        return c1870200yet;
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHashMap<Context, C1870200yet> weakHashMap = TempoContextVM.LIZJ;
        synchronized (weakHashMap) {
            weakHashMap.remove(context);
        }
    }
}
