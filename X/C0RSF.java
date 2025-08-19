package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSF implements C0RBT {
    public Function5<? super Long, ? super Long, ? super String, ? super Effect, ? super Boolean, Integer> LIZ;
    public Effect LIZIZ;

    @Override // X.C0RBT
    public final Effect LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0RBT
    public final int LIZIZ() {
        return LIZLLL(null, false);
    }

    public C0RSF(Function5<? super Long, ? super Long, ? super String, ? super Effect, ? super Boolean, Integer> setSticker) {
        Intrinsics.checkNotNullParameter(setSticker, "setSticker");
        this.LIZ = setSticker;
    }

    @Override // X.C0RBT
    public final int LIZJ(Effect sticker, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return LIZLLL(sticker, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[PHI: r1
      0x003a: PHI (r1v3 long) = (r1v1 long), (r1v4 long) binds: [B:24:0x0069, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZLLL(com.ss.android.ugc.effectmanager.effect.model.Effect r12, boolean r13) {
        /*
            r11 = this;
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "EffectStickerLoader#setSticker:effectId:"
            r1.append(r0)
            r9 = r12
            if (r9 == 0) goto L6c
            java.lang.String r0 = r9.getEffectId()
        L14:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            r11.LIZIZ = r9
            r3 = 0
            if (r9 == 0) goto L67
            java.lang.String r0 = r9.getEffectId()
            if (r0 == 0) goto L67
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L67
            long r1 = r0.longValue()
        L34:
            java.lang.String r8 = r9.getUnzipPath()
            if (r8 != 0) goto L3c
        L3a:
            java.lang.String r8 = ""
        L3c:
            if (r9 == 0) goto L4e
            java.lang.String r0 = r9.getEffectId()
            if (r0 == 0) goto L4e
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L4e
            long r3 = r0.longValue()
        L4e:
            kotlin.jvm.functions.Function5<? super java.lang.Long, ? super java.lang.Long, ? super java.lang.String, ? super com.ss.android.ugc.effectmanager.effect.model.Effect, ? super java.lang.Boolean, java.lang.Integer> r5 = r11.LIZ
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r13)
            java.lang.Object r0 = r5.invoke(r6, r7, r8, r9, r10)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
        L67:
            r1 = 0
            if (r9 == 0) goto L3a
            goto L34
        L6c:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RSF.LIZLLL(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):int");
    }
}
