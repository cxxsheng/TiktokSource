package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.model.BehaviorType;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745210T4y extends C0T6T {
    public InterfaceC744940T3x LJ;
    public C745140T4r LJFF;
    public PublishModel LJI;

    public C745210T4y() {
        super(null, null, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0120, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0128, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
     */
    @Override // X.C0T6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.Object r10, X.C0T42 r11) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C745210T4y.LIZLLL(java.lang.Object, X.0T42):void");
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        WaveException waveException;
        int code;
        int code2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        C745140T4r c745140T4r = null;
        message = null;
        String message = null;
        if (cause instanceof C745170T4u) {
            waveException = ((C745170T4u) cause).LIZ;
        } else {
            waveException = null;
        }
        if (sourceTag == PublishNodeTag.COMPILE) {
            C745140T4r c745140T4r2 = this.LJFF;
            if (c745140T4r2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
                c745140T4r2 = null;
            }
            String str = c745140T4r2.LIZ;
            if (waveException != null) {
                code2 = waveException.getCode();
                Throwable t2 = waveException.getT();
                if (t2 != null) {
                    message = t2.getMessage();
                }
            } else {
                code2 = -66666;
            }
            RuntimeBehaviorManager.LJIILIIL(code2, str, message);
            return;
        }
        if (sourceTag != PublishNodeTag.UPLOAD) {
            return;
        }
        C745140T4r c745140T4r3 = this.LJFF;
        if (c745140T4r3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
        } else {
            c745140T4r = c745140T4r3;
        }
        String publishId = c745140T4r.LIZ;
        if (waveException != null) {
            code = waveException.getCode();
            Throwable t3 = waveException.getT();
            if (t3 == null || (message = t3.getMessage()) == null) {
            }
            RuntimeBehaviorManager runtimeBehaviorManager = RuntimeBehaviorManager.LIZ;
            Intrinsics.checkNotNullParameter(publishId, "publishId");
            RuntimeBehaviorManager runtimeBehaviorManager2 = RuntimeBehaviorManager.LIZ;
            BehaviorType behaviorType = BehaviorType.FAILED;
            String strValueOf = String.valueOf(code);
            runtimeBehaviorManager2.getClass();
            RuntimeBehaviorManager.LJIIJJI(publishId, behaviorType, "UP", strValueOf, message);
        }
        code = -39993;
        String message2 = "";
        RuntimeBehaviorManager runtimeBehaviorManager3 = RuntimeBehaviorManager.LIZ;
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        RuntimeBehaviorManager runtimeBehaviorManager22 = RuntimeBehaviorManager.LIZ;
        BehaviorType behaviorType2 = BehaviorType.FAILED;
        String strValueOf2 = String.valueOf(code);
        runtimeBehaviorManager22.getClass();
        RuntimeBehaviorManager.LJIIJJI(publishId, behaviorType2, "UP", strValueOf2, message2);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        C745140T4r c745140T4r = null;
        if (sourceTag == PublishNodeTag.COMPILE) {
            C745140T4r c745140T4r2 = this.LJFF;
            if (c745140T4r2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
            } else {
                c745140T4r = c745140T4r2;
            }
            RuntimeBehaviorManager.LJIILIIL(error.getCode(), c745140T4r.LIZ, error.getT().getMessage());
            return;
        }
        String str = "";
        if (sourceTag == PublishNodeTag.UPLOAD) {
            C745140T4r c745140T4r3 = this.LJFF;
            if (c745140T4r3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
            } else {
                c745140T4r = c745140T4r3;
            }
            String publishId = c745140T4r.LIZ;
            int code = error.getCode();
            String message = error.getT().getMessage();
            if (message != null) {
                str = message;
            }
            RuntimeBehaviorManager runtimeBehaviorManager = RuntimeBehaviorManager.LIZ;
            Intrinsics.checkNotNullParameter(publishId, "publishId");
            RuntimeBehaviorManager runtimeBehaviorManager2 = RuntimeBehaviorManager.LIZ;
            BehaviorType behaviorType = BehaviorType.FAILED;
            String strValueOf2 = String.valueOf(code);
            runtimeBehaviorManager2.getClass();
            RuntimeBehaviorManager.LJIIJJI(publishId, behaviorType, "UP", strValueOf2, str);
            return;
        }
        if (sourceTag == PublishNodeTag.AUTH_KEY) {
            C745140T4r c745140T4r4 = this.LJFF;
            if (c745140T4r4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
            } else {
                c745140T4r = c745140T4r4;
            }
            String publishId2 = c745140T4r.LIZ;
            int code2 = error.getCode();
            Intrinsics.checkNotNullExpressionValue(C771520U8d.LIZ(error.getT()), "getLogId(...)");
            String message2 = error.getT().getMessage();
            RuntimeBehaviorManager runtimeBehaviorManager3 = RuntimeBehaviorManager.LIZ;
            Intrinsics.checkNotNullParameter(publishId2, "publishId");
            RuntimeBehaviorManager runtimeBehaviorManager4 = RuntimeBehaviorManager.LIZ;
            BehaviorType behaviorType2 = BehaviorType.FAILED;
            String strValueOf3 = String.valueOf(code2);
            if (message2 != null) {
                str = message2;
            }
            runtimeBehaviorManager4.getClass();
            RuntimeBehaviorManager.LJIIJJI(publishId2, behaviorType2, "AK", strValueOf3, str);
            return;
        }
        if (sourceTag != PublishNodeTag.CREATE_AWEME) {
            return;
        }
        C745140T4r c745140T4r5 = this.LJFF;
        if (c745140T4r5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
        } else {
            c745140T4r = c745140T4r5;
        }
        String publishId3 = c745140T4r.LIZ;
        int code3 = error.getCode();
        Intrinsics.checkNotNullExpressionValue(C771520U8d.LIZ(error.getT()), "getLogId(...)");
        RuntimeBehaviorManager runtimeBehaviorManager5 = RuntimeBehaviorManager.LIZ;
        Intrinsics.checkNotNullParameter(publishId3, "publishId");
        if (code3 != 20) {
            if (code3 != 2158) {
                strValueOf = String.valueOf(code3);
            } else {
                strValueOf = "PK";
            }
        } else {
            strValueOf = "FJ";
        }
        RuntimeBehaviorManager runtimeBehaviorManager6 = RuntimeBehaviorManager.LIZ;
        BehaviorType behaviorType3 = BehaviorType.FAILED;
        runtimeBehaviorManager6.getClass();
        RuntimeBehaviorManager.LJIIJJI(publishId3, behaviorType3, "CA", strValueOf, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    @Override // X.C0T6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r10, int r11, java.lang.Object r12, java.lang.Object r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C745210T4y.LJ(int, int, java.lang.Object, java.lang.Object, boolean):void");
    }
}
