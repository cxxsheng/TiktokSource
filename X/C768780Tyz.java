package X;

import Y.AObserverS241S0100000_9;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768780Tyz {
    public static final C0U93 LIZIZ(InterfaceC767530Twy interfaceC767530Twy) {
        Intrinsics.checkNotNullParameter(interfaceC767530Twy, "<this>");
        return interfaceC767530Twy.D81(UIAreaGroupName.EDITOR_BOTTOM);
    }

    public static final C0U93 LIZLLL(InterfaceC767530Twy interfaceC767530Twy) {
        Intrinsics.checkNotNullParameter(interfaceC767530Twy, "<this>");
        return interfaceC767530Twy.D81(UIAreaGroupName.PERMANENT);
    }

    public static final C0U93 LJ(InterfaceC767530Twy interfaceC767530Twy) {
        Intrinsics.checkNotNullParameter(interfaceC767530Twy, "<this>");
        return interfaceC767530Twy.D81(UIAreaGroupName.EDITOR_RIGHT);
    }

    public static final C0U93 LJFF(InterfaceC767530Twy interfaceC767530Twy) {
        Intrinsics.checkNotNullParameter(interfaceC767530Twy, "<this>");
        return interfaceC767530Twy.D81(UIAreaGroupName.EDITOR_WINDOW);
    }

    public static final boolean LIZJ(List<C1373490ljk> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C1373490ljk) it.next()).LIZJ) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final AObserverS241S0100000_9 LIZ(LiveData liveData, LifecycleOwner owner, Observer observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AObserverS241S0100000_9 aObserverS241S0100000_9 = new AObserverS241S0100000_9(observer, 3);
        liveData.observe(owner, aObserverS241S0100000_9);
        return aObserverS241S0100000_9;
    }
}
