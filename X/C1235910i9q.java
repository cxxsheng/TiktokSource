package X;

import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.SetConfigQuery;
import com.bytedance.squirtle.security.logbook.StringConfigQuery;

/* renamed from: X.0i9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1235910i9q {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[BoolConfigQuery.values().length];
        LIZ = iArr;
        iArr[BoolConfigQuery.UrlRelated.ordinal()] = 1;
        iArr[BoolConfigQuery.TessaRouter.ordinal()] = 2;
        iArr[BoolConfigQuery.TessaHybrid.ordinal()] = 3;
        iArr[BoolConfigQuery.Tessa.ordinal()] = 4;
        int[] iArr2 = new int[StringConfigQuery.values().length];
        LIZIZ = iArr2;
        iArr2[StringConfigQuery.PNSReferKey.ordinal()] = 1;
        int[] iArr3 = new int[SetConfigQuery.values().length];
        LIZJ = iArr3;
        iArr3[SetConfigQuery.AcceptableSchema.ordinal()] = 1;
    }
}
