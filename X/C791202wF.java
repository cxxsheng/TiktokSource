package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C791202wF {
    public static final /* synthetic */ C791202wF LIZ = new C791202wF();
    public static final List<IPermissionItemFilter> LIZIZ;

    static {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_privacy_permissionpanel_filter_IPermissionItemFilter = MonsterSingleTon.com_ss_android_ugc_aweme_privacy_permissionpanel_filter_IPermissionItemFilter(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_privacy_permissionpanel_filter_IPermissionItemFilter, "getServices(...)");
        LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) setCom_ss_android_ugc_aweme_privacy_permissionpanel_filter_IPermissionItemFilter);
    }
}
