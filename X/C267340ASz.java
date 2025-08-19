package X;

import com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar;
import com.bytedance.android.livesdkapi.depend.model.live.IAudienceLinkmicEntranceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0ASz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267340ASz {
    public static final String LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118f72);

    public static IAudienceLinkmicEntranceInfo LIZ() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomOthersData others;
        IAnchorBottomToolbar anchorBottomToolbar;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (others = value.getOthers()) != null && (anchorBottomToolbar = others.getAnchorBottomToolbar()) != null) {
            return anchorBottomToolbar.getAudienceLinkmicEntrance();
        }
        return null;
    }
}
