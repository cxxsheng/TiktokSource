package X;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C795902x0 {
    public static final /* synthetic */ C795902x0 LIZ = new C795902x0();
    public static final List<IItemClickInterceptor> LIZIZ;

    static {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_privacy_permissionpanel_items_interceptor_IItemClickInterceptor = MonsterSingleTon.com_ss_android_ugc_aweme_privacy_permissionpanel_items_interceptor_IItemClickInterceptor(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_privacy_permissionpanel_items_interceptor_IItemClickInterceptor, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_privacy_permissionpanel_items_interceptor_IItemClickInterceptor) {
            if (((IItemClickInterceptor) obj).getPriority() > 0) {
                arrayList.add(obj);
            }
        }
        LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(30)));
    }
}
