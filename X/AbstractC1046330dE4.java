package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1046330dE4<Item, Response> extends AbstractC1023460cdB<Item, Response> {
    public final C1046320dE3 a = new C1046320dE3();

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1046320dE3 c1046320dE3 = this.a;
        c1046320dE3.LIZ.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1046320dE3.LIZIZ = jCurrentTimeMillis;
        c1046320dE3.LIZ.put("TimeStamp", String.valueOf(jCurrentTimeMillis));
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }
}
