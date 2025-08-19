package X;

import Y.ACallableS429S0100000_42;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098X implements GenericLifecycleObserver {
    public static final C098X a = new C098X();
    public static final List<C20648815kJ> b = CollectionsKt__CollectionsKt.mutableListOf(C20648815kJ.LIZ);
    public static AObjectS144S0100000_4 c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner p0, Lifecycle.Event event) {
        String simpleName;
        FragmentActivity fragmentActivity;
        AObjectS144S0100000_4 aObjectS144S0100000_4;
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(event, "event");
        String simpleName2 = null;
        switch (AnonymousClass0982.LIZ[event.ordinal()]) {
            case 1:
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    simpleName2 = topActivity.getClass().getSimpleName();
                }
                if (Intrinsics.areEqual(simpleName2, "MainActivity")) {
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    if ((topActivity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) topActivity2) != null) {
                        c = C2002107m4.Zk1(fragmentActivity2, fragmentActivity2, new InterfaceC2137908Ja() { // from class: X.098Y
                            @Override // X.InterfaceC2137908Ja
                            public final void Uj(Aweme aweme) {
                                if (aweme == null) {
                                    return;
                                }
                                Iterator<C20648815kJ> it = C098X.b.iterator();
                                while (it.hasNext()) {
                                    it.next().getClass();
                                    Task.callInBackground(new ACallableS429S0100000_42(aweme, 1));
                                }
                            }
                        });
                    }
                }
                Iterator<C20648815kJ> it = b.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                break;
            case 2:
                Iterator<C20648815kJ> it2 = b.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                    C20648815kJ.LIZIZ.clear();
                    C20648815kJ.LJI = 0;
                }
                break;
            case 3:
                Iterator<C20648815kJ> it3 = b.iterator();
                while (it3.hasNext()) {
                    it3.next().getClass();
                }
                break;
            case 4:
                Iterator<C20648815kJ> it4 = b.iterator();
                while (it4.hasNext()) {
                    it4.next().getClass();
                }
                break;
            case 5:
                Iterator<C20648815kJ> it5 = b.iterator();
                while (it5.hasNext()) {
                    it5.next().getClass();
                }
                break;
            case 6:
                for (C20648815kJ c20648815kJ : b) {
                    Activity topActivity3 = ActivityStack.getTopActivity();
                    if (topActivity3 != null) {
                        simpleName = topActivity3.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    if (Intrinsics.areEqual(simpleName, "MainActivity")) {
                        Activity topActivity4 = ActivityStack.getTopActivity();
                        if ((topActivity4 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity4) != null && (aObjectS144S0100000_4 = c) != null) {
                            C2002107m4.dl1(fragmentActivity, aObjectS144S0100000_4);
                        }
                    }
                    c20648815kJ.getClass();
                }
                break;
        }
    }
}
