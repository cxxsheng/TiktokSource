package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.ReplayPortraitBarrageSettingDialog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.VSLandscapeBarrageSettingDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1738106ka extends C1737206kR {
    public final int LJIIZILJ() {
        int i = C1736906kO.LIZ[LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d3eb0;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d3eb2;
        }
        return R.layout.__res_0x7f0d3eb1;
    }

    public final InterfaceC1705106fG LJIJ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        int i = C1736906kO.LIZ[LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ReplayPortraitBarrageSettingDialog.Companion.getClass();
                    ReplayPortraitBarrageSettingDialog replayPortraitBarrageSettingDialog = new ReplayPortraitBarrageSettingDialog();
                    replayPortraitBarrageSettingDialog.dataCenter = dataCenter;
                    replayPortraitBarrageSettingDialog.mContext = context;
                    return replayPortraitBarrageSettingDialog;
                }
                throw new NoWhenBranchMatchedException();
            }
            return new VSLandscapeBarrageSettingDialog(context, dataCenter);
        }
        ReplayPortraitBarrageSettingDialog.Companion.getClass();
        ReplayPortraitBarrageSettingDialog replayPortraitBarrageSettingDialog2 = new ReplayPortraitBarrageSettingDialog();
        replayPortraitBarrageSettingDialog2.dataCenter = dataCenter;
        replayPortraitBarrageSettingDialog2.mContext = context;
        return replayPortraitBarrageSettingDialog2;
    }
}
