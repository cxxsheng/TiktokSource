package androidx.compose.foundation.gestures;

import X.AbstractC371440EaZ;
import X.C0EX3;
import X.C0EYM;
import X.C371200EaB;
import X.C371320EaN;
import X.C371410EaW;
import X.C371420EaX;
import X.C371570Eam;
import X.C371580Ean;
import X.C373240EdT;
import X.InterfaceC371210EaC;
import X.InterfaceC371240EaF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes54.dex */
public final class DraggableKt {
    public static final C371200EaB LIZ = new InterfaceC371210EaC() { // from class: X.0EaB
        @Override // X.InterfaceC371210EaC
        public final void LIZIZ(float f) {
        }
    };

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZLLL(r14.LJJLIIIJILLIZJL(), r0) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        if (r15.invoke(r9).booleanValue() != false) goto L41;
     */
    /* JADX WARN: Path cross not found for [B:39:0x00ba, B:21:0x0066], limit reached: 57 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b7 -> B:11:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(X.InterfaceC371240EaF r14, kotlin.jvm.functions.Function1<? super X.C373240EdT, java.lang.Boolean> r15, long r16, kotlin.jvm.functions.Function1<? super X.C373240EdT, kotlin.Unit> r18, kotlin.coroutines.Continuation<? super java.lang.Boolean> r19) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt.LIZJ(X.0EaF, kotlin.jvm.functions.Function1, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        if (r10.LIZIZ() == false) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0146 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v45, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r0v53, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01be -> B:39:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01f8 -> B:15:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x021d -> B:74:0x021f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r15, kotlin.jvm.functions.Function1<? super X.C373240EdT, java.lang.Boolean> r16, kotlin.jvm.functions.Function0<java.lang.Boolean> r17, X.C371570Eam r18, X.InterfaceC371400EaV r19, kotlin.coroutines.Continuation<? super kotlin.Pair<X.C373240EdT, X.C0EYM>> r20) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt.LIZ(X.0EaF, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, X.0Eam, X.0EaV, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object LIZIZ(InterfaceC371240EaF interfaceC371240EaF, C373240EdT c373240EdT, long j, final C371570Eam c371570Eam, final Channel channel, final boolean z, Function1 function1, Continuation continuation) {
        channel.mo3514trySendJP2dKIU(new C371420EaX(C0EYM.LJI(c373240EdT.LIZJ, C0EX3.LIZ(C0EYM.LIZLLL(j) * Math.signum(C0EYM.LIZLLL(c373240EdT.LIZJ)), C0EYM.LJ(j) * Math.signum(C0EYM.LJ(c373240EdT.LIZJ))))));
        if (z) {
            j = C0EYM.LJIIIIZZ(-1.0f, j);
        }
        channel.mo3514trySendJP2dKIU(new C371410EaW(j));
        return LIZJ(interfaceC371240EaF, function1, c373240EdT.LIZ, new Function1<C373240EdT, Unit>() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C373240EdT c373240EdT2) {
                C373240EdT c373240EdT3 = c373240EdT2;
                C371580Ean.LIZ(c371570Eam, c373240EdT3);
                if (!C371320EaN.LIZJ(c373240EdT3)) {
                    long jLJFF = C371320EaN.LJFF(c373240EdT3, false);
                    c373240EdT3.LIZ();
                    SendChannel<AbstractC371440EaZ> sendChannel = channel;
                    if (z) {
                        jLJFF = C0EYM.LJIIIIZZ(-1.0f, jLJFF);
                    }
                    sendChannel.mo3514trySendJP2dKIU(new C371410EaW(jLJFF));
                }
                return Unit.INSTANCE;
            }
        }, continuation);
    }
}
