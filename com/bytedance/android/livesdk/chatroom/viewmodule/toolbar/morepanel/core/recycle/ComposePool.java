package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle;

import X.InterfaceC1868607Dl;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;

/* loaded from: classes34.dex */
public class ComposePool<ItemId, Item extends InterfaceC1868607Dl<ItemId>> {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final Pair<ItemId, Item>[] LIZIZ;
    public int LIZJ;
    public final Function1<Item, Unit> LIZLLL = AFLambdaS355S0000000_3.get$arr$(411);

    public ComposePool(int i) {
        this.LIZ = i;
        this.LIZIZ = new Pair[i];
    }

    public final void LIZIZ(Function1<? super Item, Unit> function1) {
        Pair<ItemId, Item> pair;
        Item second;
        int i = this.LIZ;
        for (int i2 = 0; i2 < i; i2++) {
            if (function1 != null && (pair = this.LIZIZ[i2]) != null && (second = pair.getSecond()) != null) {
                function1.invoke(second);
            }
            this.LIZIZ[i2] = null;
        }
        this.LIZJ = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x000b, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Item LIZ(ItemId r5) {
        /*
            r4 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
        L6:
            int r0 = r4.LIZ
            if (r3 >= r0) goto L3e
            r0 = 1
        Lb:
            r2 = 0
            if (r0 == 0) goto L40
            int r0 = r4.LIZJ
            if (r0 <= 0) goto L40
            kotlin.Pair<ItemId, Item extends X.07Dl<ItemId>>[] r0 = r4.LIZIZ
            r1 = r0[r3]
            if (r1 == 0) goto L3c
            java.lang.Object r0 = r1.getFirst()
        L1c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L37
            if (r1 == 0) goto L35
            java.lang.Object r1 = r1.getSecond()
            X.07Dl r1 = (X.InterfaceC1868607Dl) r1
        L2a:
            kotlin.Pair<ItemId, Item extends X.07Dl<ItemId>>[] r0 = r4.LIZIZ
            r0[r3] = r2
            int r0 = r4.LIZJ
            int r0 = r0 + (-1)
            r4.LIZJ = r0
            return r1
        L35:
            r1 = r2
            goto L2a
        L37:
            int r3 = r3 + 1
            if (r3 < 0) goto L3e
            goto L6
        L3c:
            r0 = r2
            goto L1c
        L3e:
            r0 = 0
            goto Lb
        L40:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool.LIZ(java.lang.Object):X.07Dl");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool r7, X.InterfaceC1868607Dl r8) {
        /*
            kotlin.jvm.functions.Function1<Item extends X.07Dl<ItemId>, kotlin.Unit> r1 = r7.LIZLLL
            r7.getClass()
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r5 = r8.LJ()
            if (r1 == 0) goto L13
            r1.invoke(r8)
        L13:
            int r0 = r7.LIZJ
            r4 = 0
            if (r0 <= 0) goto L37
            int r6 = r7.LIZ
            r3 = 0
        L1b:
            if (r3 >= r6) goto L3b
            kotlin.Pair<ItemId, Item extends X.07Dl<ItemId>>[] r0 = r7.LIZIZ
            r2 = r0[r3]
            if (r2 == 0) goto L56
            java.lang.Object r1 = r2.getFirst()
            java.lang.Object r0 = r8.LJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
            java.lang.Object r0 = r2.getSecond()
            if (r0 != r8) goto L56
        L37:
            int r0 = r7.LIZJ
            if (r0 != 0) goto L52
        L3b:
            int r2 = r7.LIZ
        L3d:
            if (r4 >= r2) goto L52
            kotlin.Pair<ItemId, Item extends X.07Dl<ItemId>>[] r1 = r7.LIZIZ
            r0 = r1[r4]
            if (r0 != 0) goto L53
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r8)
            r1[r4] = r0
            int r0 = r7.LIZJ
            int r0 = r0 + 1
            r7.LIZJ = r0
        L52:
            return
        L53:
            int r4 = r4 + 1
            goto L3d
        L56:
            int r3 = r3 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool.LIZJ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool, X.07Dl):void");
    }
}
