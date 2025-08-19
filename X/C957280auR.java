package X;

import com.bytedance.android.live.base.model.user.ProfileFansClubData;
import com.bytedance.android.live.base.model.user.ProfileFansClubData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957280auR {
    public static ProfileFansClubData LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileFansClubData profileFansClubData = new ProfileFansClubData();
        ProfileFansClubData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileFansClubData__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileFansClubData.anchorId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileFansClubData__ProtoDecoder.meta_club_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileFansClubData.clubName = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileFansClubData__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileFansClubData.level = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileFansClubData__ProtoDecoder.meta_user_fans_club_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileFansClubData.userFansClubStatus = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProfileFansClubData__ProtoDecoder.meta_badge;
        if (dataNode.contains(interfaceC21252217zR5)) {
            profileFansClubData.badge = (ProfileFansClubData.ProfileUserBadge) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ProfileFansClubData__ProtoDecoder.meta_available_gift_ids;
        if (dataNode.contains(interfaceC21252217zR6)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR6);
        } else {
            if (profileFansClubData.availableGiftIds == null) {
                arrayList = new ArrayList<>();
            }
            return profileFansClubData;
        }
        profileFansClubData.availableGiftIds = arrayList;
        return profileFansClubData;
    }
}
