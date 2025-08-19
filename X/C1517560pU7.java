package X;

import io.reactivex.subjects.MaybeSubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517560pU7 extends AbstractC1517550pU6 {
    public final void LIZLLL(String methodName, String callbackId) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        C1537200pzn c1537200pzn = this.LIZ;
        if (c1537200pzn != null) {
            c1537200pzn.LJFF(callbackId, methodName);
        }
        ConcurrentHashMap<String, MaybeSubject<JSONObject>> concurrentHashMap = this.LIZIZ;
        MaybeSubject<JSONObject> maybeSubjectCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeSubjectCreate, "create()");
        concurrentHashMap.put(callbackId, maybeSubjectCreate);
    }

    public final void LIZJ(String methodName, String callbackId, JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        C1537200pzn c1537200pzn = this.LIZ;
        if (c1537200pzn != null) {
            c1537200pzn.LJ(callbackId, methodName);
        }
        LIZ(callbackId).onSuccess(AbstractC1517550pU6.LIZIZ(callbackId, result));
    }
}
