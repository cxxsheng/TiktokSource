package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215289197c {
    public static int LIZIZ;
    public static int LIZJ;
    public static final ArrayList<InterfaceC215292197f> LIZ = new ArrayList<>();
    public static final ComponentCallbacksC215290197d LIZLLL = new ComponentCallbacksC215290197d();

    public static void LIZJ(InterfaceC215292197f observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ArrayList<InterfaceC215292197f> arrayList = LIZ;
        synchronized (arrayList) {
            arrayList.remove(observer);
        }
    }

    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ == 0) {
            LIZIZ = UIUtils.getScreenWidth(context);
        }
        return LIZIZ;
    }

    public static void LIZIZ(InterfaceC215292197f observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ArrayList<InterfaceC215292197f> arrayList = LIZ;
        synchronized (arrayList) {
            if (arrayList.contains(observer)) {
                return;
            }
            arrayList.add(observer);
        }
    }
}
