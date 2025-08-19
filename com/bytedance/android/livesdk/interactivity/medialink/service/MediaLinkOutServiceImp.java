package com.bytedance.android.livesdk.interactivity.medialink.service;

import X.AbstractC15869063c;
import X.C06AS;
import X.C17JG;
import X.C17JI;
import X.C21047817Ib;
import X.C21049517Is;
import X.C306510Bt8;
import X.InterfaceC21054317Ko;
import X.InterfaceC306520Bt9;
import X.InterfaceC316240CLb;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaLinkControlWidget;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceWidget;
import com.bytedance.android.livesdk.interactivity.medialink.widget.RevMediaLinkControlWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class MediaLinkOutServiceImp implements IMediaLinkOutService {
    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public void onClickLinkIcon() {
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            c17jgLIZ.onClickLinkIcon();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public boolean blockDigg() {
        InterfaceC306520Bt9.Y2.getClass();
        if (C306510Bt8.LIZ() == null || C21047817Ib.LJI() != 4) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public boolean isMediaLinkOn() {
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null && c17jgLIZ.LJLJJLL(256)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public Widget createMediaMultiAudienceWidget(InterfaceC21054317Ko interfaceC21054317Ko) {
        return new MediaMultiLinkAudienceWidget(interfaceC21054317Ko);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public boolean isUserInMediaLink(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return isUserInMultiAnchorLinkByScene(17, uid);
    }

    private final C17JI getLinkUserCenter(int i) {
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ == null || i != 17) {
            return null;
        }
        return interfaceC306520Bt9LIZ.getLinkUserCenter();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public Widget createMediaMultiAnchorWidget(Object obj, InterfaceC21054317Ko interfaceC21054317Ko) {
        InterfaceC316240CLb interfaceC316240CLb;
        if (obj instanceof InterfaceC316240CLb) {
            interfaceC316240CLb = (InterfaceC316240CLb) obj;
        } else {
            interfaceC316240CLb = null;
        }
        return new MediaMultiLinkAnchorWidget(interfaceC316240CLb, interfaceC21054317Ko);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public void finishMediaAnchorLink(int i, String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ == null) {
            return;
        }
        interfaceC306520Bt9LIZ.LLFF(i, null, reqSrc, true);
    }

    private final boolean isUserInMultiAnchorLinkByScene(int i, String str) {
        String idString;
        User user;
        C17JI linkUserCenter = getLinkUserCenter(i);
        if (linkUserCenter == null || Lists.isEmpty(linkUserCenter.getOnlineUserList())) {
            return false;
        }
        for (AnchorLinkUser anchorLinkUser : linkUserCenter.getOnlineUserList()) {
            if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService
    public AbstractC15869063c createRevMediaControlWidget(Room room, C06AS callback, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (room.isMediaRoom()) {
            return new MediaLinkControlWidget(callback, viewGroup);
        }
        return new RevMediaLinkControlWidget(callback, viewGroup);
    }
}
