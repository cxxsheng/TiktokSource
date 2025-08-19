package X;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704270Rd8 {
    public final CopyOnWriteArrayList<IPlatformLifecycleObserver> LIZ;
    public final C704280Rd9 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Rd9, androidx.lifecycle.LifecycleObserver] */
    public C704270Rd8(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = new CopyOnWriteArrayList<>();
        ?? r1 = new GenericLifecycleObserver() { // from class: X.0Rd9
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.a.LIZ.isEmpty()) {
                }
                switch (AnonymousClass0983.LIZ[event.ordinal()]) {
                    case 1:
                        Iterator<IPlatformLifecycleObserver> it = this.a.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onCreate();
                        }
                        break;
                    case 2:
                        Iterator<IPlatformLifecycleObserver> it2 = this.a.LIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().onStart();
                        }
                        break;
                    case 3:
                        Iterator<IPlatformLifecycleObserver> it3 = this.a.LIZ.iterator();
                        while (it3.hasNext()) {
                            it3.next().onResume();
                        }
                        break;
                    case 4:
                        Iterator<IPlatformLifecycleObserver> it4 = this.a.LIZ.iterator();
                        while (it4.hasNext()) {
                            it4.next().onPause();
                        }
                        break;
                    case 5:
                        Iterator<IPlatformLifecycleObserver> it5 = this.a.LIZ.iterator();
                        while (it5.hasNext()) {
                            it5.next().onStop();
                        }
                        break;
                    case 6:
                        Iterator<IPlatformLifecycleObserver> it6 = this.a.LIZ.iterator();
                        while (it6.hasNext()) {
                            it6.next().onDestroy();
                        }
                        C704270Rd8 c704270Rd8 = this.a;
                        c704270Rd8.getClass();
                        owner.getLifecycle().removeObserver(c704270Rd8.LIZIZ);
                        break;
                }
            }
        };
        this.LIZIZ = r1;
        lifecycleOwner.getLifecycle().addObserver(r1);
    }
}
