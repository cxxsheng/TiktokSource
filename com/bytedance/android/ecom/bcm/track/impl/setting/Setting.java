package com.bytedance.android.ecom.bcm.track.impl.setting;

import X.C2303371Ez6;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.ecom.bcm.track.api.TrackHostDependManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Setting {
    public static C2303371Ez6 LIZ = new C2303371Ez6();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(223));

    public static void LIZ() {
        String setting;
        TrackHostDependManager trackHostDependManager = TrackHostDependManager.LIZLLL;
        trackHostDependManager.getClass();
        ISettingDepend iSettingDepend = (ISettingDepend) TrackHostDependManager.LIZIZ.getValue(trackHostDependManager, TrackHostDependManager.LIZ[0]);
        if (iSettingDepend != null && (setting = iSettingDepend.getSetting()) != null) {
            try {
                Object objFromJson = ((Gson) LIZIZ.getValue()).fromJson(setting, C2303371Ez6.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(settingStr…SettingModel::class.java)");
                LIZ = (C2303371Ez6) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.set.Setting", "parseSync", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
