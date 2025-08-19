package X;

import X.InterfaceC1462390o38;
import com.bytedance.android.live.broadcastgame.api.model.SupportLiveMode;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.07Ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1860307Ag<T extends InterfaceC1462390o38> implements InterfaceC1464630o6k {
    public DataCenter LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1464620o6j
    public final List<T> LIZ(List<? extends T> dataList) {
        boolean z;
        int value;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter == null) {
            return dataList;
        }
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        int currentScene = 4;
        boolean zLIZ = C270180Abd.LIZ(num.intValue(), 4);
        boolean zLIZ2 = C270180Abd.LIZ(num.intValue(), 64);
        int iLIZIZ = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LIZIZ();
        boolean zLIZ3 = C270180Abd.LIZ(num.intValue(), 2);
        boolean zLJJIJL = ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL();
        if (!C270180Abd.LIZ(num.intValue(), 32) && !C270180Abd.LIZ(num.intValue(), 8)) {
            z = false;
        } else {
            z = true;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = num.intValue();
        if (C270180Abd.LIZ(iIntValue2, 4)) {
            currentScene = 1;
        } else if (!C270180Abd.LIZ(iIntValue2, 2) || !((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL()) {
            if (C270180Abd.LIZ(iIntValue2, 16)) {
                currentScene = 3;
            } else if (C270180Abd.LIZ(iIntValue2, 32)) {
                currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            } else if (C270180Abd.LIZ(iIntValue2, 64)) {
                currentScene = 7;
            } else if (C270180Abd.LIZ(iIntValue2, 8)) {
                currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            } else {
                currentScene = 0;
            }
        }
        if (DataCenterExtensionsKt.isBroadcastVideo(dataCenter)) {
            value = SupportLiveMode.VIDEO.getValue();
        } else if (DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter)) {
            value = SupportLiveMode.OBS.getValue();
        } else if (DataCenterExtensionsKt.isBroadcastAudio(dataCenter)) {
            value = SupportLiveMode.AUDIO.getValue();
        } else if (DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter)) {
            value = SupportLiveMode.SCREEN_RECORD.getValue();
        } else if (DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
            value = SupportLiveMode.MEDIA.getValue();
        } else {
            value = SupportLiveMode.UNKNOWN.getValue();
        }
        C1462370o36 c1462370o36 = new C1462370o36(dataCenter, iIntValue, zLIZ, zLIZ2, iLIZIZ, zLIZ3, zLJJIJL, z, currentScene, value);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        for (Object obj : dataList) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.api.model.IInteractEntranceCommonValue");
            arrayList.add(obj);
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(arrayList), new ALambdaS503S0200000_30((C1860307Ag) this, (C1860307Ag<InterfaceC1462390o38>) c1462370o36, (C1462370o36) 54)), new ALambdaS503S0200000_30((C1860307Ag) this, (C1860307Ag<InterfaceC1462390o38>) c1462370o36, (C1462370o36) 55)));
    }
}
