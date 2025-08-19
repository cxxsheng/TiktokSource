package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20900216jl {
    public static final IBattleConfigSetting LIZ(ILinkerReplyContent iLinkerReplyContent) {
        try {
            String battleConfigSettingStr = iLinkerReplyContent.getBattleConfigSettingStr();
            if (battleConfigSettingStr != null && battleConfigSettingStr.length() > 0) {
                return (IBattleConfigSetting) Json.getGson().fromJson(battleConfigSettingStr, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleConfigSetting.class)));
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.ili5", "gbat1conset", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
