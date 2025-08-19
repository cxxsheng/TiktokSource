package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C958803iB {
    @JvmStatic
    public static List LIZIZ() {
        Collection<WeakReference<C996003oB>> collectionValues = C996003oB.f.snapshot().values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((Reference) it.next()).get());
        }
        return arrayList;
    }

    @JvmStatic
    public static C996003oB LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                return null;
            }
        }
        C996003oB c996003oB = (C996003oB) ViewModelProviders.of(fragmentActivity).get(C996003oB.class);
        C996003oB.f.put(Integer.valueOf(fragmentActivity.hashCode()), new WeakReference<>(c996003oB));
        return c996003oB;
    }
}
