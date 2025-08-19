package com.bytedance.android.live.revlink.impl.control;

import X.C21223317um;
import X.C270180Abd;
import X.C658270Pl8;
import X.InterfaceC20938116ps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class LinkRevControlWidget$unLoadWidget$preHandleFunc$2 extends FunctionReferenceImpl implements Function3<Integer, Boolean, Boolean, Pair<? extends Integer, ? extends Boolean>> {
    public LinkRevControlWidget$unLoadWidget$preHandleFunc$2(Object obj) {
        super(3, obj, LinkRevControlWidget.class, "preUnloadWidgetSplitScene", "preUnloadWidgetSplitScene(IZZ)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Boolean> invoke(Integer num, Boolean bool, Boolean bool2) {
        return invoke(num.intValue(), bool.booleanValue(), bool2.booleanValue());
    }

    public final Pair<Integer, Boolean> invoke(int i, boolean z, boolean z2) {
        LinkRevControlWidget linkRevControlWidget = (LinkRevControlWidget) this.receiver;
        linkRevControlWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unloadWidget for mode: ");
        sb.append(i);
        sb.append(",  current: ");
        sb.append(linkRevControlWidget.o);
        sb.append(",  pkSwitchLink: ");
        sb.append(z2);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        if (!C270180Abd.LIZ(linkRevControlWidget.o, i)) {
            return TuplesKt.to(Integer.valueOf(i), Boolean.FALSE);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("do unloadWidget for mode: ");
        sb2.append(i);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb2), null);
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).CM();
        int iLIZIZ = C270180Abd.LIZIZ(linkRevControlWidget.o, i);
        linkRevControlWidget.o = iLIZIZ;
        linkRevControlWidget.C.LJI(iLIZIZ);
        return TuplesKt.to(Integer.valueOf(i), Boolean.TRUE);
    }
}
