package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15X5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15X5 {
    public static final C15X5 LIZ = new C15X5();

    public static boolean LIZIZ(C20577015Wz c20577015Wz) {
        if (c20577015Wz != null && c20577015Wz.LJ() == PoiMediaStyle.POI_MEDIA_STYLE_PHOTOS.getStyle()) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ALog.e("PoiPlayer", "parse trackData error", error);
        C1002310c54.LIZJ("poi_player_err", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error", error.getMessage()), TuplesKt.to(PushMessageHelper.ERROR_TYPE, "data")));
    }

    public static void LIZ(JsonObject jsonObject, Map destination, Function1 function1) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (jsonObject == null) {
            return;
        }
        try {
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonElement jsonElement = jsonObject.get(str);
                C15X5 c15x5 = LIZ;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(jsonElement);
                LIZJ(c15x5, str, jsonElement, destination);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.poi49", "atma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && function1 != null) {
            function1.invoke(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(C15X5 c15x5, String str, JsonElement jsonElement, Map map) {
        Object objCreateFailure;
        c15x5.getClass();
        try {
            if (jsonElement instanceof JsonObject) {
                LIZ((JsonObject) jsonElement, map, null);
            } else if (jsonElement instanceof JsonArray) {
                for (JsonElement jsonElement2 : (Iterable) jsonElement) {
                    Intrinsics.checkNotNull(jsonElement2);
                    LIZJ(c15x5, str, jsonElement2, map);
                }
            } else if (jsonElement instanceof JsonPrimitive) {
                map.put(str, ((JsonPrimitive) jsonElement).getAsString());
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.poi49", "pael", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
