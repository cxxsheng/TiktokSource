package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.VIDEO_ANCHOR_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VIDEO_AUDIENCE_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VIDEO_FAST_MATCH_ENTRY_STYLE;
import com.bytedance.android.livesdk.config.VOICE_ANCHOR_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VOICE_AUDIENCE_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VOICE_FAST_MATCH_ENTRY_STYLE;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTP {
    public static final Integer LIZ = VIDEO_FAST_MATCH_ENTRY_STYLE.INSTANCE.getValue();
    public static final Integer LIZIZ = VOICE_FAST_MATCH_ENTRY_STYLE.INSTANCE.getValue();
    public static final Integer LIZJ = VIDEO_AUDIENCE_APPLY_REASON_ENABLE.INSTANCE.getValue();
    public static final Integer LIZLLL = VOICE_AUDIENCE_APPLY_REASON_ENABLE.INSTANCE.getValue();
    public static final Integer LJ = VIDEO_ANCHOR_APPLY_REASON_ENABLE.INSTANCE.getValue();
    public static final Integer LJFF = VOICE_ANCHOR_APPLY_REASON_ENABLE.INSTANCE.getValue();

    @JvmStatic
    public static final boolean LIZIZ() {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 5) {
            if (currentScene != 12 && currentScene != 8) {
                if (currentScene != 9) {
                    return false;
                }
            } else {
                return C0Q6W.LJIL();
            }
        }
        return C0Q6W.LLIIZ();
    }

    public static int LIZJ() {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 5) {
            if ((currentScene != 8 && currentScene != 12) || !C0Q6W.LJIL()) {
                return 0;
            }
            Integer VIDEO_FAST_MATCH_ENTRY_STYLE = LIZ;
            Intrinsics.checkNotNullExpressionValue(VIDEO_FAST_MATCH_ENTRY_STYLE, "VIDEO_FAST_MATCH_ENTRY_STYLE");
            return VIDEO_FAST_MATCH_ENTRY_STYLE.intValue();
        }
        if (!C0Q6W.LLIIZ()) {
            return 0;
        }
        Integer VOICE_FAST_MATCH_ENTRY_STYLE = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(VOICE_FAST_MATCH_ENTRY_STYLE, "VOICE_FAST_MATCH_ENTRY_STYLE");
        return VOICE_FAST_MATCH_ENTRY_STYLE.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L33
            boolean r0 = r6.isThirdParty()
            if (r0 != 0) goto L33
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r1 = r0.getCurrentScene()
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            java.lang.Boolean r0 = r0.isAnchor()
            if (r0 == 0) goto L97
            boolean r4 = r0.booleanValue()
        L23:
            r0 = 5
            r3 = 1
            if (r1 == r0) goto L74
            r0 = 12
            if (r1 == r0) goto L34
            r0 = 8
            if (r1 == r0) goto L34
            r0 = 9
            if (r1 == r0) goto L74
        L33:
            return r5
        L34:
            java.util.Map r1 = r6.getAnchorABMap()
            if (r1 == 0) goto L72
            java.lang.String r0 = "video_anchor_apply_reason_enable"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L42:
            if (r4 == 0) goto L5d
            java.lang.Integer r0 = X.C0BTP.LJ
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            if (r0 != r3) goto L33
        L4e:
            if (r2 == 0) goto L80
            int r0 = r2.length()
            if (r0 == 0) goto L80
            int r0 = java.lang.Integer.parseInt(r2)
            if (r0 != r3) goto L33
            goto L80
        L5d:
            r1 = 0
            if (r4 != 0) goto L70
            java.lang.Integer r0 = X.C0BTP.LIZJ
            if (r0 == 0) goto L70
            int r0 = r0.intValue()
            if (r0 != r3) goto L70
            r0 = 1
        L6b:
            if (r1 != 0) goto L4e
            if (r0 == 0) goto L33
            goto L4e
        L70:
            r0 = 0
            goto L6b
        L72:
            r2 = 0
            goto L42
        L74:
            if (r4 == 0) goto L82
            java.lang.Integer r0 = X.C0BTP.LJFF
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            if (r0 != r3) goto L33
        L80:
            r5 = 1
            return r5
        L82:
            r1 = 0
            if (r4 != 0) goto L95
            java.lang.Integer r0 = X.C0BTP.LIZLLL
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
            if (r0 != r3) goto L95
            r0 = 1
        L90:
            if (r1 != 0) goto L80
            if (r0 == 0) goto L33
            goto L80
        L95:
            r0 = 0
            goto L90
        L97:
            r4 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BTP.LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }
}
