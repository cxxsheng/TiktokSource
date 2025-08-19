package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19939912tG {
    public static final AbstractC19939812tF LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(AbstractC19939812tF.LJFF, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return null;
        }
        AbstractC19939812tF c19943512tq = AbstractC19939812tF.LJI.get(aid);
        if (c19943512tq == null) {
            c19943512tq = new C19943512tq(aid);
        }
        c19943512tq.LJIIL(aweme);
        C19939712tE.LIZ(aid, c19943512tq);
        return c19943512tq;
    }

    public static final AbstractC19939812tF LIZJ(String str) {
        Intrinsics.checkNotNullParameter(AbstractC19939812tF.LJFF, "<this>");
        if (str != null && !Intrinsics.areEqual(str, "")) {
            AbstractC19939812tF c19943512tq = AbstractC19939812tF.LJI.get(str);
            if (c19943512tq == null) {
                c19943512tq = new C19943512tq(str);
            }
            C19939712tE.LIZ(str, c19943512tq);
            return c19943512tq;
        }
        return null;
    }

    public static final AbstractC19939812tF LIZIZ(String aidKey) {
        boolean z;
        Aweme awemeById;
        Intrinsics.checkNotNullParameter(AbstractC19939812tF.LJFF, "<this>");
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
        AbstractC19939812tF abstractC19939812tF = AbstractC19939812tF.LJI.get(aidKey);
        if (abstractC19939812tF != null) {
            return abstractC19939812tF;
        }
        if (aidKey.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        MLCommonService.Companion.getClass();
        InterfaceC19949812ur c2AwemeAdapter = C03W1.LIZ.getC2AwemeAdapter();
        if (c2AwemeAdapter != null && (awemeById = c2AwemeAdapter.getAwemeById(aidKey)) != null) {
            return LIZ(awemeById);
        }
        C19943512tq c19943512tq = new C19943512tq(aidKey);
        C19939712tE.LIZ(aidKey, c19943512tq);
        return c19943512tq;
    }
}
