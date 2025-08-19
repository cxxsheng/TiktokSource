package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0zqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915730zqK {
    public static C1915750zqM LIZIZ(JsonObject jsonObject, String str) {
        JsonElement jsonElement;
        Object objCreateFailure;
        Integer intOrNull;
        Object objCreateFailure2;
        if (jsonObject == null) {
            return null;
        }
        MatchResult matchResultMatchEntire = C1915660zqD.LIZ.matchEntire(str);
        if (matchResultMatchEntire != null) {
            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(matchResultMatchEntire.getGroupValues(), 1);
            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(matchResultMatchEntire.getGroupValues(), 2);
            if (str3 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
            } else {
                intOrNull = null;
            }
            if (str2 != null && str2.length() != 0 && intOrNull != null) {
                try {
                    JsonElement jsonElement2 = jsonObject.get(str2);
                    if (jsonElement2 != null) {
                        objCreateFailure2 = jsonElement2.getAsJsonArray();
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.def22", "gitfjobbcon", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                JsonArray jsonArray = (JsonArray) objCreateFailure2;
                if (jsonArray != null && jsonArray.size() > intOrNull.intValue()) {
                    jsonElement = jsonArray.get(intOrNull.intValue());
                }
            }
            return null;
        }
        jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            return new C1915750zqM(null, (JsonObject) jsonElement, 1);
        }
        try {
            objCreateFailure = jsonElement.getAsString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.plu.def22", "gitfjobbcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str4 = (String) objCreateFailure;
        if (str4 == null || str4.length() == 0) {
            return null;
        }
        return new C1915750zqM(str4, null, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e A[EDGE_INSN: B:54:0x009e->B:24:0x009e BREAK  A[LOOP:1: B:6:0x003e->B:55:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[LOOP:1: B:6:0x003e->B:55:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(com.bytedance.ies.ugc.aweme.dito.data.DitoPage r15, java.util.List r16) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1915730zqK.LIZ(com.bytedance.ies.ugc.aweme.dito.data.DitoPage, java.util.List):java.util.List");
    }
}
