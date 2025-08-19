package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.performance.ISearchDoFrameService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Z9N, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9N {
    public static final /* synthetic */ C0Z9N LIZ = new C0Z9N();

    @JvmStatic
    public static ISearchDoFrameService LIZ() {
        return (ISearchDoFrameService) ServiceManagerExt.getOrNull(ISearchDoFrameService.class);
    }
}
