package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import java.nio.charset.Charset;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315200kDj {
    public static String LIZ = "";

    @JvmStatic
    public static final void LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        if (str == null) {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_teen_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeUtils", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeUtils", "mobOpenTeenMode", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final String LIZ(String normalCode) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(normalCode, "normalCode");
        try {
            if (TextUtils.isEmpty(normalCode)) {
                return "";
            }
            int i = Integer.parseInt(normalCode);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = ((i * i) + "dmt").getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2++) {
                bytes[i2] = (byte) (bytes[i2] ^ 5);
            }
            String hexString = DigestUtils.toHexString(bytes, 0, bytes.length);
            Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
            return hexString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TeenageModeUtils", "enc1wxo", "java/lang/Exception", ProfileManager.VERSION);
            return normalCode;
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_login", Boolean.valueOf(AccountProxyService.userService().isLogin()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeUtils", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeUtils", "mobEnterTeenIntroPage", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", z);
        jSONObject.put("screenTime", i);
        EventCenter.enqueueEvent(new Event("timeLockStatus", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
