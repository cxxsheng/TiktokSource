package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.Deprecated;

/* renamed from: X.0tcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1676770tcu extends IAbility {
    @Deprecated(message = "use IHomePageRouteAbility.landTo() instead")
    void Mw0(int i, TabRouteConfig tabRouteConfig);

    void Px();

    Fragment SY0();

    void g6();

    Aweme getCurrentAweme();

    int hw0();

    boolean isViewValid();

    boolean tb1();
}
