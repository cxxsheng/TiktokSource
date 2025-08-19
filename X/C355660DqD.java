package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.AppInfos;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0DqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355660DqD {
    public static final int LIZ = C337620D5h.LJIILJJIL(ECAppInfoService.INSTANCE.getAppId(), 1128);

    @JvmStatic
    public static final String LIZIZ() {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            return iAdapterService.getWebcastAppId();
        }
        return null;
    }

    public static int LIZ() {
        C356470DrW c356470DrW = AppInfos.Companion;
        int i = LIZ;
        c356470DrW.getClass();
        for (AppInfos appInfos : AppInfos.values()) {
            if (appInfos.getAid() == i) {
                return appInfos.getBType();
            }
        }
        return 2;
    }
}
