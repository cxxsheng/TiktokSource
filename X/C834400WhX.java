package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834400WhX extends AbstractC834380WhV {
    public final List<String> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C834400WhX(JSONObject data) {
        Object objCreateFailure;
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JSONArray jSONArrayOptJSONArray = data.optJSONArray(Constants.EXTRA_KEY_TOPICS);
            if (jSONArrayOptJSONArray != null) {
                objCreateFailure = IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.for.voi1.mes.WarmupTopicMessage", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        List<String> list = (List) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LIZIZ = list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }
}
