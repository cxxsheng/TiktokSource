package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.Deprecated;

/* renamed from: X.1BTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2209661BTl {
    Fragment F3(String str);

    void GW(String str, TabRouteConfig tabRouteConfig);

    void IV0(FragmentTabHost fragmentTabHost);

    void Ii1(Bundle bundle, String str);

    @Deprecated(message = "use ITabChangeManager.change(String, TabRouteConfig) instead")
    void Sa0(Bundle bundle, String str, boolean z);

    void Wh(InterfaceC2209471BSs interfaceC2209471BSs);

    Fragment cQ0(String str);

    Fragment getCurFragment();

    Bundle kc();

    void lR0(Bundle bundle);

    void onDestroyView();

    void pV0(Bundle bundle, String str);

    String sc();

    void vh0(Bundle bundle);

    void x7(InterfaceC2209471BSs interfaceC2209471BSs);

    boolean xO();
}
