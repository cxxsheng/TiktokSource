package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.prefetch.sdk.PrefetchInterceptor;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016680cSF {
    public static final RenamedLruCache<String, C1016670cSE> LIZ = new RenamedLruCache<>(20);
    public static final RenamedLruCache<String, Boolean> LIZIZ = new RenamedLruCache<>(20);
    public static final WeakHashMap<Object, C1016690cSG> LIZJ = new WeakHashMap<>();

    public static C1016710cSI LIZ(String baseUrl, boolean z) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).addInterceptor(new PrefetchInterceptor(z));
        Intrinsics.checkNotNull(iBuilderAddInterceptor);
        return new C1016710cSI(iBuilderAddInterceptor, z);
    }
}
