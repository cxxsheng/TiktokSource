package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07Je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883507Je {
    public static final Boolean LIZ = VSSettingKeys.LIVE_ROOM_LINK_LIVE_SUPPORT_UGC.getValue();

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        if (dataCenter == null || !C1883907Ji.LIZIZ(C1883907Ji.LJ(dataCenter)) || DataCenterExtensionsKt.LIZJ(dataCenter) || AnonymousClass0701.LIZLLL().LJIJ(dataCenter)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        MultiCameraLinkedRoomContext multiCameraLinkedRoomContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        if (dataCenter == null || !LIZJ(dataCenter)) {
            return false;
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(dataCenter);
        if (!(interfaceC1784806s7LIZ instanceof MultiCameraLinkedRoomContext) || (multiCameraLinkedRoomContext = (MultiCameraLinkedRoomContext) interfaceC1784806s7LIZ) == null || (interfaceC1162204ZtCl1 = multiCameraLinkedRoomContext.cl1()) == null || interfaceC1162204ZtCl1.getValue().intValue() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(com.bytedance.ies.sdk.widgets.DataCenter r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = X.C1883907Ji.LJ(r5)
            if (r1 == 0) goto L52
            boolean r0 = X.C1883907Ji.LIZLLL(r1)
            if (r0 == 0) goto L52
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = X.C1883907Ji.LIZ(r1)
            r3 = 1
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo r0 = r0.vsLinkedRoomInfo
            if (r0 == 0) goto L56
            java.util.List r0 = r0.getRooms()
            if (r0 == 0) goto L56
            java.util.Iterator r2 = r0.iterator()
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode) r0
            int r0 = r0.getSource()
            if (r0 != r3) goto L29
            if (r1 == 0) goto L56
            java.lang.String r2 = "game_match_co_streaming"
        L40:
            boolean r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZLLL(r5, r3)
            if (r0 == 0) goto L53
            java.lang.String r1 = "portrait"
        L48:
            java.lang.String r0 = "vs_screen_type"
            r4.put(r0, r1)
            java.lang.String r0 = "vs_episode_stage"
            r4.put(r0, r2)
        L52:
            return r4
        L53:
            java.lang.String r1 = "landscape"
            goto L48
        L56:
            java.lang.String r2 = "co_streaming"
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1883507Je.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):java.util.Map");
    }

    @JvmStatic
    public static final int LIZIZ(DataCenter dataCenter) {
        boolean z;
        boolean zBooleanValue;
        Boolean value;
        Boolean value2;
        boolean zBooleanValue2 = false;
        if (dataCenter == null || !LIZJ(dataCenter)) {
            return 0;
        }
        IBaseStreamUrl streamUrl = C1883907Ji.LJ(dataCenter).getStreamUrl();
        if (streamUrl != null && streamUrl.getStreamOrientation() == 2) {
            z = true;
        } else {
            z = false;
        }
        NextLiveData<Boolean> nextLiveDataLIZJ = AnonymousClass0701.LJJIFFI().LIZJ();
        if (nextLiveDataLIZJ != null && (value2 = nextLiveDataLIZJ.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        MutableLiveData<Boolean> mutableLiveDataLJFF = AnonymousClass0701.LJJIFFI().LJFF();
        if (mutableLiveDataLJFF != null && (value = mutableLiveDataLJFF.getValue()) != null) {
            zBooleanValue2 = value.booleanValue();
        }
        boolean zLIZIZ = AnonymousClass0701.LJJIFFI().LIZIZ(dataCenter);
        if (z && !zBooleanValue && !zBooleanValue2 && !zLIZIZ) {
            return 1;
        }
        return 2;
    }
}
