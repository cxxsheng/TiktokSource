package com.bytedance.android.livesdk.interactivity.api.medialink;

import X.AbstractC15869063c;
import X.C06AS;
import X.InterfaceC21054317Ko;
import android.view.ViewGroup;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.medialink.service.MediaLinkOutServiceImp")
/* loaded from: classes34.dex */
public interface IMediaLinkOutService extends IService {
    boolean blockDigg();

    Widget createMediaMultiAnchorWidget(Object obj, InterfaceC21054317Ko interfaceC21054317Ko);

    Widget createMediaMultiAudienceWidget(InterfaceC21054317Ko interfaceC21054317Ko);

    AbstractC15869063c createRevMediaControlWidget(Room room, C06AS c06as, ViewGroup viewGroup);

    void finishMediaAnchorLink(int i, String str);

    boolean isMediaLinkOn();

    boolean isUserInMediaLink(String str);

    void onClickLinkIcon();
}
