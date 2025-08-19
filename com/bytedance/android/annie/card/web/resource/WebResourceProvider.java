package com.bytedance.android.annie.card.web.resource;

import X.AbstractC1534390pvG;
import X.C1538010q16;
import X.InterfaceC1537990q14;
import X.InterfaceC1538000q15;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebResourceProvider implements InterfaceC1538000q15 {
    public static final boolean f;
    public static final Lazy<Boolean> g;
    public static final List<String> h;
    public static final Set<String> i;
    public static final Lazy<Collection<String>> j;
    public final C1538010q16 a;
    public volatile boolean b;
    public final ConcurrentHashMap<String, AbstractC1534390pvG> c;
    public InterfaceC1537990q14 d;
    public String e;

    @Override // X.InterfaceC1538000q15
    public final ConcurrentHashMap<String, AbstractC1534390pvG> LIZ() {
        return this.c;
    }

    static {
        Boolean boolLIZ = AnnieConfigSettingKeys.DISABLE_WEB_VIEW_RETRY_RESOURCE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "DISABLE_WEB_VIEW_RETRY_RESOURCE.value");
        f = boolLIZ.booleanValue();
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(25));
        h = CollectionsKt__CollectionsKt.mutableListOf(".js", ".html", ".css");
        i = SetsKt__SetsKt.setOf((Object[]) new String[]{".js", ".html", ".css", ".json", ".ico", ".jpeg", ".webp", ".jpg", ".png", ".gif", ".wott", ".svg", ".ttf"});
        j = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(24));
    }

    public WebResourceProvider(C1538010q16 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new ConcurrentHashMap<>();
    }
}
