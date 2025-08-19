package X;

import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.service.PlayerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.06hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1720606hl implements C06Z7 {
    public final Map<Integer, IPlayerProgressService> a = new LinkedHashMap();

    @Override // X.C06Z7
    public final void LLJJJJJIL(DataCenter dataCenter) {
        int iHashCode;
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        this.a.remove(Integer.valueOf(iHashCode));
    }

    @Override // X.C06Z7
    public final IPlayerProgressService LLILL(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        IPlayerProgressService iPlayerProgressService = (IPlayerProgressService) ((LinkedHashMap) this.a).get(Integer.valueOf(dataCenter.hashCode()));
        if (iPlayerProgressService == null) {
            PlayerProgressService playerProgressService = new PlayerProgressService();
            this.a.put(Integer.valueOf(dataCenter.hashCode()), playerProgressService);
            return playerProgressService;
        }
        return iPlayerProgressService;
    }
}
