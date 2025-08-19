package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0B6L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B6L implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ JSONObject b;

    public C0B6L(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.a;
        if (str != null && str.length() != 0 && this.b != null) {
            HashMap<String, BehaviorSubject<JSONObject>> map = C0BE4.LIZJ;
            BehaviorSubject<JSONObject> behaviorSubjectCreate = map.get(this.a);
            if (behaviorSubjectCreate == null) {
                behaviorSubjectCreate = BehaviorSubject.create();
                map.put(this.a, behaviorSubjectCreate);
            }
            behaviorSubjectCreate.onNext(this.b);
        }
    }
}
