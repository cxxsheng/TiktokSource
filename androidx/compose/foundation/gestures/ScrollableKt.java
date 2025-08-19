package androidx.compose.foundation.gestures;

import X.C0EYM;
import X.C371090Ea0;
import X.C371160Ea7;
import X.C371290EaK;
import X.C372070Eba;
import X.C373220EdR;
import X.C373240EdT;
import X.C373290EdY;
import X.InterfaceC371120Ea3;
import X.InterfaceC371170Ea8;
import X.InterfaceC371300EaL;
import X.InterfaceC371310EaM;
import X.InterfaceC371540Eaj;
import X.InterfaceC371550Eak;
import X.InterfaceC373180EdN;
import X.InterfaceC387190Ezy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class ScrollableKt {
    public static final Function1<C373240EdT, Boolean> LIZ = AFLambdaS360S0000000_8.get$arr$(35);
    public static final Function3<CoroutineScope, C0EYM, Continuation<? super Unit>, Object> LIZIZ = new ScrollableKt$NoOpOnDragStarted$1(null);
    public static final C371160Ea7 LIZJ = new InterfaceC371550Eak() { // from class: X.0Ea7
        @Override // X.InterfaceC371550Eak
        public final float LIZ(float f) {
            return f;
        }
    };
    public static final C372070Eba<Boolean> LIZLLL = new C372070Eba<>(AFLambdaS304S0000000_8.get$arr$(4));
    public static final C373290EdY LJ = new InterfaceC373180EdN() { // from class: X.0EdY
        @Override // X.InterfaceC373180EdN
        public final float getScaleFactor() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        public final CoroutineContext.Key getKey() {
            return InterfaceC373180EdN.LJ;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.fold(this, r, function2);
        }
    };
    public static final C373220EdR LJFF = new InterfaceC371120Ea3() { // from class: X.0EdR
        public final /* synthetic */ long LIZLLL(float f) {
            return C0F05.LIZIZ(this, f);
        }

        @Override // X.InterfaceC371120Ea3
        public final /* synthetic */ long LJJII(long j) {
            return C386950Eza.LIZJ(this, j);
        }

        @Override // X.InterfaceC371120Ea3
        public final /* synthetic */ int LJJIJIIJIL(float f) {
            return C386950Eza.LIZ(f, this);
        }

        @Override // X.InterfaceC371120Ea3
        public final /* synthetic */ float LJJIJIL(long j) {
            return C386950Eza.LIZIZ(this, j);
        }

        @Override // X.InterfaceC371130Ea4
        public final /* synthetic */ float LJJJIL(long j) {
            return C0F05.LIZ(this, j);
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJJLIIIJJIZ(float f) {
            return f * 1.0f;
        }

        @Override // X.InterfaceC371120Ea3
        public final float getDensity() {
            return 1.0f;
        }

        @Override // X.InterfaceC371130Ea4
        public final float getFontScale() {
            return 1.0f;
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJLJLJ(float f) {
            return f / 1.0f;
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJLJL(int i) {
            return i / 1.0f;
        }

        @Override // X.InterfaceC371120Ea3
        public final long LJJIIZI(float f) {
            return LIZLLL(LJLJLJ(f));
        }
    };

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r6, kotlin.coroutines.Continuation<? super X.C373510Edu> r7) {
        /*
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            if (r0 == 0) goto L3e
            r5 = r7
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r5 = (androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L44
            java.lang.Object r6 = r5.L$0
            X.0EaF r6 = (X.InterfaceC371240EaF) r6
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            X.0Edu r4 = (X.C373510Edu) r4
            int r1 = r4.LIZJ
            r0 = 6
            if (r1 != r0) goto L31
            return r4
        L2e:
            kotlin.ResultKt.throwOnFailure(r4)
        L31:
            r5.L$0 = r6
            r5.label = r2
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            java.lang.Object r4 = r6.LJJJJ(r0, r5)
            if (r4 != r3) goto L26
            return r3
        L3e:
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r5 = new androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            r5.<init>(r7)
            goto L12
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableKt.LIZ(X.0EaF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static InterfaceC387190Ezy LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC371170Ea8 interfaceC371170Ea8, Orientation orientation, InterfaceC371310EaM interfaceC371310EaM, boolean z, boolean z2, InterfaceC371540Eaj interfaceC371540Eaj, C371090Ea0 c371090Ea0) {
        InterfaceC371300EaL.LIZ.getClass();
        return interfaceC387190Ezy.LJIIIZ(new ScrollableElement(interfaceC371170Ea8, orientation, interfaceC371310EaM, z, z2, interfaceC371540Eaj, c371090Ea0, C371290EaK.LIZJ));
    }
}
