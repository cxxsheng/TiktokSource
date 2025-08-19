package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626880sKR implements InterfaceC1643160skh, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643160skh
    public final void trackPlayInfoForSlardar(String slardarKey, String slardarInfo) {
        Intrinsics.checkNotNullParameter(slardarKey, "slardarKey");
        Intrinsics.checkNotNullParameter(slardarInfo, "slardarInfo");
        HashMap map = new HashMap();
        map.put(slardarKey, slardarInfo);
        C303290Bnw.LIZ(map);
    }
}
