package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19805412Uf {
    public static String LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScreenshotShareHelper_<clinit>__handler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(Bundle bundle, String str, String str2) {
        IExternalMiscService miscService;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (miscService = iIMServiceCreateIIMServicebyMonsterPlugin.getMiscService()) != null) {
            HashMap map = new HashMap(3);
            map.put("_param_for_special", bundle.getString("_param_for_special", "hamlet"));
            map.put("mp_id", bundle.getString("mp_id", ""));
            String string = bundle.getString("mp_name", "");
            map.put("mp_name", string);
            String string2 = bundle.getString("anchor_scene_name", "system_screenshot");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = bundle.getString("key_anchor_type", "2");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = bundle.getString("mp_icon", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Intrinsics.checkNotNull(string);
            String string5 = bundle.getString("from_schema", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            miscService.storageScreenshotInfo(new C1738700vEn(str, str2, string2, string3, string4, string, string5, bundle.getString("name_prefix", ""), map));
            return;
        }
        LogUtil.LIZIZ("ScreenshotShareHelper", "cacheShareScreenshotContent failed, service is null");
        WorldTechMonitor.monitorException("screenshot", "cacheShareScreenshotContent failed, service is null");
    }
}
