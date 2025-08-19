package X;

import Y.AObjectS67S1200000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20972216vN {
    public static final JSONObject LIZJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String json = GsonProtectorUtils.toJson(Json.getGson(), obj);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        return new JSONObject(json);
    }

    public static final int LJFF(Integer num) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 0) {
                    return 3;
                }
                return 0;
            }
            return num.intValue();
        }
        return 0;
    }

    public static final JSONObject LIZLLL(Map<String, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), new C20972416vP(entry.getValue()));
        }
        return jSONObject;
    }

    public static final String LJ(FlexModel<?> flexModel) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(flexModel, "<this>");
        try {
            objCreateFailure = Json.getGson().toJson(flexModel);
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "gson.toJson(obj)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.dy.dyn42", "tjstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZ(int r9, X.InterfaceC20972316vO r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20972216vN.LIZ(int, X.16vO):org.json.JSONObject");
    }

    public static final MediatorLiveData LIZIZ(LiveData liveData, String tag, FormatType formatMap) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(formatMap, "formatMap");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new C17GZ(new AObjectS67S1200000_43(formatMap, tag, mediatorLiveData, 7)));
        return mediatorLiveData;
    }
}
