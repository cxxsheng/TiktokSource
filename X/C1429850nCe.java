package X;

import android.util.Pair;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429850nCe extends AbstractC1429860nCf {
    public final C1429870nCg LIZIZ;
    public final InterfaceC1429910nCk LIZJ;
    public final CallContext LIZLLL;

    public static C1429890nCi LIZLLL(AnnieResponse annieResponse) {
        C1429890nCi c1429890nCi = new C1429890nCi();
        annieResponse.getClientCode();
        c1429890nCi.LIZ = annieResponse.getStatusCode();
        c1429890nCi.LIZIZ = annieResponse.getHeaders();
        c1429890nCi.LIZJ = annieResponse.getBody();
        annieResponse.getReason();
        return c1429890nCi;
    }

    public static String LIZIZ(JsonElement jsonElement) {
        Object objCreateFailure;
        if (jsonElement == null) {
            return "";
        }
        try {
            objCreateFailure = jsonElement.getAsString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.req24", "gstrd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            GsonUtil.LIZ.getClass();
            return GsonUtil.LIZIZ(jsonElement);
        }
        return str;
    }

    public static List LIZJ(JsonObject jsonObject) {
        String asString;
        if (jsonObject != null) {
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet()");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                    asString = "";
                }
                arrayList.add(new Pair(key, asString));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1429850nCe(C1429870nCg params, C1429880nCh callback, CallContext context) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = params;
        this.LIZJ = callback;
        this.LIZLLL = context;
    }
}
