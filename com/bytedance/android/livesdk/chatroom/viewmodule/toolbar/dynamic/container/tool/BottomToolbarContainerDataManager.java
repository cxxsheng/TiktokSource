package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool;

import X.AbstractC1623140sEP;
import X.C1623080sEJ;
import X.C1623170sES;
import X.C1623350sEk;
import X.C1888507Lc;
import X.C1940607c9;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BottomToolbarContainerDataManager extends AbstractC1623140sEP {
    public final DataCenter b;
    public final Function1<Integer, Boolean> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL() {
        /*
            r4 = this;
            kotlin.Lazy r0 = r4.d
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 4
            if (r0 == 0) goto L67
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.b
            X.0rPs r0 = X.C1622960sE7.LIZIZ(r0)
            if (r0 == 0) goto L65
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L65
            com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r0.getToolbarData()
            if (r0 == 0) goto L65
            java.lang.Integer r0 = r0.getMaxCount()
            if (r0 == 0) goto L65
            int r2 = r0.intValue()
        L35:
            if (r2 != 0) goto L5f
            kotlin.Lazy r0 = r4.f
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L5f
            java.lang.String r0 = "max slot size is 0."
            r4.LJIJI(r0)
            kotlin.Lazy r0 = r4.d
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5e
            r3 = 5
        L5e:
            r2 = r3
        L5f:
            r0 = 0
            int r0 = java.lang.Math.max(r2, r0)
            return r0
        L65:
            r2 = 4
            goto L5f
        L67:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.b
            X.0rPs r0 = X.C1622960sE7.LIZIZ(r0)
            if (r0 == 0) goto L88
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L88
            com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r0.getToolbarData()
            if (r0 == 0) goto L88
            int r2 = r0.getMaxCountLandscape()
            goto L35
        L88:
            r2 = 5
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerDataManager.LJIILLIIL():int");
    }

    public final void LJIILIIL(C1888507Lc c1888507Lc) {
        C1623350sEk c1623350sEkLIZJ = LIZJ();
        if (c1623350sEkLIZJ != null) {
            c1623350sEkLIZJ.LIZIZ(c1888507Lc, ListActionEnum.REMOVE);
        }
        C1623350sEk c1623350sEkLJIIL = LJIIL();
        if (c1623350sEkLJIIL != null) {
            c1623350sEkLJIIL.LIZIZ(c1888507Lc, ListActionEnum.ADD);
        }
        LJIILJJIL(c1888507Lc, true);
    }

    public final void LJIJI(String str) {
        String strLIZ = C1623080sEJ.LIZIZ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data ");
        sb.append(str);
        ALogger.i(strLIZ, StringBuilderCache.release(sb));
    }

    public final int LJIIZILJ(int i) {
        List list = (List) this.e.getValue();
        if (list.isEmpty()) {
            LJIJI("priority list is empty");
        }
        int iIndexOf = list.indexOf(Integer.valueOf(i));
        if (iIndexOf == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cant find priority by group id :");
            sb.append(i);
            LJIJI(StringBuilderCache.release(sb));
            return 0;
        }
        return list.size() - iIndexOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    @Override // X.AbstractC1623140sEP, X.InterfaceC1953607eF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer v1(int r4) {
        /*
            r3 = this;
            X.0sEk r0 = r3.LJIIL()
            if (r0 == 0) goto L2c
            java.util.ArrayList<T> r0 = r0.LIZ
            if (r0 == 0) goto L2c
            java.util.Iterator r2 = r0.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.07Lc r0 = (X.C1888507Lc) r0
            int r0 = r0.LJFF
            if (r0 != r4) goto Le
        L1f:
            X.07Lc r1 = (X.C1888507Lc) r1
            if (r1 == 0) goto L2c
            int r0 = r1.LIZ
        L25:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L2a:
            r1 = 0
            goto L1f
        L2c:
            r0 = -1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerDataManager.v1(int):java.lang.Integer");
    }

    @Override // X.InterfaceC1953607eF
    public final boolean LJIIJJI(C1888507Lc data) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        C1623350sEk c1623350sEkLIZJ = LIZJ();
        Boolean boolValueOf2 = null;
        if (c1623350sEkLIZJ != null) {
            boolValueOf = Boolean.valueOf(c1623350sEkLIZJ.LIZIZ(data, ListActionEnum.UPDATE));
        } else {
            boolValueOf = null;
        }
        C1623350sEk c1623350sEkLJIIL = LJIIL();
        if (c1623350sEkLJIIL != null) {
            boolValueOf2 = Boolean.valueOf(c1623350sEkLJIIL.LIZIZ(data, ListActionEnum.UPDATE));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ");
        sb.append(data);
        LJIJI(StringBuilderCache.release(sb));
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool) && !Intrinsics.areEqual(boolValueOf2, bool)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    @Override // X.InterfaceC1953607eF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(X.C1888507Lc r12) {
        /*
            r11 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0sEk r1 = r11.LJIIL()
            r6 = 0
            if (r1 == 0) goto Lf6
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum.REMOVE
            boolean r0 = r1.LIZIZ(r12, r0)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        L16:
            X.0sEk r1 = r11.LIZJ()
            if (r1 == 0) goto Lf3
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum.REMOVE
            boolean r0 = r1.LIZIZ(r12, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L26:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            java.lang.String r2 = "remove "
            if (r0 == 0) goto L46
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r12)
            java.lang.String r0 = " from showing list."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r11.LJIJI(r0)
        L46:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r12)
            java.lang.String r0 = " from ready list."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r11.LJIJI(r0)
        L62:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            r10 = 0
            r1 = 1
            if (r0 == 0) goto Le3
            X.0sEk r0 = r11.LIZJ()
            if (r0 == 0) goto Le3
            java.util.ArrayList<T> r2 = r0.LIZ
            if (r2 == 0) goto Le3
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L83
            java.lang.String r0 = "try load data from ready list."
            r11.LJIJI(r0)
            if (r2 == 0) goto Le3
        L83:
            Y.AComparatorS812S0100000_32 r1 = new Y.AComparatorS812S0100000_32
            r0 = 2
            r1.<init>(r11, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            if (r0 == 0) goto Le3
            java.util.Iterator r9 = r0.iterator()
        L93:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r8 = r9.next()
            r7 = r8
            X.07Lc r7 = (X.C1888507Lc) r7
            X.0sEk r0 = r11.LJIIL()
            if (r0 == 0) goto Lc3
            java.util.ArrayList<T> r0 = r0.LIZ
            if (r0 == 0) goto Lc3
            java.util.Iterator r3 = r0.iterator()
        Lae:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.07Lc r0 = (X.C1888507Lc) r0
            int r1 = r7.LJFF
            int r0 = r0.LJFF
            if (r1 != r0) goto Lae
            if (r2 != 0) goto L93
        Lc3:
            r6 = r8
        Lc4:
            X.07Lc r6 = (X.C1888507Lc) r6
            if (r6 == 0) goto Le3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "find "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " from ready list, then load"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r11.LJIJI(r0)
            r11.LJIILIIL(r6)
        Le3:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 != 0) goto Lf1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto Lf2
        Lf1:
            r10 = 1
        Lf2:
            return r10
        Lf3:
            r4 = r6
            goto L26
        Lf6:
            r5 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerDataManager.LJIIIIZZ(java.lang.Object):boolean");
    }

    @Override // X.InterfaceC1953607eF
    public final boolean LJII(C1888507Lc c1888507Lc) {
        ArrayList arrayList;
        Object next;
        C1888507Lc data = c1888507Lc;
        Intrinsics.checkNotNullParameter(data, "data");
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(data, this, 66);
        C1623350sEk c1623350sEkLJIIL = LJIIL();
        Object next2 = null;
        if (c1623350sEkLJIIL != null) {
            arrayList = c1623350sEkLJIIL.LIZ;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            LJIJI("showing list empty.");
            LJIILL(data.LIZ, "list empty");
            C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
            c1623080sEJ.LJII(data.LIZ, c1623080sEJ.LJFF(), "ListEmpty");
            aLambdaS505S0200000_32.invoke(ErrorReason.SHOWING_LIST_EMPTY.getValue());
            return false;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1888507Lc) next).LJFF == data.LJFF) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1888507Lc c1888507Lc2 = (C1888507Lc) next;
        if (c1888507Lc2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(data);
            sb.append(" try replace same group ");
            sb.append(c1888507Lc2);
            LJIJI(StringBuilderCache.release(sb));
            return LJIJ(c1888507Lc2, data, "same group");
        }
        if (arrayList.size() < LJIILLIIL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add ");
            sb2.append(data);
            sb2.append(" when space enough.");
            LJIJI(StringBuilderCache.release(sb2));
            LJIILIIL(data);
            return true;
        }
        if (arrayList.size() == LJIILLIIL()) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int iLJIIZILJ = LJIIZILJ(((C1888507Lc) next2).LJFF);
                    do {
                        Object next3 = it2.next();
                        int iLJIIZILJ2 = LJIIZILJ(((C1888507Lc) next3).LJFF);
                        if (iLJIIZILJ > iLJIIZILJ2) {
                            next2 = next3;
                            iLJIIZILJ = iLJIIZILJ2;
                        }
                    } while (it2.hasNext());
                }
            }
            C1888507Lc c1888507Lc3 = (C1888507Lc) next2;
            if (c1888507Lc3 != null) {
                LJIJI("try replace with lowest data " + c1888507Lc3);
                return LJIJ(c1888507Lc3, data, "lowest");
            }
            LJIJI("list null error. size = " + LJIILLIIL());
            C1623080sEJ c1623080sEJ2 = C1623080sEJ.LIZIZ;
            c1623080sEJ2.LJII(data.LIZ, c1623080sEJ2.LJFF(), "list null error. ");
            aLambdaS505S0200000_32.invoke(ErrorReason.REPLACE_LIST_EMPTY.getValue());
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("over size error. size = ");
        sb3.append(LJIILLIIL());
        LJIJI(StringBuilderCache.release(sb3));
        C1623080sEJ c1623080sEJ3 = C1623080sEJ.LIZIZ;
        c1623080sEJ3.LJII(data.LIZ, c1623080sEJ3.LJFF(), "over size error.");
        aLambdaS505S0200000_32.invoke(ErrorReason.REPLACE_LIST_OVER_SIZE.getValue());
        return false;
    }

    public final void LJIILJJIL(C1888507Lc c1888507Lc, boolean z) {
        if (this.c.invoke(Integer.valueOf(c1888507Lc.LIZ)).booleanValue() != z) {
            C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
            c1623080sEJ.LJII(c1888507Lc.LIZ, c1623080sEJ.LJFF(), "CheckViewError");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomToolbarContainerDataManager(DataCenter dataCenter, Function1<? super Integer, Boolean> checkViewFunc) {
        Intrinsics.checkNotNullParameter(checkViewFunc, "checkViewFunc");
        this.b = dataCenter;
        this.c = checkViewFunc;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 92));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 93));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(73));
        this.a.put("showing", new C1623350sEk(new ArrayList(), new ArrayList()));
        this.a.put("ready", new C1623350sEk(new ArrayList(), new ArrayList()));
    }

    public final void LJIILL(int i, String str) {
        String strLIZ;
        String strLIZ2;
        C1623350sEk c1623350sEkLJIIL = LJIIL();
        String str2 = "";
        if (c1623350sEkLJIIL == null || (strLIZ = c1623350sEkLJIIL.LIZ()) == null) {
            strLIZ = "";
        }
        C1623350sEk c1623350sEkLIZJ = LIZJ();
        if (c1623350sEkLIZJ != null && (strLIZ2 = c1623350sEkLIZJ.LIZ()) != null) {
            str2 = strLIZ2;
        }
        ToolbarReasonTag toolbarReasonTag = ToolbarReasonTag.MUTEX_ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        sb.append(" slot_size:");
        sb.append(LJIILLIIL());
        sb.append(" Showings:");
        sb.append(strLIZ);
        sb.append("  WouldShow:");
        sb.append(str2);
        C1623170sES.LIZ(i, toolbarReasonTag, StringBuilderCache.release(sb));
    }

    public final boolean LJIJ(C1888507Lc c1888507Lc, C1888507Lc c1888507Lc2, String str) {
        boolean z;
        if (LJIIZILJ(c1888507Lc.LJFF) <= LJIIZILJ(c1888507Lc2.LJFF)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replace from ");
            sb.append(c1888507Lc);
            sb.append(" to ");
            sb.append(c1888507Lc2);
            LJIJI(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(c1888507Lc2, c1888507Lc)) {
                C1623350sEk c1623350sEkLJIIL = LJIIL();
                if (c1623350sEkLJIIL != null) {
                    c1623350sEkLJIIL.LIZIZ(c1888507Lc, ListActionEnum.REMOVE);
                }
                C1623350sEk c1623350sEkLIZJ = LIZJ();
                if (c1623350sEkLIZJ != null) {
                    c1623350sEkLIZJ.LIZIZ(c1888507Lc, ListActionEnum.ADD);
                }
                LJIILJJIL(c1888507Lc, false);
            }
            LJIILIIL(c1888507Lc2);
            int i = c1888507Lc.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" priority is lower than ");
            sb2.append(c1888507Lc2);
            sb2.append(", so hide it.");
            LJIILL(i, StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c1888507Lc2);
        sb3.append(" priority below ");
        sb3.append(c1888507Lc);
        LJIJI(StringBuilderCache.release(sb3));
        C1623350sEk c1623350sEkLJIIL2 = LJIIL();
        if (c1623350sEkLJIIL2 != null) {
            c1623350sEkLJIIL2.LIZIZ(c1888507Lc2, ListActionEnum.REMOVE);
        }
        C1623350sEk c1623350sEkLIZJ2 = LIZJ();
        if (c1623350sEkLIZJ2 != null) {
            c1623350sEkLIZJ2.LIZIZ(c1888507Lc2, ListActionEnum.ADD);
        }
        LJIILJJIL(c1888507Lc2, false);
        int i2 = c1888507Lc2.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append(" priority is lower than ");
        sb4.append(c1888507Lc);
        sb4.append(", so not show.");
        LJIILL(i2, StringBuilderCache.release(sb4));
        String strValueOf = String.valueOf(c1888507Lc2.LIZ);
        DataCenter dataCenter = this.b;
        boolean z2 = c1888507Lc2.LJIIJJI.LIZIZ;
        String value = ErrorReason.LOW_PRIORITY.getValue();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append(" priority is lower than ");
        sb5.append(c1888507Lc);
        sb5.append(", so not show.");
        C1940607c9.LIZ(strValueOf, dataCenter, z2, value, StringBuilderCache.release(sb5));
        return false;
    }
}
