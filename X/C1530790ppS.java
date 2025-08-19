package X;

import com.bytedance.forest.model.Response;

/* renamed from: X.0ppS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530790ppS extends C1530770ppQ {
    @Override // X.C1530770ppQ, java.io.InputStream
    public final int available() {
        return Math.max(super.available(), 2);
    }

    public C1530790ppS(AbstractC1530860ppZ abstractC1530860ppZ, Response response) {
        super(abstractC1530860ppZ, response);
    }
}
