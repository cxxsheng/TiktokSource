package X;

import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnLayoutChangeListenerC832880Wf5 implements View.OnLayoutChangeListener {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ View b;

    public ViewOnLayoutChangeListenerC832880Wf5(Fragment fragment, View view) {
        this.a = fragment;
        this.b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(v, "v");
        C832690Wem c832690Wem = C832690Wem.LIZ;
        Fragment fragment = this.a;
        c832690Wem.getClass();
        WeakHashMap<View, Integer> weakHashMap = C832690Wem.LIZJ.get(fragment);
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap<>();
        }
        HashMap map = new HashMap();
        int i9 = 0;
        for (ViewParent parent = v.getParent(); parent != null; parent = parent.getParent()) {
            i9++;
            map.put(parent, Integer.valueOf(i9));
        }
        for (ViewParent parent2 = v.getParent(); parent2 != null; parent2 = parent2.getParent()) {
            if (map.containsKey(parent2)) {
                Object obj = map.get(parent2);
                Intrinsics.checkNotNull(obj);
                int iIntValue = i9 - ((Number) obj).intValue();
                if ((parent2 instanceof View) && !weakHashMap.containsKey(parent2)) {
                    weakHashMap.put(parent2, Integer.valueOf(iIntValue));
                }
            }
        }
        C832690Wem.LIZJ.put(fragment, weakHashMap);
        this.b.removeOnLayoutChangeListener(this);
    }
}
