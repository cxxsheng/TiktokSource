package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0fq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1146810fq8 extends IAbility {
    @Deprecated(message = "use landTo(TabRouteConfig, lifecycleOwner, callback) instead")
    void PR(Bundle bundle, LifecycleOwner lifecycleOwner, Function1<? super String, Unit> function1);

    String ba0(HomePageTouteBundleKey homePageTouteBundleKey);

    Bundle getRouteParams();

    boolean yk0();

    @Deprecated(message = "use landTo(TabRouteConfig, lifecycleOwner, callback) instead")
    void z81(Bundle bundle, LifecycleOwner lifecycleOwner);
}
