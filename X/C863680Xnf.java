package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863680Xnf extends AbstractC863090Xmi {
    public static final String[] e = {"custom_tag", "paid_tag", "cover_tag"};
    public final String a;
    public final C888880YnD b;
    public final C850700XIr c;
    public final C850690XIq d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C863680Xnf(String type, C888880YnD c888880YnD, C850700XIr c850700XIr, C850690XIq c850690XIq) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.b = c888880YnD;
        this.c = c850700XIr;
        this.d = c850690XIq;
    }
}
