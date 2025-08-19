package X;

import android.content.Context;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.ss.android.videoshop.context.VideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1727506is {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r6, int r7) {
        /*
            X.06xV r1 = X.C1704906fE.LIZLLL()
            if (r1 == 0) goto L17
            r3 = r6
            if (r3 == 0) goto L18
            r2 = 1
            if (r3 == r2) goto L10
            r0 = 8
            if (r3 == r0) goto L18
        L10:
            r6 = 0
            java.lang.String r5 = ""
            r4 = r7
            r1.K0(r2, r3, r4, r5, r6)
        L17:
            return
        L18:
            r2 = 2
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1727506is.LIZ(int, int):void");
    }

    public static void LIZIZ(Context context, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        VideoContext videoContext = VideoContext.getVideoContext(context);
        if (videoContext.getLayerHostMediaLayout() == null) {
            return;
        }
        if (z && (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() || !FoldScreenUtils.LJ())) {
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
        if (interfaceC1711406gHLIZIZ != null) {
            interfaceC1711406gHLIZIZ.LJIIIIZZ(z3);
        }
        if (z3 && !z2) {
            videoContext.enterFullScreen();
        } else {
            videoContext.exitFullScreen();
        }
    }
}
