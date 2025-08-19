package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864660XpF extends AbstractC863090Xmi {
    public final C864680XpH a;
    public final Context b;
    public final String c;
    public final String d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C864660XpF(C864680XpH diggData, Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(diggData, "diggData");
        this.a = diggData;
        this.b = context;
        this.c = str;
        this.d = str2;
    }
}
