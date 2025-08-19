package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0VJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799940VJl implements InterfaceC799920VJj, C0V2S {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final DIContainer a;
    public final C0V2Y b = new C0V2Y(this);

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C799940VJl.class, "hostEnvDependCollection", "getHostEnvDependCollection()Lcom/ss/android/ugc/aweme/account/saas/depend/IHostDependCollection;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public C799940VJl(DIContainer dIContainer) {
        this.a = dIContainer;
    }

    @Override // X.InterfaceC799920VJj
    public final boolean LJ(Map<String, String> params) {
        Boolean bool;
        InterfaceC799950VJm routerDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        C02GI c02gi = new C02GI("https://aweme.snssdk.com/ucenter_web/app/douyin/fe-account-flow/main-account-delete");
        for (Map.Entry entry : ((HashMap) params).entrySet()) {
            c02gi.LIZ((String) entry.getKey(), (String) entry.getValue());
        }
        C0VP9 c0vp9 = (C0VP9) this.b.getValue(this, c[0]);
        if (c0vp9 != null && (routerDepend = c0vp9.getRouterDepend()) != null) {
            String strLIZIZ = c02gi.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "build(...)");
            routerDepend.LIZIZ(strLIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("should_full_screen", ProfileManager.VERSION), TuplesKt.to("bdhm_bid", "ucenter_web"), TuplesKt.to("bdhm_pid", "account_delete"), TuplesKt.to("loader_name", "forest"), TuplesKt.to("enable_preload", "main")));
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }
}
