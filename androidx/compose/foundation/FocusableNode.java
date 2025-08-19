package androidx.compose.foundation;

import X.AbstractC371980EbR;
import X.C0EYY;
import X.C0FK2;
import X.C0FKA;
import X.C0FKC;
import X.C0FKV;
import X.C0FLM;
import X.C370570EYa;
import X.C370680EYl;
import X.C372110Ebe;
import X.C372120Ebf;
import X.C372180Ebl;
import X.C373040Ed9;
import X.C387240F0d;
import X.C390070FBa;
import X.InterfaceC370670EYk;
import X.InterfaceC372130Ebg;
import X.InterfaceC372150Ebi;
import X.InterfaceC372160Ebj;
import X.InterfaceC372210Ebo;
import X.InterfaceC372910Ecw;
import X.InterfaceC392390FJy;
import X.InterfaceC392560FKp;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class FocusableNode extends C0FKA implements InterfaceC392560FKp, InterfaceC392390FJy, C0FKV, InterfaceC372910Ecw {
    public InterfaceC372160Ebj p;
    public final C373040Ed9 q;
    public final FocusableInteractionNode r;
    public final C372120Ebf s;

    /* renamed from: t, reason: collision with root package name */
    public final C372110Ebe f5061t;
    public final BringIntoViewRequesterImpl u;
    public final C372180Ebl v;

    @Override // X.InterfaceC392390FJy
    public final /* synthetic */ void LIZLLL(long j) {
    }

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJIILLIIL() {
        return false;
    }

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJLJLLL() {
        return false;
    }

    @Override // X.InterfaceC372910Ecw
    public final void LJJIIZ(NodeCoordinator nodeCoordinator) {
        this.f5061t.LJJIIZ(nodeCoordinator);
    }

    @Override // X.InterfaceC392390FJy
    public final void LJJJLL(NodeCoordinator nodeCoordinator) {
        this.v.o = nodeCoordinator;
    }

    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        this.q.LJJZZIII(c0flm);
    }

    @DebugMetadata(c = "androidx.compose.foundation.FocusableNode$onFocusEvent$1", f = "Focusable.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.FocusableNode$onFocusEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FocusableNode.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                BringIntoViewRequesterImpl bringIntoViewRequesterImpl = FocusableNode.this.u;
                this.label = 1;
                if (bringIntoViewRequesterImpl.LIZ(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ebl, X.0FK7] */
    public FocusableNode(InterfaceC370670EYk interfaceC370670EYk) {
        C373040Ed9 c373040Ed9 = new C373040Ed9();
        LLFF(c373040Ed9);
        this.q = c373040Ed9;
        FocusableInteractionNode focusableInteractionNode = new FocusableInteractionNode(interfaceC370670EYk);
        LLFF(focusableInteractionNode);
        this.r = focusableInteractionNode;
        C372120Ebf c372120Ebf = new C372120Ebf();
        LLFF(c372120Ebf);
        this.s = c372120Ebf;
        C372110Ebe c372110Ebe = new C372110Ebe();
        LLFF(c372110Ebe);
        this.f5061t = c372110Ebe;
        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl = new BringIntoViewRequesterImpl();
        this.u = bringIntoViewRequesterImpl;
        ?? r0 = new AbstractC371980EbR(bringIntoViewRequesterImpl) { // from class: X.0Ebl
            public InterfaceC372200Ebn p;

            @Override // X.C0FK7
            public final void LJZ() {
                InterfaceC372200Ebn interfaceC372200Ebn = this.p;
                if (interfaceC372200Ebn instanceof BringIntoViewRequesterImpl) {
                    Intrinsics.checkNotNull(interfaceC372200Ebn, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
                    ((BringIntoViewRequesterImpl) interfaceC372200Ebn).LIZ.LJIIJJI(this);
                }
            }

            @Override // X.C0FK7
            public final void LJLZ() {
                InterfaceC372200Ebn interfaceC372200Ebn = this.p;
                if (interfaceC372200Ebn instanceof BringIntoViewRequesterImpl) {
                    Intrinsics.checkNotNull(interfaceC372200Ebn, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
                    ((BringIntoViewRequesterImpl) interfaceC372200Ebn).LIZ.LJIIJJI(this);
                }
                if (interfaceC372200Ebn instanceof BringIntoViewRequesterImpl) {
                    ((BringIntoViewRequesterImpl) interfaceC372200Ebn).LIZ.LIZIZ(this);
                }
                this.p = interfaceC372200Ebn;
            }

            {
                this.p = bringIntoViewRequesterImpl;
            }
        };
        LLFF(r0);
        this.v = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0EYY, X.0EYl] */
    @Override // X.InterfaceC392560FKp
    public void onFocusEvent(InterfaceC372160Ebj interfaceC372160Ebj) {
        Function1 function1;
        Function1 function12;
        if (!Intrinsics.areEqual(this.p, interfaceC372160Ebj)) {
            boolean zIsFocused = interfaceC372160Ebj.isFocused();
            C387240F0d c387240F0dLIZJ = null;
            if (zIsFocused) {
                BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, null, new AnonymousClass1(null), 3, null);
            }
            if (this.f1548m) {
                C0FK2.LJ(this).LJJIJIIJI();
            }
            FocusableInteractionNode focusableInteractionNode = this.r;
            InterfaceC370670EYk interfaceC370670EYk = focusableInteractionNode.n;
            if (interfaceC370670EYk != null) {
                if (zIsFocused) {
                    C370680EYl c370680EYl = focusableInteractionNode.o;
                    if (c370680EYl != null) {
                        focusableInteractionNode.LLFF(interfaceC370670EYk, new C370570EYa(c370680EYl));
                        focusableInteractionNode.o = null;
                    }
                    ?? r0 = new C0EYY() { // from class: X.0EYl
                    };
                    focusableInteractionNode.LLFF(interfaceC370670EYk, r0);
                    focusableInteractionNode.o = r0;
                } else {
                    C370680EYl c370680EYl2 = focusableInteractionNode.o;
                    if (c370680EYl2 != null) {
                        focusableInteractionNode.LLFF(interfaceC370670EYk, new C370570EYa(c370680EYl2));
                        focusableInteractionNode.o = null;
                    }
                }
            }
            C372110Ebe c372110Ebe = this.f5061t;
            if (zIsFocused != c372110Ebe.n) {
                if (!zIsFocused) {
                    if (c372110Ebe.f1548m && (function12 = (Function1) C390070FBa.LIZ(c372110Ebe, FocusedBoundsKt.LIZ)) != null) {
                        function12.invoke(null);
                    }
                } else {
                    InterfaceC372210Ebo interfaceC372210Ebo = c372110Ebe.o;
                    if (interfaceC372210Ebo != null) {
                        Intrinsics.checkNotNull(interfaceC372210Ebo);
                        if (interfaceC372210Ebo.isAttached() && c372110Ebe.f1548m && (function1 = (Function1) C390070FBa.LIZ(c372110Ebe, FocusedBoundsKt.LIZ)) != null) {
                            function1.invoke(c372110Ebe.o);
                        }
                    }
                }
                c372110Ebe.n = zIsFocused;
            }
            C372120Ebf c372120Ebf = this.s;
            if (zIsFocused) {
                c372120Ebf.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C0FKC.LIZ(c372120Ebf, new ALambdaS533S0200000_8(objectRef, (Ref.ObjectRef<InterfaceC372130Ebg>) c372120Ebf, (C372120Ebf) 1));
                InterfaceC372130Ebg interfaceC372130Ebg = (InterfaceC372130Ebg) objectRef.element;
                if (interfaceC372130Ebg != null) {
                    c387240F0dLIZJ = interfaceC372130Ebg.LIZJ();
                }
                c372120Ebf.n = c387240F0dLIZJ;
            } else {
                InterfaceC372150Ebi interfaceC372150Ebi = c372120Ebf.n;
                if (interfaceC372150Ebi != null) {
                    interfaceC372150Ebi.release();
                }
                c372120Ebf.n = null;
            }
            c372120Ebf.o = zIsFocused;
            this.q.n = zIsFocused;
            this.p = interfaceC372160Ebj;
        }
    }
}
