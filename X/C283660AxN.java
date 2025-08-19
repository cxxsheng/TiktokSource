package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283660AxN implements InterfaceC1645760sot, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1645760sot
    public final void H21(String label, Map map) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(map, "map");
        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).logEvent(true, "live_ad", label, map);
    }
}
