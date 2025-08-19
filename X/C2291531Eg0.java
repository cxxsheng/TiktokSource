package X;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: X.1Eg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291531Eg0 {
    public static final ArrayList<WeakReference<View>> LIZLLL = new ArrayList<>();
    public WeakHashMap<View, Boolean> LIZ;
    public SparseArray<WeakReference<View>> LIZIZ;
    public WeakReference<KeyEvent> LIZJ;

    public static boolean LIZIZ(View view, KeyEvent keyEvent) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.zzu);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((InterfaceC2291711EgI) arrayList.get(size)).LIZ()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final View LIZ(View view, KeyEvent keyEvent) {
        View viewLIZ;
        WeakHashMap<View, Boolean> weakHashMap = this.LIZ;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                do {
                    childCount--;
                    if (childCount >= 0) {
                        viewLIZ = LIZ(viewGroup.getChildAt(childCount), keyEvent);
                    }
                } while (viewLIZ == null);
                return viewLIZ;
            }
            if (LIZIZ(view, keyEvent)) {
                return view;
            }
            return null;
        }
        return null;
    }
}
