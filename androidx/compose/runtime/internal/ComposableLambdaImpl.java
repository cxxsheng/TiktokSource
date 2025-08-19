package androidx.compose.runtime.internal;

import X.C0F5S;
import X.C0FTM;
import X.C0FTN;
import X.C1IOV;
import X.C385010EwS;
import androidx.compose.runtime.ComposerImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes49.dex */
public final class ComposableLambdaImpl implements Function2, Function3, Function4, Function5, Function6, Function7, Function8, Function9, Function10, Function11, Function13, Function14, Function15, Function16, Function17, Function18, Function19, Function20, Function21 {
    public final int a;
    public final boolean b;
    public Object c;
    public C0FTN d;
    public List<C0FTN> e;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iLIZ;
        int iIntValue = ((Number) obj2).intValue();
        ComposerImpl composerImplLJIJJLI = ((C0F5S) obj).LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 0);
        } else {
            iLIZ = C0FTM.LIZ(1, 0);
        }
        Object obj3 = this.c;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj3, 2);
        Object objInvoke = ((Function2) obj3).invoke(composerImplLJIJJLI, Integer.valueOf(iIntValue | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(this, 2);
            c1iovLJJJJJL.LIZLLL = this;
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return LIZLLL(obj, obj2, obj3, obj4, (C0F5S) obj5, ((Number) obj6).intValue());
    }

    @Override // kotlin.jvm.functions.Function13
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return LJIIIZ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, (C0F5S) obj11, ((Number) obj12).intValue(), ((Number) obj13).intValue());
    }

    @Override // kotlin.jvm.functions.Function14
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        return LJIIJ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, (C0F5S) obj12, ((Number) obj13).intValue(), ((Number) obj14).intValue());
    }

    @Override // kotlin.jvm.functions.Function15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        return LJIIJJI(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, (C0F5S) obj13, ((Number) obj14).intValue(), ((Number) obj15).intValue());
    }

    @Override // kotlin.jvm.functions.Function16
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        return LJIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, (C0F5S) obj14, ((Number) obj15).intValue(), ((Number) obj16).intValue());
    }

    @Override // kotlin.jvm.functions.Function17
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17) {
        return LJIILIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, (C0F5S) obj15, ((Number) obj16).intValue(), ((Number) obj17).intValue());
    }

    @Override // kotlin.jvm.functions.Function18
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        return LJIILJJIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, (C0F5S) obj16, ((Number) obj17).intValue(), ((Number) obj18).intValue());
    }

    @Override // kotlin.jvm.functions.Function19
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        return LJIILL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, (C0F5S) obj17, ((Number) obj18).intValue(), ((Number) obj19).intValue());
    }

    @Override // kotlin.jvm.functions.Function20
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        return LJIILLIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, (C0F5S) obj18, ((Number) obj19).intValue(), ((Number) obj20).intValue());
    }

    @Override // kotlin.jvm.functions.Function21
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        return LJIIZILJ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, (C0F5S) obj19, ((Number) obj20).intValue(), ((Number) obj21).intValue());
    }

    public final void LJIJ(C0F5S c0f5s) {
        C1IOV c1iovLIZJ;
        if (this.b && (c1iovLIZJ = c0f5s.LIZJ()) != null) {
            c0f5s.LIZ(c1iovLIZJ);
            if (C0FTM.LIZJ(this.d, c1iovLIZJ)) {
                this.d = c1iovLIZJ;
                return;
            }
            List<C0FTN> list = this.e;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                this.e = arrayList;
                arrayList.add(c1iovLIZJ);
                return;
            }
            ArrayList arrayList2 = (ArrayList) list;
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                if (C0FTM.LIZJ((C0FTN) arrayList2.get(i), c1iovLIZJ)) {
                    arrayList2.set(i, c1iovLIZJ);
                    return;
                }
            }
            arrayList2.add(c1iovLIZJ);
        }
    }

    public ComposableLambdaImpl(int i, Function function, boolean z) {
        this.a = i;
        this.b = z;
        this.c = function;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return LIZ(obj, (C0F5S) obj2, ((Number) obj3).intValue());
    }

    public final Object LIZ(final Object obj, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 1);
        } else {
            iLIZ = C0FTM.LIZ(1, 1);
        }
        Object obj2 = this.c;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj2, 3);
        Object objInvoke = ((Function3) obj2).invoke(obj, composerImplLJIJJLI, Integer.valueOf(iLIZ | i));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LIZ(obj, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return LIZIZ(obj, obj2, (C0F5S) obj3, ((Number) obj4).intValue());
    }

    public final Object LIZIZ(final Object obj, final Object obj2, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 2);
        } else {
            iLIZ = C0FTM.LIZ(1, 2);
        }
        Object obj3 = this.c;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj3, 4);
        Object objInvoke = ((Function4) obj3).invoke(obj, obj2, composerImplLJIJJLI, Integer.valueOf(iLIZ | i));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LIZIZ(obj, obj2, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LIZJ(final Object obj, final Object obj2, final Object obj3, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 3);
        } else {
            iLIZ = C0FTM.LIZ(1, 3);
        }
        Object obj4 = this.c;
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj4, 5);
        Object objInvoke = ((Function5) obj4).invoke(obj, obj2, obj3, composerImplLJIJJLI, Integer.valueOf(iLIZ | i));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LIZJ(obj, obj2, obj3, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return LIZJ(obj, obj2, obj3, (C0F5S) obj4, ((Number) obj5).intValue());
    }

    public final Object LIZLLL(final Object obj, final Object obj2, final Object obj3, final Object obj4, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 4);
        } else {
            iLIZ = C0FTM.LIZ(1, 4);
        }
        Object obj5 = this.c;
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj5, 6);
        Object objInvoke = ((Function6) obj5).invoke(obj, obj2, obj3, obj4, composerImplLJIJJLI, Integer.valueOf(iLIZ | i));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LIZLLL(obj, obj2, obj3, obj4, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJ(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 5);
        } else {
            iLIZ = C0FTM.LIZ(1, 5);
        }
        Object obj6 = this.c;
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Function7<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj6, 7);
        Object objInvoke = ((Function7) obj6).invoke(obj, obj2, obj3, obj4, obj5, composerImplLJIJJLI, Integer.valueOf(i | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJ(obj, obj2, obj3, obj4, obj5, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function7
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return LJ(obj, obj2, obj3, obj4, obj5, (C0F5S) obj6, ((Number) obj7).intValue());
    }

    public final Object LJFF(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 6);
        } else {
            iLIZ = C0FTM.LIZ(1, 6);
        }
        Object obj7 = this.c;
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj7, 8);
        Object objInvoke = ((Function8) obj7).invoke(obj, obj2, obj3, obj4, obj5, obj6, composerImplLJIJJLI, Integer.valueOf(i | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJFF(obj, obj2, obj3, obj4, obj5, obj6, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function8
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return LJFF(obj, obj2, obj3, obj4, obj5, obj6, (C0F5S) obj7, ((Number) obj8).intValue());
    }

    @Override // kotlin.jvm.functions.Function9
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return LJI(obj, obj2, obj3, obj4, obj5, obj6, obj7, (C0F5S) obj8, ((Number) obj9).intValue());
    }

    public final Object LJI(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 7);
        } else {
            iLIZ = C0FTM.LIZ(1, 7);
        }
        Object obj8 = this.c;
        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Function9<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj8, 9);
        Object objInvoke = ((Function9) obj8).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, composerImplLJIJJLI, Integer.valueOf(i | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJI(obj, obj2, obj3, obj4, obj5, obj6, obj7, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJII(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 8);
        } else {
            iLIZ = C0FTM.LIZ(1, 8);
        }
        Object obj9 = this.c;
        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Function10<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj9, 10);
        Object objInvoke = ((Function10) obj9).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, composerImplLJIJJLI, Integer.valueOf(i | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJII(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function10
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return LJII(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, (C0F5S) obj9, ((Number) obj10).intValue());
    }

    public final Object LJIIIIZZ(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, C0F5S c0f5s, final int i) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 9);
        } else {
            iLIZ = C0FTM.LIZ(1, 9);
        }
        Object obj10 = this.c;
        Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Function11<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj10, 11);
        Object objInvoke = ((Function11) obj10).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, composerImplLJIJJLI, Integer.valueOf(i | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIIIIZZ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, c0f5s2, C385010EwS.LIZ(i) | 1);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function11
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return LJIIIIZZ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, (C0F5S) obj10, ((Number) obj11).intValue());
    }

    public final Object LJIIIZ(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, C0F5S c0f5s, final int i, int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 10);
        } else {
            iLIZ = C0FTM.LIZ(1, 10);
        }
        Object obj11 = this.c;
        Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Function13<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj11, 13);
        Object objInvoke = ((Function13) obj11).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl composableLambdaImpl = ComposableLambdaImpl.this;
                    Object obj12 = obj;
                    Object obj13 = obj2;
                    Object obj14 = obj3;
                    Object obj15 = obj4;
                    Object obj16 = obj5;
                    Object obj17 = obj6;
                    Object obj18 = obj7;
                    Object obj19 = obj8;
                    Object obj20 = obj9;
                    Object obj21 = obj10;
                    int i3 = i;
                    composableLambdaImpl.LJIIIZ(obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, c0f5s2, i3 | 1, i3);
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIIJ(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 11);
        } else {
            iLIZ = C0FTM.LIZ(1, 11);
        }
        Object obj12 = this.c;
        Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Function14<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj12, 14);
        Object objInvoke = ((Function14) obj12).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIIJ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIIJJI(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 12);
        } else {
            iLIZ = C0FTM.LIZ(1, 12);
        }
        Object obj13 = this.c;
        Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Function15<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj13, 15);
        Object objInvoke = ((Function15) obj13).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIIJJI(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIIL(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 13);
        } else {
            iLIZ = C0FTM.LIZ(1, 13);
        }
        Object obj14 = this.c;
        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Function16<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj14, 16);
        Object objInvoke = ((Function16) obj14).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIILIIL(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, final Object obj14, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 14);
        } else {
            iLIZ = C0FTM.LIZ(1, 14);
        }
        Object obj15 = this.c;
        Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Function17<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'p14')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj15, 17);
        Object objInvoke = ((Function17) obj15).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIILIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIILJJIL(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, final Object obj14, final Object obj15, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 15);
        } else {
            iLIZ = C0FTM.LIZ(1, 15);
        }
        Object obj16 = this.c;
        Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Function18<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'p14')] kotlin.Any?, @[ParameterName(name = 'p15')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj16, 18);
        Object objInvoke = ((Function18) obj16).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.15
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIILJJIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIILL(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, final Object obj14, final Object obj15, final Object obj16, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 16);
        } else {
            iLIZ = C0FTM.LIZ(1, 16);
        }
        Object obj17 = this.c;
        Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.Function19<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'p14')] kotlin.Any?, @[ParameterName(name = 'p15')] kotlin.Any?, @[ParameterName(name = 'p16')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj17, 19);
        Object objInvoke = ((Function19) obj17).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.16
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIILL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIILLIIL(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, final Object obj14, final Object obj15, final Object obj16, final Object obj17, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 17);
        } else {
            iLIZ = C0FTM.LIZ(1, 17);
        }
        Object obj18 = this.c;
        Intrinsics.checkNotNull(obj18, "null cannot be cast to non-null type kotlin.Function20<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'p14')] kotlin.Any?, @[ParameterName(name = 'p15')] kotlin.Any?, @[ParameterName(name = 'p16')] kotlin.Any?, @[ParameterName(name = 'p17')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj18, 20);
        Object objInvoke = ((Function20) obj18).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.17
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIILLIIL(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }

    public final Object LJIIZILJ(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, final Object obj10, final Object obj11, final Object obj12, final Object obj13, final Object obj14, final Object obj15, final Object obj16, final Object obj17, final Object obj18, C0F5S c0f5s, final int i, final int i2) {
        int iLIZ;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(this.a);
        LJIJ(composerImplLJIJJLI);
        if (composerImplLJIJJLI.LJIIJJI(this)) {
            iLIZ = C0FTM.LIZ(2, 18);
        } else {
            iLIZ = C0FTM.LIZ(1, 18);
        }
        Object obj19 = this.c;
        Intrinsics.checkNotNull(obj19, "null cannot be cast to non-null type kotlin.Function21<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'p9')] kotlin.Any?, @[ParameterName(name = 'p10')] kotlin.Any?, @[ParameterName(name = 'p11')] kotlin.Any?, @[ParameterName(name = 'p12')] kotlin.Any?, @[ParameterName(name = 'p13')] kotlin.Any?, @[ParameterName(name = 'p14')] kotlin.Any?, @[ParameterName(name = 'p15')] kotlin.Any?, @[ParameterName(name = 'p16')] kotlin.Any?, @[ParameterName(name = 'p17')] kotlin.Any?, @[ParameterName(name = 'p18')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, @[ParameterName(name = 'changed1')] kotlin.Int, kotlin.Any?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj19, 21);
        Object objInvoke = ((Function21) obj19).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, composerImplLJIJJLI, Integer.valueOf(i), Integer.valueOf(i2 | iLIZ));
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.18
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ComposableLambdaImpl.this.LJIIZILJ(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, c0f5s2, C385010EwS.LIZ(i) | 1, C385010EwS.LIZ(i2));
                    return Unit.INSTANCE;
                }
            };
        }
        return objInvoke;
    }
}
