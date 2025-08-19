package com.bytedance.android.livesdk.interactivity.api;

import X.C06H3;
import X.C1408970mey;
import X.C1566805y3;
import X.C1567205y7;
import X.C1600750reI;
import X.C1606410rnQ;
import X.C1756906nc;
import X.C2258541DLl;
import X.C902590ZMg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1725406iX;
import X.InterfaceC1753706n6;
import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class EpisodeInteractiveService implements IEpisodeInteractiveService {
    @Override // com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService
    public Class<? extends Widget> getEpisodePlayEventNotifyWidgetClass() {
        return C902590ZMg.class;
    }

    @Override // com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService
    public Class<? extends Widget> getEpisodeSeekMessageServiceWidgetClass() {
        return C1600750reI.class;
    }

    @Override // com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService
    public void setUpForTemplate(Object obj, DataCenter dataCenter) {
        C06H3 c06h3LJIIL;
        boolean zIsInteractConfigExist;
        InterfaceC1162204Zt<Room> room;
        Room value;
        EpisodeExtraInfo episodeComponentData;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if ((obj instanceof C1567205y7) && (c06h3LJIIL = C1756906nc.LJIIL()) != null) {
            RoomContext roomContextLIZIZ = ((C1567205y7) obj).LIZIZ();
            if (roomContextLIZIZ != null && (room = roomContextLIZIZ.getRoom()) != null && (value = room.getValue()) != null && (episodeComponentData = value.getEpisodeComponentData()) != null) {
                zIsInteractConfigExist = episodeComponentData.isInteractConfigExist();
            } else {
                zIsInteractConfigExist = false;
            }
            c06h3LJIIL.LIZLLL(dataCenter, zIsInteractConfigExist);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService
    public IMessageManager provideSeekMessageManager(final Context context, final DataCenter dataCenter, final boolean z, final long j, final long j2, final int i, final long j3) {
        boolean z2;
        C1606410rnQ c1606410rnQ;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        C2258541DLl c2258541DLl;
        InterfaceC1162704Zy<Episode> episode2;
        Episode value2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        final String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        VSDataContext.f6253m.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j4 = 0;
        if (z2) {
            VSDataContext vSDataContextLIZIZ2 = C1566805y3.LIZIZ(dataCenter);
            if (vSDataContextLIZIZ2 != null && (episode2 = vSDataContextLIZIZ2.getEpisode()) != null && (value2 = episode2.getValue()) != null) {
                j4 = value2.attachRoomId;
            }
            c1606410rnQ = new C1606410rnQ(j, j4);
        } else {
            InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
            if (interfaceC1753706n6LIZJ != null && interfaceC1753706n6LIZJ.LIZJ(dataCenter)) {
                InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(dataCenter);
                if (interfaceC1725406iXLIZLLL != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (value = episode.getValue()) != null) {
                    j4 = value.attachRoomId;
                }
                c1606410rnQ = new C1606410rnQ(j, j4);
            } else {
                c1606410rnQ = new C1606410rnQ(j);
            }
        }
        InterfaceC1753706n6 interfaceC1753706n6LIZJ2 = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ2 != null && interfaceC1753706n6LIZJ2.LIZJ(dataCenter)) {
            Intrinsics.checkNotNull(currentUserIdStr);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1606410rnQ);
            c2258541DLl = new C2258541DLl(dataCenter, context, j, currentUserIdStr, z, j2, i, j3, listListOf) { // from class: X.0752
                @Override // X.C2258541DLl
                public final String LIZIZ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
                    sb.append("/webcast/im/fetch/traceable/");
                    return StringBuilderCache.release(sb);
                }

                @Override // X.C2258541DLl
                public final HashMap<String, String> LJIIIIZZ() {
                    HashMap<String, String> mapLJIIIIZZ = super.LJIIIIZZ();
                    EpisodeBasicInfo episodeBasicInfo = DataCenterExtensionsKt.episode(this.LIZ).episodeBasicInfo;
                    if (episodeBasicInfo != null) {
                        Long lValueOf = Long.valueOf(episodeBasicInfo.getGroupId());
                        if (lValueOf.longValue() != 0) {
                            mapLJIIIIZZ.put("group_id", String.valueOf(lValueOf.longValue()));
                        }
                    }
                    return mapLJIIIIZZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(dataCenter, context, j, currentUserIdStr, z, j2, i, j3, listListOf);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(currentUserIdStr, "userId");
                }
            };
        } else {
            Intrinsics.checkNotNull(currentUserIdStr);
            c2258541DLl = new C2258541DLl(dataCenter, context, j, currentUserIdStr, z, j2, i, j3, CollectionsKt__CollectionsJVMKt.listOf(c1606410rnQ));
        }
        return C1408970mey.LIZ(c2258541DLl);
    }
}
