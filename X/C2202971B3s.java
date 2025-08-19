package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202971B3s {
    public static final /* synthetic */ C2202971B3s LIZ = new C2202971B3s();

    @JvmStatic
    public static IAwemeJingxuanService LIZ() {
        Object service = ServiceManager.get().getService(IAwemeJingxuanService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return (IAwemeJingxuanService) service;
    }
}
