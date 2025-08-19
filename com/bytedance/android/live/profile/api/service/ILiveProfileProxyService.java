package com.bytedance.android.live.profile.api.service;

import X.C0BZZ;
import X.InterfaceC1472050oIi;
import X.InterfaceC953630aoY;
import X.InterfaceC954720aqJ;
import X.InterfaceC954730aqK;
import X.InterfaceC954750aqM;
import X.InterfaceC954770aqO;
import X.InterfaceC955060aqr;
import X.InterfaceC955630arm;
import X.InterfaceC955680arr;
import X.InterfaceC956550atG;
import X.InterfaceC956560atH;
import X.InterfaceC956570atI;
import X.InterfaceC956580atJ;
import X.InterfaceC956600atL;
import X.InterfaceC956620atN;
import X.InterfaceC956650atQ;
import X.InterfaceC957520aup;
import X.InterfaceC957560aut;
import X.InterfaceC957570auu;
import X.InterfaceC957670av4;
import X.InterfaceC957800avH;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ServiceLookup("com.bytedance.android.live.service.LiveProfileProxyService")
/* loaded from: classes16.dex */
public interface ILiveProfileProxyService extends IService {
    InterfaceC956580atJ getAudienceGameContext();

    InterfaceC956650atQ getBackToRoomDataUtils();

    InterfaceC954770aqO getIBroadcastService();

    C0BZZ getIHostCommerceServiceLive();

    InterfaceC957560aut getIHostGameCP();

    InterfaceC955680arr getIHostLiveLocalLife();

    InterfaceC956550atG getIInteractService();

    InterfaceC957670av4 getIKtvService();

    InterfaceC955060aqr getILiveOntologyInfoManager();

    InterfaceC955630arm getILiveVideoFloatWindowService();

    InterfaceC954730aqK getIMediaLinkOutService();

    InterfaceC956620atN getIMicRoomService();

    InterfaceC953630aoY getIPkAudienceLinkOutServiceProxy();

    InterfaceC956570atI getInteractLogUtils();

    InterfaceC954720aqJ getLinkPlayerState();

    InterfaceC1472050oIi getLiveCommonConstants();

    InterfaceC957570auu getLiveRoomEventParamUtils();

    InterfaceC956560atH getLiveSdkLogUtil();

    InterfaceC954750aqM getMultiAnchorOutService();

    String getPlayerUgcRoomUser();

    InterfaceC957800avH getRoomServiceProxy();

    InterfaceC956600atL getSaaSAdapterService();

    <T> T getTestHttpClientService(Class<T> cls);

    InterfaceC957520aup getVrUtils();

    void hsLiveAdMocServiceLogEvent(boolean z, String str, String str2, Map<String, String> map);

    boolean isShelfInfoNotNull();

    Disposable registerLiveEventEnd(Function0<Unit> function0);
}
