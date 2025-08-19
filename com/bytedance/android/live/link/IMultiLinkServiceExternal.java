package com.bytedance.android.live.link;

import X.C0C3O;
import X.C0C5U;
import X.C0C5Y;
import X.C0P8T;
import X.C0QBG;
import X.C316830CNi;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;

/* loaded from: classes8.dex */
public interface IMultiLinkServiceExternal extends IService {
    C316830CNi createRevRtcData();

    int getAnchorCount();

    String getAnchorCountString();

    C0C5Y getControlService();

    @Deprecated(message = "controlService")
    C0C5Y getControlServiceExternal();

    C0P8T getIAudioFilterManagerProxy(IAudioFilterManager iAudioFilterManager);

    @Deprecated(message = "linkAnchorCount")
    String getLinkAnchorCountString();

    C0QBG getMultiAnchorService();

    @Deprecated(message = "multiAnchorService")
    C0QBG getMultiAnchorServiceExternal();

    C0C3O getMultiDataHolder();

    @Deprecated(message = "multiDataHolder")
    C0C3O getMultiDataHolderExternal();

    C0C5U getPkService();

    @Deprecated(message = "pkService")
    C0C5U getPkServiceExternal();

    boolean hasRightEnteringScene(DataCenter dataCenter, PaidSceneEnum paidSceneEnum, List<? extends PaidSceneEnum> list);

    boolean isPaidLive(DataCenter dataCenter);

    Observable<Pair<PaidSceneEnum, PaidSceneState>> registerCurrentStateChangeForAllScene(DataCenter dataCenter);
}
