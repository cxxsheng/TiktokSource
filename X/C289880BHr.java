package X;

import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289880BHr {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String currentUserIdStr;
        String string;
        Object objCreateFailure;
        String string2;
        JsonElement jsonElement;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        if (C289890BHs.LIZ.getValue().booleanValue()) {
            string = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "js_kv_methods_20191113", 0).getString("none_vip_switch_checked", "");
        } else {
            string = (String) C289870BHq.LIZIZ(new C289860BHp("js_kv_methods_20191113", "none_vip_switch_checked", ""));
        }
        try {
            objCreateFailure = JsonUtil.parseObject(string);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.pre2.vip.pri28", "isvipprilivop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject == null || (jsonElement = jsonObject.get(currentUserIdStr)) == null || (string2 = jsonElement.toString()) == null) {
            string2 = ProfileManager.VERSION;
        }
        return Intrinsics.areEqual(string2, ProfileManager.VERSION);
    }
}
