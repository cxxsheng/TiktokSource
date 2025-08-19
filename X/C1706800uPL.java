package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706800uPL extends BaseImComponent {
    public final Map<String, C780002uR> g;
    public final Map<String, Set<C05EB>> h;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1706800uPL(GroupSessionInfo session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
    }

    public final void LJIJI(C05EB c05eb) {
        if (c05eb == null) {
            return;
        }
        c05eb.b = false;
        Iterator it = ((LinkedHashMap) this.h).values().iterator();
        while (it.hasNext()) {
            ((Set) it.next()).remove(c05eb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(boolean r7, long r8, X.C05EB r10, java.lang.String r11, java.lang.String r12) {
        /*
            r6 = this;
            java.lang.String r2 = ""
            if (r10 != 0) goto L5
            return
        L5:
            java.util.Map<java.lang.String, java.util.Set<X.05EB>> r0 = r6.h
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r2)
            java.util.Set r1 = (java.util.Set) r1
            if (r1 != 0) goto L1b
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Map<java.lang.String, java.util.Set<X.05EB>> r0 = r6.h
            r0.put(r2, r1)
        L1b:
            boolean r0 = r1.contains(r10)
            r5 = 0
            if (r0 != 0) goto L27
            r1.add(r10)
            r10.b = r5
        L27:
            java.util.Map<java.lang.String, X.02uR> r0 = r6.g
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r2)
            X.02uR r0 = (X.C780002uR) r0
            r4 = 1
            if (r0 == 0) goto L3a
            long r0 = r0.LIZIZ
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 < 0) goto Lb4
        L3a:
            java.util.Map<java.lang.String, X.02uR> r1 = r6.g
            X.02uR r0 = new X.02uR
            r0.<init>(r7, r8)
            r1.put(r2, r0)
            if (r7 != 0) goto Lb4
            r0 = 1
        L47:
            r3 = 8
            if (r0 == 0) goto Lb6
            boolean r0 = r10.hasInflate()
            if (r0 == 0) goto Lb0
            android.view.View r0 = r10.getRealView()
            if (r0 == 0) goto L5a
            r0.setVisibility(r5)
        L5a:
            boolean r0 = r10.b
            if (r0 != 0) goto L7e
            java.lang.String r0 = X.C1848800y6N.LIZ
            r0 = 2
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            java.lang.String r0 = "group_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r12)
            r1[r5] = r0
            java.lang.String r0 = "chat_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r11)
            r1[r4] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r1)
            java.lang.String r0 = "chat_pk_emoji_show"
            X.C1866710yZG.LJFF(r0, r1)
            r10.b = r4
        L7e:
            java.util.Map<java.lang.String, java.util.Set<X.05EB>> r0 = r6.h
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r2)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto Lc5
            java.util.Iterator r2 = r0.iterator()
        L8e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.exview.ExViewStub r1 = (com.ss.android.ugc.exview.ExViewStub) r1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r10)
            if (r0 != 0) goto L8e
            boolean r0 = r1.hasInflate()
            if (r0 == 0) goto L8e
            android.view.View r0 = r1.getRealView()
            if (r0 == 0) goto L8e
            r0.setVisibility(r3)
            goto L8e
        Lb0:
            r10.tryInflate()
            goto L5a
        Lb4:
            r0 = 0
            goto L47
        Lb6:
            boolean r0 = r10.hasInflate()
            if (r0 == 0) goto Lc5
            android.view.View r0 = r10.getRealView()
            if (r0 == 0) goto Lc5
            r0.setVisibility(r3)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1706800uPL.LJIJ(boolean, long, X.05EB, java.lang.String, java.lang.String):void");
    }
}
