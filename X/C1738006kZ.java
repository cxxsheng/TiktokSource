package X;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.dailog.ReplayLandscapeTopMoreDialog;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.dailog.ReplayToolbarPortraitMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1738006kZ extends C1737206kR {
    public final int LJIJ() {
        int i = C1737006kP.LIZ[LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d40c7;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d40cd;
        }
        return R.layout.__res_0x7f0d40c8;
    }

    public final Dialog LJIIZILJ(Context context, List<? extends ToolbarButton> foldedList, DataCenter dataCenter, List<? extends ToolbarButton> interactList) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(foldedList, "foldedList");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(interactList, "interactList");
        int i2 = C1737006kP.LIZ[LJIILLIIL().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return new ReplayLandscapeTopMoreDialog(context, foldedList, dataCenter, 4, 1, R.layout.__res_0x7f0d410b);
            }
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11adba);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class);
        abstractC1711206gFLIZ.getClass();
        if (abstractC1711206gFLIZ.LJII()) {
            i = R.style.__res_0x7f120c67;
        } else {
            i = R.style.__res_0x7f120c65;
        }
        return new ReplayToolbarPortraitMoreDialog(context, foldedList, interactList, strLJJIII, i, dataCenter);
    }
}
