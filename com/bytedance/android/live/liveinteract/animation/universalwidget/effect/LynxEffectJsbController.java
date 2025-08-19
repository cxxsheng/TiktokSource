package com.bytedance.android.live.liveinteract.animation.universalwidget.effect;

import X.C0QGL;
import X.C671580QFt;
import com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LynxEffectJsbController {
    public final Object LIZ;

    public LynxEffectJsbController(C671580QFt effectManager) {
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        this.LIZ = effectManager;
    }

    public final void LIZ(JsonObject jsonObject, C0QGL cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS289S0300000_15(this, jsonObject, cb, 7));
    }

    public final void LIZJ(JsonObject jsonObject, C0QGL cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectComposer from script, ");
        sb.append(jsonObject);
        ALogger.i("LynxEffectJsbController", StringBuilderCache.release(sb));
        if (!(this.LIZ instanceof C671580QFt)) {
            ALogger.e("LynxEffectJsbController", "setEffectComposer failed, effectManager is null.");
            cb.LIZ(SendInteractEffectEventResultModel.Code.Failed, "", null);
        } else {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS289S0300000_15(this, jsonObject, cb, 8));
        }
    }

    public final void LJ(JsonObject jsonObject, final C0QGL cb) {
        final boolean asBoolean;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(cb, "cb");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectEnable from script, ");
        sb.append(jsonObject);
        ALogger.i("LynxEffectJsbController", StringBuilderCache.release(sb));
        JsonElement jsonElement2 = jsonObject.get("params");
        if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("enable")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        if (!(this.LIZ instanceof C671580QFt)) {
            ALogger.e("LynxEffectJsbController", "setEffectEnable failed.", new Throwable());
            cb.LIZ(SendInteractEffectEventResultModel.Code.Failed, "", null);
        } else {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.universalwidget.effect.LynxEffectJsbController$setEffectEnable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    try {
                        ((C671580QFt) this.this$0.LIZ).LIZLLL(new ALambdaS899S0100000_15(cb, 114), asBoolean);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.ani1.uni19.ef.LynxEffectJsbController$setEffectEnable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        cb.LIZ(SendInteractEffectEventResultModel.Code.Failed, "", null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[PHI: r7
      0x006a: PHI (r7v1 int) = (r7v0 int), (r7v4 int) binds: [B:29:0x0067, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.google.gson.JsonObject r13, X.C0QGL r14) {
        /*
            r12 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendEffectMessage from script, "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxEffectJsbController"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            r2 = 0
            if (r13 == 0) goto L6e
            java.lang.String r0 = "params"
            com.google.gson.JsonElement r0 = r13.get(r0)
            if (r0 == 0) goto L6e
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()
        L24:
            r9 = 0
            if (r1 == 0) goto L66
            java.lang.String r0 = "msgID"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L66
            int r7 = r0.getAsInt()
        L33:
            java.lang.String r0 = "arg1"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L6a
            int r8 = r0.getAsInt()
        L3f:
            java.lang.String r0 = "arg2"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L4b
            int r9 = r0.getAsInt()
        L4b:
            java.lang.String r3 = ""
            java.lang.String r0 = "arg3"
            if (r1 == 0) goto L5d
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L5d
            java.lang.String r10 = r0.getAsString()
            if (r10 != 0) goto L5e
        L5d:
            r10 = r3
        L5e:
            if (r7 > 0) goto L70
            com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel.Code.Failed
            r14.LIZ(r0, r3, r2)
            return
        L66:
            r7 = 0
            if (r1 == 0) goto L6a
            goto L33
        L6a:
            r8 = 0
            if (r1 == 0) goto L4b
            goto L3f
        L6e:
            r1 = r2
            goto L24
        L70:
            java.lang.Object r4 = r12.LIZ
            boolean r0 = r4 instanceof X.C671580QFt
            if (r0 == 0) goto Lc8
            X.0QFt r4 = (X.C671580QFt) r4
            if (r4 == 0) goto Lc8
            kotlin.random.Random r0 = X.C671580QFt.LJII
            long r0 = r0.nextLong()
            boolean r11 = r4.LIZJ()
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "sendEffectMessage.session:"
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = ". useLiveCore:"
            r5.append(r0)
            r5.append(r11)
            java.lang.String r0 = ", msgId:"
            r5.append(r0)
            r5.append(r7)
            java.lang.String r0 = ", arg1:"
            r5.append(r0)
            r5.append(r8)
            java.lang.String r0 = ", arg2:"
            r5.append(r0)
            r5.append(r9)
            java.lang.String r0 = ", arg3:"
            r5.append(r0)
            r5.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            java.lang.String r0 = "[MultiLinkEffect]MultiLinkEffectManager"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            X.0QGH r6 = r4.LIZIZ
            if (r6 == 0) goto Lc8
            r6.LIZ(r7, r8, r9, r10, r11)
        Lc8:
            com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel.Code.Success
            r14.LIZ(r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.effect.LynxEffectJsbController.LIZIZ(com.google.gson.JsonObject, X.0QGL):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0024 A[PHI: r6
      0x0024: PHI (r6v6 java.lang.String) = (r6v0 java.lang.String), (r6v7 java.lang.String) binds: [B:14:0x0022, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032 A[PHI: r6
      0x0032: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v6 java.lang.String), (r6v6 java.lang.String) binds: [B:14:0x0022, B:16:0x002a, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.google.gson.JsonObject r10, X.C671580QFt r11, X.C0QGL r12) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.effect.LynxEffectJsbController.LIZLLL(com.google.gson.JsonObject, X.0QFt, X.0QGL):void");
    }
}
