package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979040bTX {
    public final String LIZ;
    public final Fragment LIZIZ;
    public final Set<InterfaceC979030bTW> LIZJ;
    public InterfaceC781700Uej LIZLLL;
    public Map<String, InterfaceC979030bTW> LJ;

    public C979040bTX(Context context, String str, Fragment fragment, Set<InterfaceC979030bTW> set) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = str;
        this.LIZIZ = fragment;
        this.LIZJ = set;
        this.LJ = new LinkedHashMap();
        if (set != null) {
            for (InterfaceC979030bTW data : set) {
                Intrinsics.checkNotNullParameter(data, "data");
                Map<String, InterfaceC979030bTW> map = this.LJ;
                if (map != null) {
                    map.put(data.LIZ(), data);
                }
            }
        }
    }
}
