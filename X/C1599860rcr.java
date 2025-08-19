package X;

import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;

/* renamed from: X.0rcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599860rcr extends BaseEnterUserMessage {
    public final INotifyEffectMessage LJIJ;
    public boolean LJIJI;

    public final boolean LIZ() {
        INotifyEffectMessage iNotifyEffectMessage = this.LJIJ;
        if (iNotifyEffectMessage != null && iNotifyEffectMessage.getCombinedText() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1599860rcr(com.bytedance.android.live.base.model.message.INotifyEffectMessage r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            r8 = this;
            r8.<init>(r10, r11, r12)
            r8.LJIJ = r9
            java.lang.String r7 = "sceneConfig is null"
            r3 = 0
            java.lang.String r6 = "notifyEffectMessage is null"
            java.lang.String r5 = "NotifyEffectMessage"
            if (r9 != 0) goto L32
            com.bytedance.android.live.core.log.ALogger.i(r5, r6)
        L12:
            r0 = 40000(0x9c40, double:1.97626E-319)
        L15:
            r8.LJIILL = r0
            if (r9 != 0) goto L1f
            com.bytedance.android.live.core.log.ALogger.i(r5, r6)
        L1c:
            r8.LJIILJJIL = r3
            return
        L1f:
            com.bytedance.android.live.base.model.message.ISceneConfig r0 = r9.getSceneConfig()
            if (r0 != 0) goto L29
            com.bytedance.android.live.core.log.ALogger.i(r5, r7)
            goto L1c
        L29:
            com.bytedance.android.live.base.model.message.ISceneConfig r0 = r9.getSceneConfig()
            long r3 = r0.getValidTime()
            goto L1c
        L32:
            com.bytedance.android.live.base.model.message.ISceneConfig r0 = r9.getSceneConfig()
            if (r0 != 0) goto L3c
            com.bytedance.android.live.core.log.ALogger.i(r5, r7)
            goto L12
        L3c:
            long r1 = r9.getScenePriority()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L4a
            java.lang.String r0 = "Server did not dispatch remote priority"
            com.bytedance.android.live.core.log.ALogger.i(r5, r0)
            goto L12
        L4a:
            long r0 = r9.getScenePriority()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1599860rcr.<init>(com.bytedance.android.live.base.model.message.INotifyEffectMessage, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
