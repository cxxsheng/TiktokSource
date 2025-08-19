package X;

import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.android.btm.api.tool.ISettingHandler;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303011EyW implements ISettingHandler {
    @Override // com.bytedance.android.btm.api.tool.ISettingHandler
    public final String query() {
        try {
            BtmSetting.LIZLLL.getClass();
            Gson gsonLIZ = BtmSetting.LIZ();
            BcmConfig.LIZ();
            String json = gsonLIZ.toJson(BcmConfig.LIZ);
            Intrinsics.checkExpressionValueIsNotNull(json, "BtmSetting.gson.toJson(model)");
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bc.im.con1.BcmConfig$initDebugAbility$1", "q", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.bytedance.android.btm.api.tool.ISettingHandler
    public final void mock(String str) {
        BcmConfig.LIZ();
        C2303021EyX c2303021EyX = BcmConfig.LIZ;
        try {
            BtmSetting.LIZLLL.getClass();
            Object objFromJson = BtmSetting.LIZ().fromJson(str, C2303021EyX.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "BtmSetting.gson.fromJson…mConfigModel::class.java)");
            c2303021EyX = (C2303021EyX) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bc.im.con1.BcmConfig$initDebugAbility$1", "moc", "java/lang/Exception", ProfileManager.VERSION);
        }
        BcmConfig.LIZ = c2303021EyX;
    }
}
