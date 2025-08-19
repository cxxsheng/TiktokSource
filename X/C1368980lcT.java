package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.filter.repository.internal.filterbox.DefaultFilterBoxRepository;
import com.ss.android.ugc.aweme.filter.repository.internal.filterbox.EffectPlatformFilterBoxDataSource;
import com.ss.android.ugc.aweme.filter.repository.internal.filterbox.FilterBoxApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368980lcT implements C0R7P {
    public final InterfaceC1368210lbE LIZ;
    public final Supplier<FilterBoxApi> LIZIZ;
    public final Supplier<C0GDR> LIZJ;
    public final C1370010le8 LIZLLL;

    @Override // X.C0R7P
    public final DefaultFilterBoxRepository create() {
        return new DefaultFilterBoxRepository(new EffectPlatformFilterBoxDataSource(LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 349)), this.LIZLLL, this.LIZJ), this.LIZ);
    }

    public C1368980lcT(InterfaceC1368210lbE filterRepository, C1368660lbx effectPlatform, C1370010le8 effectParams) {
        Supplier filterBoxApiProvider = new Supplier() { // from class: X.0ldc
            @Override // com.google.common.base.Supplier
            public final Object get() {
                String itemName = EffectPlatformFactory.LIZ().getHosts().get(0).getItemName();
                Intrinsics.checkNotNull(itemName);
                if (!StringsKt__StringsKt.endsWith$default((CharSequence) itemName, '/', false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(itemName);
                    sb.append('/');
                    itemName = StringBuilderCache.release(sb);
                }
                Intrinsics.checkNotNull(itemName);
                return CreativeNetworkFactory.LIZ(itemName, FilterBoxApi.class, 1002, null);
            }
        };
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        Intrinsics.checkNotNullParameter(filterBoxApiProvider, "filterBoxApiProvider");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        this.LIZ = filterRepository;
        this.LIZIZ = filterBoxApiProvider;
        this.LIZJ = effectPlatform;
        this.LIZLLL = effectParams;
    }
}
