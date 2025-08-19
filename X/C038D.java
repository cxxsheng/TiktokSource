package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038D {
    public static final /* synthetic */ C038D LIZ = new C038D();
    public static final List<LegoTaskProvider> LIZIZ;

    static {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_discover_extensions_LegoTaskProvider = MonsterSingleTon.com_ss_android_ugc_aweme_discover_extensions_LegoTaskProvider(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_discover_extensions_LegoTaskProvider, "ServiceManager.get().getServices(T::class.java)");
        LIZIZ = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_discover_extensions_LegoTaskProvider);
    }
}
