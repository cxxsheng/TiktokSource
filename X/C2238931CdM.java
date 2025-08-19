package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.GetVisualEventTrackingSettingsMethod;
import com.bytedance.ttnet.utils.RetrofitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238931CdM {
    public static final /* synthetic */ C2238931CdM LIZ = new C2238931CdM();
    public static final GetVisualEventTrackingSettingsMethod.VirtualEventSettingsApi LIZIZ;

    static {
        Object objCreateSsService = RetrofitUtils.createSsService("https://logview.zijieapi.com", GetVisualEventTrackingSettingsMethod.VirtualEventSettingsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreateSsService, "createSsService(...)");
        LIZIZ = (GetVisualEventTrackingSettingsMethod.VirtualEventSettingsApi) objCreateSsService;
    }
}
