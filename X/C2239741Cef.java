package X;

/* renamed from: X.1Cef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239741Cef {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[LOOP:0: B:21:0x0045->B:26:0x0057, LOOP_START, PHI: r3
      0x0045: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:20:0x0043, B:26:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            java.lang.String r0 = com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel.f11070O
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r1 = X.C857530Xdk.LIZ(r0)
            r2 = 0
            if (r1 == 0) goto L5c
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r1.dl1(r0)
            if (r0 == 0) goto L5c
            androidx.lifecycle.MutableLiveData<java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView>> r0 = r0.o
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L5c
            java.lang.Object r5 = r0.get()
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 == 0) goto L5d
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r5.getLayoutManager()
        L2c:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L33
            r2 = r1
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
        L33:
            r4 = 0
            if (r2 == 0) goto L5a
            int r3 = r2.findFirstVisibleItemPosition()
            int r4 = r2.findLastVisibleItemPosition()
        L3e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r3 > r4) goto L5f
        L45:
            if (r5 == 0) goto L55
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r5.findViewHolderForAdapterPosition(r3)
            if (r1 == 0) goto L55
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r2.add(r0)
        L55:
            if (r3 == r4) goto L5f
            int r3 = r3 + 1
            goto L45
        L5a:
            r3 = 0
            goto L3e
        L5c:
            r5 = r2
        L5d:
            r1 = r2
            goto L2c
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2239741Cef.LIZ():java.util.List");
    }
}
