package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFO extends C0FFN implements InterfaceC391260FFp {
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC391260FFp
    public final void Uv() {
        this.e = false;
        LIZLLL("life onFragmentUnselected");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FFO(MateListManageFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LJ(C0FFR c0ffr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life, callPageSelect:isFirst:");
        sb.append(!this.f);
        sb.append(", ");
        sb.append(c0ffr);
        LIZLLL(StringBuilderCache.release(sb));
        C0FFQ c0ffq = this.b;
        if (c0ffq != null) {
            c0ffq.LIZIZ(c0ffr);
        }
        this.f = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[PHI: r2
      0x0030: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:9:0x002e, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0FFK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.os.Bundle r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onViewCreated, isTabSelect:"
            r1.append(r0)
            boolean r0 = r4.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.LIZLLL(r0)
            android.os.SystemClock.elapsedRealtime()
            boolean r0 = r4.e
            if (r0 == 0) goto L4f
            java.lang.String r0 = "create"
            r4.LIZJ(r0)
            java.lang.String r3 = ""
            if (r5 == 0) goto L2d
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r5.getString(r0)
            if (r2 != 0) goto L30
        L2d:
            r2 = r3
            if (r5 == 0) goto L39
        L30:
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r5.getString(r0)
            if (r0 == 0) goto L39
            r3 = r0
        L39:
            if (r5 == 0) goto L52
            java.lang.String r0 = "enter_with_notice"
            int r1 = r5.getInt(r0)
        L41:
            int r0 = r2.length()
            if (r0 <= 0) goto L50
            X.0FFR r0 = new X.0FFR
            r0.<init>(r2, r3, r1)
        L4c:
            r4.LJ(r0)
        L4f:
            return
        L50:
            r0 = 0
            goto L4c
        L52:
            r1 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FFO.LIZIZ(android.os.Bundle):void");
    }

    @Override // X.InterfaceC391260FFp
    public final void vo(C0FFR pageParams) {
        boolean zIsAtLeast;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.e = true;
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner == null) {
            zIsAtLeast = false;
        } else {
            zIsAtLeast = lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFragmentSelected:");
        sb.append(pageParams);
        sb.append(", hasCreate:");
        sb.append(zIsAtLeast);
        LIZLLL(StringBuilderCache.release(sb));
        if (!zIsAtLeast) {
            return;
        }
        LIZJ("create");
        LJ(pageParams);
    }
}
