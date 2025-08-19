package X;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0HNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444150HNa implements InterfaceC444160HNb<JSONObject> {
    public final /* synthetic */ Ref.ObjectRef<String> LIZ;
    public final /* synthetic */ Ref.ObjectRef<String> LIZIZ;
    public final /* synthetic */ CountDownLatch LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    @Override // X.InterfaceC444160HNb
    public final void onResult(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            this.LIZ.element = jSONObject2.optString("content-type");
            this.LIZIZ.element = jSONObject2.optString("content-length");
        }
        this.LIZJ.countDown();
    }

    public C444150HNa(CountDownLatch countDownLatch, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        this.LIZ = objectRef;
        this.LIZIZ = objectRef2;
        this.LIZJ = countDownLatch;
    }
}
