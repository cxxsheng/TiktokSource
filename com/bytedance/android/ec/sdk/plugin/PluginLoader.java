package com.bytedance.android.ec.sdk.plugin;

import X.C618420O7h;
import X.InterfaceC618370O7c;
import X.InterfaceC618450O7k;
import X.InterfaceC618460O7l;
import X.InterfaceC618470O7m;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PluginLoader {
    public static final Lazy<PluginLoader> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(108));
    public volatile int LIZ = -1;
    public final C618420O7h LIZIZ = new InterfaceC618470O7m() { // from class: X.0O7h
        @Override // X.InterfaceC618470O7m
        public final void LIZ(C618430O7i state) {
            Object[] array;
            Intrinsics.checkNotNullParameter(state, "state");
            switch (state.LIZJ) {
                case 1:
                    System.out.println((Object) "Django: PENDING ==> ");
                    Iterator<InterfaceC618460O7l> it = this.LIZ.LIZLLL.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                    return;
                case 2:
                    float f = state.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Django: DOWNLOADING ==> progress: ");
                    sb.append(f);
                    System.out.println((Object) StringBuilderCache.release(sb));
                    Iterator<InterfaceC618460O7l> it2 = this.LIZ.LIZLLL.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ();
                    }
                    return;
                case 3:
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Django: DOWNLOADED ==> total bytes: ");
                    sb2.append(state.LIZLLL);
                    System.out.println((Object) StringBuilderCache.release(sb2));
                    Iterator<InterfaceC618460O7l> it3 = this.LIZ.LIZLLL.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZ();
                    }
                    return;
                case 4:
                    System.out.println((Object) "Django: INSTALLING ==> ");
                    return;
                case 5:
                    System.out.println((Object) "Django: INSTALLED ==> ");
                    this.LIZ.LIZJ();
                    return;
                case 6:
                    System.out.println((Object) "Django: FAILED ==> ");
                    CopyOnWriteArraySet<InterfaceC618450O7k> copyOnWriteArraySet = this.LIZ.LIZJ;
                    synchronized (copyOnWriteArraySet) {
                        array = copyOnWriteArraySet.toArray(new InterfaceC618450O7k[0]);
                        copyOnWriteArraySet.clear();
                    }
                    for (Object obj : array) {
                        ((InterfaceC618450O7k) obj).LIZ(false);
                    }
                    Iterator<InterfaceC618460O7l> it4 = this.LIZ.LIZLLL.iterator();
                    while (it4.hasNext()) {
                        it4.next().LIZ();
                    }
                    return;
                case 7:
                    System.out.println((Object) "Django: CANCELING ==> ");
                    Iterator<InterfaceC618460O7l> it5 = this.LIZ.LIZLLL.iterator();
                    while (it5.hasNext()) {
                        it5.next().LIZ();
                    }
                    return;
                default:
                    return;
            }
        }
    };
    public final CopyOnWriteArraySet<InterfaceC618450O7k> LIZJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC618460O7l> LIZLLL = new CopyOnWriteArraySet<>();

    public static InterfaceC618370O7c LJ() {
        return (InterfaceC618370O7c) ECServiceManager.INSTANCE.getPluginService(InterfaceC618370O7c.class);
    }

    public final void LIZ() {
        if (this.LIZ >= 0) {
            return;
        }
        synchronized (this) {
            if (this.LIZ >= 0) {
                return;
            }
            this.LIZ = 0;
            InterfaceC618370O7c interfaceC618370O7cLJ = LJ();
            if (interfaceC618370O7cLJ != null) {
                interfaceC618370O7cLJ.init(this.LIZIZ);
            }
            System.out.println((Object) "Django ==> plugin start init...");
        }
    }

    public final void LIZIZ() {
        Object[] array;
        CopyOnWriteArraySet<InterfaceC618450O7k> copyOnWriteArraySet = this.LIZJ;
        synchronized (copyOnWriteArraySet) {
            array = copyOnWriteArraySet.toArray(new InterfaceC618450O7k[0]);
            copyOnWriteArraySet.clear();
        }
        for (Object obj : array) {
            ((InterfaceC618450O7k) obj).LIZ(false);
        }
        Iterator<InterfaceC618460O7l> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public final void LIZJ() {
        ALambdaS845S0100000_14 aLambdaS845S0100000_14;
        synchronized (this) {
            int i = this.LIZ;
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                aLambdaS845S0100000_14 = null;
                            } else {
                                aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 45);
                            }
                        } else {
                            aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 46);
                        }
                    } else {
                        return;
                    }
                } else {
                    this.LIZ = 1;
                    aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 47);
                }
                if (aLambdaS845S0100000_14 != null) {
                    aLambdaS845S0100000_14.invoke();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Django: ==> plugin not init");
        }
    }

    public final void LIZLLL() {
        int i;
        Object[] array;
        CopyOnWriteArraySet<InterfaceC618450O7k> copyOnWriteArraySet = this.LIZJ;
        synchronized (copyOnWriteArraySet) {
            array = copyOnWriteArraySet.toArray(new InterfaceC618450O7k[0]);
            copyOnWriteArraySet.clear();
        }
        for (Object obj : array) {
            ((InterfaceC618450O7k) obj).LIZ(true);
        }
        Iterator<InterfaceC618460O7l> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }
}
