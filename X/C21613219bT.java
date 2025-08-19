package X;

import android.view.View;
import com.bytedance.android.uicomponent.FlavorUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.19bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21613219bT implements InterfaceC1350650l8u {
    @Override // X.InterfaceC1350650l8u
    public boolean interceptClick(View view) {
        return false;
    }

    @Override // X.InterfaceC1350650l8u
    public boolean interceptLongClick(View view) {
        return false;
    }

    @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
    public Map<String, Integer> providePriorityInfo() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
    public Map<String, String> providePrioritySceneInfo() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1350650l8u
    public void onClick() {
        if (!FlavorUtils.Companion.isDylite()) {
            return;
        }
        C1GPY c1gpy = C1GPY.LIZIZ;
        throw null;
    }
}
