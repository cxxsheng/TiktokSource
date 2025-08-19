package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ELr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284081ELr implements ByteXGenericLifecycleObserver {
    public static final C2284081ELr a = new C2284081ELr();
    public static C2284241EMh b;
    public static C2284011ELk c;
    public static final C2284211EMe d;
    public static final C2284071ELq e;
    public static int f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        f = 0;
        b = null;
        c = null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1ELq] */
    static {
        boolean z = C289490BGe.LIZLLL;
        C2284211EMe c2284211EMe = C0B4J.LIZ().LIZJ().get(0);
        Intrinsics.checkNotNullExpressionValue(c2284211EMe, "get(...)");
        d = c2284211EMe;
        e = new C1EOG() { // from class: X.1ELq
            @Override // X.C1EOG
            public final String kq(String backUrl) {
                Intrinsics.checkNotNullParameter(backUrl, "backUrl");
                return backUrl;
            }

            @Override // X.C1EOG
            public final long os() {
                return -1L;
            }

            @Override // X.C1EOG
            public final Integer uT() {
                return null;
            }

            @Override // X.C1EOG
            public final boolean ki() {
                C2284081ELr.a.getClass();
                if (C2284081ELr.d.LJIILIIL() == 1) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
            @Override // X.C1EOG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String Bx(boolean r8) {
                /*
                    r7 = this;
                    java.lang.String r4 = "-drawer_cover"
                    if (r8 == 0) goto L63
                    X.1ELr r0 = X.C2284081ELr.a
                    r0.getClass()
                    X.1EMe r0 = X.C2284081ELr.d
                    int r0 = r0.LJIILIIL()
                    r6 = 1
                    if (r0 == r6) goto L63
                    java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                    boolean r0 = X.C289490BGe.LIZLLL
                    com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository r0 = X.C0B4J.LIZ()
                    java.util.List r0 = r0.LIZJ()
                    if (r0 == 0) goto L52
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r2 = r0.iterator()
                L2b:
                    boolean r0 = r2.hasNext()
                    r1 = 0
                    if (r0 == 0) goto L43
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    X.1EMe r0 = (X.C2284211EMe) r0
                    int r0 = r0.LJIILIIL()
                    if (r0 != r6) goto L2b
                    r3.add(r1)
                    goto L2b
                L43:
                    boolean r0 = r3.isEmpty()
                    r6 = r6 ^ r0
                    if (r6 == 0) goto L52
                    java.lang.Object r0 = r3.get(r1)
                    X.1EMe r0 = (X.C2284211EMe) r0
                    if (r0 != 0) goto L54
                L52:
                    X.1EMe r0 = X.C2284081ELr.d
                L54:
                    java.lang.String r0 = r0.LJIIIZ()
                    r5.append(r0)
                    r5.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
                    return r0
                L63:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    X.1ELr r0 = X.C2284081ELr.a
                    r0.getClass()
                    X.1EMe r0 = X.C2284081ELr.d
                    java.lang.String r0 = r0.LJIIIZ()
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2284071ELq.Bx(boolean):java.lang.String");
            }
        };
    }
}
