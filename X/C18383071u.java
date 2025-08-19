package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18383071u extends AbstractC1943307ca {
    @Override // X.AbstractC1943307ca, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1943307ca
    public final Map<String, String> Ig() {
        String str;
        Episode episodeLIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("is_replay", ProfileManager.VERSION);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (str = episodeLIZ.attachRoomIdStr) == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("room_id", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1943307ca
    public final InterfaceC1702406ep<InterfaceC1607800rpf> Jg(DataCenter dataCenter) {
        InterfaceC1702406ep interfaceC1702406epSl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null) {
            interfaceC1702406epSl1 = replayDataContextLIZIZ.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep)) {
            return null;
        }
        return interfaceC1702406epSl1;
    }

    @Override // X.AbstractC1943307ca
    public final WRDSManager Kg(DataCenter dataCenter) {
        WRDSManager wRDSManager;
        InterfaceC1702506eq interfaceC1702506eq;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) replayDataContextLIZIZ.f6399m.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[11])) != null) {
            wRDSManager = (WRDSManager) interfaceC1702506eq.getValue();
        } else {
            wRDSManager = null;
        }
        if (!(wRDSManager instanceof WRDSManager)) {
            return null;
        }
        return wRDSManager;
    }

    @Override // X.AbstractC1943307ca
    public final void Lg(String name, String eventType, Map map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null) {
            interfaceC1894107NgLJFF.LIZIZ(this.dataCenter, name, map, new Object[0]);
        }
    }
}
