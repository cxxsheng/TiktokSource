package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.constants.CommonConstants;
import com.ss.android.mannor.api.ugen.MannorUgenResRequestApi;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorSettings;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.settings.MannorLynxRawDataKeyPathConfig;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190A, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190A {
    @JvmStatic
    public static final void LIZ() {
        Object objCreateFailure;
        boolean asBoolean;
        JsonPrimitive asJsonPrimitive;
        C21505118z8 c21505118z8 = C21505118z8.LIZ;
        C190C c190c = new C190C();
        c190c.LIZ.LJFF = new C0G91() { // from class: X.0G93
            @Override // X.C0G91
            public final Object LIZ(C0G94 c0g94, String str, Continuation continuation) {
                if (Intrinsics.areEqual(c0g94, C0G94.LIZ)) {
                    return ((MannorUgenResRequestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(MannorUgenResRequestApi.class)).get(str, continuation);
                }
                return null;
            }
        };
        c190c.LIZ.LJI = new InterfaceC21505018z7() { // from class: X.13F7
            @Override // X.InterfaceC21505018z7
            public final boolean isEnable() {
                Object objCreateFailure2;
                boolean asBoolean2;
                JsonPrimitive asJsonPrimitive2;
                Lazy lazy = MannorSettings.LIZ;
                try {
                    JsonObject jsonObject = (JsonObject) MannorSettings.LIZ.getValue();
                    if (jsonObject != null && jsonObject.has("is_need_alog") && (asJsonPrimitive2 = jsonObject.getAsJsonPrimitive("is_need_alog")) != null) {
                        asBoolean2 = asJsonPrimitive2.getAsBoolean();
                    } else {
                        asBoolean2 = false;
                    }
                    objCreateFailure2 = Boolean.valueOf(asBoolean2);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com42.man12", "isneeal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                    objCreateFailure2 = Boolean.FALSE;
                }
                return ((Boolean) objCreateFailure2).booleanValue();
            }

            @Override // X.InterfaceC21505018z7
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                AdALogHelper.LJIIJJI("Spider_Mannor_SDK_Warn", msg);
            }

            @Override // X.InterfaceC21505018z7
            public final void error(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                AdALogHelper.LIZJ(tag, msg);
            }

            @Override // X.InterfaceC21505018z7
            public final void info(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                AdALogHelper.LJIIIIZZ(tag, msg);
            }
        };
        c190c.LIZ.LIZIZ = new InterfaceC21502718yk() { // from class: X.0qr6
            @Override // X.InterfaceC21502718yk
            public final void sendLogV3(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorInitUtils", "com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorInitUtils$initMannor$3", "sendLogV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }

            @Override // X.InterfaceC21502718yk
            public final void track(String trackLabel, List list, Long l, String str) {
                Intrinsics.checkNotNullParameter(this, "this");
                Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
            }

            @Override // X.InterfaceC21502718yk
            public final void LIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject, JSONObject jSONObject2) {
                Map<String, Object> mapLIZJ;
                Map<String, Object> mapLIZJ2;
                if (str2 != null && str2.length() != 0 && str != null && str.length() != 0 && str5 != null && str5.length() != 0) {
                    C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(str2, str, str5, str6, str7, str3);
                    if (str4 != null && str4.length() != 0) {
                        c19818112ZcLIZ.LIZLLL(str4, "refer");
                    }
                    if (jSONObject2 != null && (mapLIZJ2 = C415601cl.LIZJ(jSONObject2)) != null && !mapLIZJ2.isEmpty()) {
                        c19818112ZcLIZ.LJ(mapLIZJ2);
                    }
                    if (jSONObject != null && (mapLIZJ = C415601cl.LIZJ(jSONObject)) != null && !mapLIZJ.isEmpty()) {
                        c19818112ZcLIZ.LIZIZ(mapLIZJ);
                    }
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        };
        AnonymousClass1905 anonymousClass1905 = new AnonymousClass1905();
        Lazy lazy = MannorSettings.LIZ;
        try {
            JsonObject jsonObject = (JsonObject) MannorSettings.LIZ.getValue();
            if (jsonObject != null && jsonObject.has("is_need_performance_log") && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("is_need_performance_log")) != null) {
                asBoolean = asJsonPrimitive.getAsBoolean();
            } else {
                asBoolean = false;
            }
            objCreateFailure = Boolean.valueOf(asBoolean);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com42.man12", "isneeperl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        anonymousClass1905.LIZ = ((Boolean) objCreateFailure).booleanValue();
        anonymousClass1905.LIZIZ = MannorLynxRawDataKeyPathConfig.LIZ();
        C190B c190b = c190c.LIZ;
        c190b.LJII = anonymousClass1905;
        c21505118z8.LIZLLL(c190b);
    }
}
