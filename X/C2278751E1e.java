package X;

import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278751E1e {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(C2277641Dyh c2277641Dyh, C1662270tFW c1662270tFW, final Function0 viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        if (c2277641Dyh == null) {
            ArrayList arrayList = new ArrayList();
            final String str = null;
            arrayList.add(new AbstractC2278851E1o(viewProvider, str) { // from class: X.0kyB
                public final Function0<InterfaceC2278951E1y> LIZLLL;
                public final String LJ;

                @Override // X.AbstractC2278851E1o
                public final void LJII() {
                    Function0<InterfaceC2278951E1y> function0;
                    InterfaceC2278951E1y interfaceC2278951E1yInvoke;
                    String str2 = this.LJ;
                    if (str2 != null && (function0 = this.LIZLLL) != null && (interfaceC2278951E1yInvoke = function0.invoke()) != null) {
                        interfaceC2278951E1yInvoke.updateBackground(str2, 3);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZLLL = viewProvider;
                    this.LJ = str;
                }
            });
            if (c1662270tFW != null) {
                arrayList.add(new C1343820kxt(c1662270tFW, null, true, viewProvider));
            }
            return arrayList;
        }
        int iLIZ = c2277641Dyh.LIZ();
        if (iLIZ != 2) {
            if (iLIZ != 3) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            final String strLIZIZ = c2277641Dyh.LIZIZ();
            return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2278851E1o(viewProvider, strLIZIZ) { // from class: X.0kyB
                public final Function0<InterfaceC2278951E1y> LIZLLL;
                public final String LJ;

                @Override // X.AbstractC2278851E1o
                public final void LJII() {
                    Function0<InterfaceC2278951E1y> function0;
                    InterfaceC2278951E1y interfaceC2278951E1yInvoke;
                    String str2 = this.LJ;
                    if (str2 != null && (function0 = this.LIZLLL) != null && (interfaceC2278951E1yInvoke = function0.invoke()) != null) {
                        interfaceC2278951E1yInvoke.updateBackground(str2, 3);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZLLL = viewProvider;
                    this.LJ = strLIZIZ;
                }
            });
        }
        if (c1662270tFW != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1343820kxt(c1662270tFW, c2277641Dyh.LIZIZ(), true, viewProvider));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZJ(String id, C2277581Dyb c2277581Dyb, final C2278761E1f state, final InterfaceC1662260tFV interfaceC1662260tFV, final C1662270tFW c1662270tFW, final Function0 viewProvider) {
        C2277551DyY c2277551DyYLIZJ;
        String strLIZIZ;
        C2277641Dyh c2277641DyhLIZ;
        FormatLivePlayInfo.TextData textDataLIZ;
        FormatLivePlayInfo.TextData textDataLJ;
        C2277561DyZ c2277561DyZLIZIZ;
        C2277641Dyh c2277641DyhLIZ2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        C2278941E1x c2278941E1x = null;
        if (c2277581Dyb != null) {
            c2277551DyYLIZJ = c2277581Dyb.LIZJ();
        } else {
            c2277551DyYLIZJ = null;
        }
        ArrayList arrayList = new ArrayList();
        C1E28 c1e28 = new C1E28(state);
        arrayList.add(c1e28);
        if (c2277551DyYLIZJ != null && (c2277641DyhLIZ2 = c2277551DyYLIZJ.LIZ()) != null) {
            strLIZIZ = c2277641DyhLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0 && interfaceC1662260tFV != null) {
            C1343830kxu c1343830kxu = new C1343830kxu(strLIZIZ, interfaceC1662260tFV);
            c1343830kxu.LIZ(c1e28);
            arrayList.add(c1343830kxu);
        }
        if (c2277551DyYLIZJ != null && (c2277561DyZLIZIZ = c2277551DyYLIZJ.LIZIZ()) != null) {
            c2277641DyhLIZ = c2277561DyZLIZIZ.LIZ();
        } else {
            c2277641DyhLIZ = null;
        }
        List listLIZ = LIZ(c2277641DyhLIZ, c1662270tFW, viewProvider);
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            ((AbstractC2278851E1o) it.next()).LIZ(c1e28);
        }
        arrayList.addAll(listLIZ);
        if (c2277551DyYLIZJ != null && (textDataLJ = c2277551DyYLIZJ.LJ()) != null && (!C2278721E1b.LIZIZ(textDataLJ))) {
            C1E2B c1e2b = new C1E2B() { // from class: X.1E1r
                @Override // X.C1E23
                public final void LJI(String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    InterfaceC2278951E1y interfaceC2278951E1yInvoke = viewProvider.invoke();
                    if (interfaceC2278951E1yInvoke != null) {
                        interfaceC2278951E1yInvoke.LIZJ(content);
                    }
                }

                @Override // X.C1E23
                public final void LIZLLL(float f) {
                    InterfaceC1664750tJW configSetter;
                    InterfaceC1664750tJW configSetter2;
                    float fLIZ = state.LIZ() * f;
                    InterfaceC1662260tFV interfaceC1662260tFV2 = interfaceC1662260tFV;
                    if (interfaceC1662260tFV2 != null && (configSetter2 = interfaceC1662260tFV2.getConfigSetter()) != null) {
                        configSetter2.setVolume(fLIZ, fLIZ);
                    }
                    C1662270tFW c1662270tFW2 = c1662270tFW;
                    if (c1662270tFW2 != null && (configSetter = c1662270tFW2.getConfigSetter()) != null) {
                        configSetter.setVolume(f, f);
                    }
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_headline_");
            sb.append(id);
            c2278941E1x = new C2278941E1x(c1e2b, textDataLJ, StringBuilderCache.release(sb), false);
            arrayList.add(c2278941E1x);
        }
        if (c2277581Dyb != null && (textDataLIZ = c2277581Dyb.LIZ()) != null && (!C2278721E1b.LIZIZ(textDataLIZ))) {
            AbstractC2278871E1q abstractC2278871E1q = new AbstractC2278871E1q(viewProvider) { // from class: X.1E1t
                @Override // X.AbstractC2278871E1q, X.C1E23
                public final void LIZLLL(float f) {
                    InterfaceC1664750tJW configSetter;
                    InterfaceC1664750tJW configSetter2;
                    super.LIZLLL(f);
                    float fLIZ = state.LIZ() * f;
                    InterfaceC1662260tFV interfaceC1662260tFV2 = interfaceC1662260tFV;
                    if (interfaceC1662260tFV2 != null && (configSetter2 = interfaceC1662260tFV2.getConfigSetter()) != null) {
                        configSetter2.setVolume(fLIZ, fLIZ);
                    }
                    C1662270tFW c1662270tFW2 = c1662270tFW;
                    if (c1662270tFW2 != null && (configSetter = c1662270tFW2.getConfigSetter()) != null) {
                        configSetter.setVolume(f, f);
                    }
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("topic_op_");
            sb2.append(id);
            C2278941E1x c2278941E1x2 = new C2278941E1x(abstractC2278871E1q, textDataLIZ, StringBuilderCache.release(sb2), true);
            if (c2278941E1x != null) {
                c2278941E1x2.LIZ(c2278941E1x);
            }
            arrayList.add(c2278941E1x2);
        }
        C1E24 c1e24 = new C1E24(viewProvider);
        if (c2278941E1x != null) {
            c1e24.LIZ(c2278941E1x);
        }
        arrayList.add(c1e24);
        return arrayList;
    }

    public static List LIZIZ(String id, C2277581Dyb c2277581Dyb, final C2278761E1f state, PlayerTaskQueue queue, final InterfaceC1662260tFV interfaceC1662260tFV, final C1662270tFW c1662270tFW, final Function0 viewProvider) {
        C2277701Dyn c2277701DynLIZIZ;
        String strLIZIZ;
        String strLIZIZ2;
        FormatLivePlayInfo.TextData textDataLIZ;
        C2277641Dyh c2277641DyhLIZLLL;
        C2277641Dyh c2277641DyhLIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        C2277641Dyh c2277641DyhLJI = null;
        if (c2277581Dyb != null) {
            c2277701DynLIZIZ = c2277581Dyb.LIZIZ();
        } else {
            c2277701DynLIZIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        C1E28 c1e28 = new C1E28(state);
        arrayList.add(c1e28);
        if (c2277701DynLIZIZ != null && (c2277641DyhLIZ = c2277701DynLIZIZ.LIZ()) != null) {
            strLIZIZ = c2277641DyhLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0 && interfaceC1662260tFV != null) {
            C1343830kxu c1343830kxu = new C1343830kxu(strLIZIZ, interfaceC1662260tFV);
            c1343830kxu.LIZ(c1e28);
            arrayList.add(c1343830kxu);
        }
        if (c1662270tFW != null) {
            if (c2277701DynLIZIZ != null && (c2277641DyhLIZLLL = c2277701DynLIZIZ.LIZLLL()) != null) {
                strLIZIZ2 = c2277641DyhLIZLLL.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            C1343820kxt c1343820kxt = new C1343820kxt(c1662270tFW, strLIZIZ2, false, viewProvider);
            c1343820kxt.LIZ(c1e28);
            arrayList.add(c1343820kxt);
            AbstractC2278851E1o abstractC2278851E1o = new AbstractC2278851E1o(viewProvider) { // from class: X.1E21
                public final Function0<InterfaceC2278951E1y> LIZLLL;

                @Override // X.AbstractC2278851E1o
                public final void LJII() {
                    InterfaceC2278951E1y interfaceC2278951E1yInvoke;
                    C1E22 cover;
                    Function0<InterfaceC2278951E1y> function0 = this.LIZLLL;
                    if (function0 != null && (interfaceC2278951E1yInvoke = function0.invoke()) != null && (cover = interfaceC2278951E1yInvoke.getCover()) != null) {
                        cover.setVisible(true, true);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZLLL = viewProvider;
                }
            };
            abstractC2278851E1o.LIZ(c1343820kxt);
            arrayList.add(abstractC2278851E1o);
            C1E29 c1e29 = new C1E29();
            c1e29.LIZ(c1343820kxt);
            arrayList.add(c1e29);
            if (c2277581Dyb != null && (textDataLIZ = c2277581Dyb.LIZ()) != null && (!C2278721E1b.LIZIZ(textDataLIZ))) {
                AbstractC2278871E1q abstractC2278871E1q = new AbstractC2278871E1q(viewProvider) { // from class: X.1E1s
                    @Override // X.AbstractC2278871E1q, X.C1E23
                    public final void LIZLLL(float f) {
                        InterfaceC1664750tJW configSetter;
                        super.LIZLLL(f);
                        float fLIZ = state.LIZ() * f;
                        InterfaceC1662260tFV interfaceC1662260tFV2 = interfaceC1662260tFV;
                        if (interfaceC1662260tFV2 != null && (configSetter = interfaceC1662260tFV2.getConfigSetter()) != null) {
                            configSetter.setVolume(fLIZ, fLIZ);
                        }
                        InterfaceC1664750tJW configSetter2 = c1662270tFW.getConfigSetter();
                        if (configSetter2 != null) {
                            configSetter2.setVolume(f, f);
                        }
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("topic_op_");
                sb.append(id);
                C2278941E1x c2278941E1x = new C2278941E1x(abstractC2278871E1q, textDataLIZ, StringBuilderCache.release(sb), true);
                c2278941E1x.LIZ(c1e29);
                arrayList.add(c2278941E1x);
            }
            if (c2277701DynLIZIZ != null) {
                c2277641DyhLJI = c2277701DynLIZIZ.LJI();
            }
            List listLIZ = LIZ(c2277641DyhLJI, c1662270tFW, viewProvider);
            Iterator it = listLIZ.iterator();
            while (it.hasNext()) {
                ((AbstractC2278851E1o) it.next()).LIZ(c1343820kxt);
            }
            arrayList.addAll(listLIZ);
            C1E24 c1e24 = new C1E24(viewProvider);
            c1e24.LIZ(c1e29);
            arrayList.add(c1e24);
        }
        return arrayList;
    }
}
