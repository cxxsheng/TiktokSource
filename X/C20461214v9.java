package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.14v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461214v9 {
    public static BaseNotice LIZ(C20460314v0 c20460314v0) {
        if (c20460314v0 == null) {
            return null;
        }
        BaseNotice baseNotice = new BaseNotice();
        baseNotice.setGeneralNoticeStruct(new C205137158q(c20460314v0.LIZLLL, null, null, c20460314v0.LJI, null, null, null, null, null, null, 0, null, null, null, null, null, null, null));
        baseNotice.setNid(c20460314v0.LIZIZ);
        baseNotice.setCreateTime(c20460314v0.LIZJ);
        return baseNotice;
    }

    public static C20460314v0 LIZJ(int i, AnonymousClass1561 anonymousClass1561) {
        BaseNotice baseNotice;
        C205137158q generalNoticeStruct;
        List<BaseNotice> listLJIIL = anonymousClass1561.LJIIL();
        C20460314v0 c20460314v0 = null;
        if (listLJIIL != null && (baseNotice = listLJIIL.get(0)) != null && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null) {
            String nid = baseNotice.getNid();
            if (nid == null) {
                nid = "";
            }
            c20460314v0 = new C20460314v0(i, baseNotice.getCreateTime(), nid, AnonymousClass1569.LIZIZ(generalNoticeStruct));
            c20460314v0.LJ = anonymousClass1561.LJIIJ();
            c20460314v0.LJI = generalNoticeStruct.LJI();
            if (anonymousClass1561.LJII() != null) {
                c20460314v0.LJFF = GsonUtil.toJson(anonymousClass1561.LJII());
            }
            c20460314v0.LJII = anonymousClass1561.LJIIIIZZ();
        }
        return c20460314v0;
    }

    public static C20460314v0 LIZIZ(String str, String str2, String str3, String str4) {
        Integer intOrNull;
        Long longOrNull;
        C20460314v0 c20460314v0 = C20460314v0.LJIIIIZZ;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            int iIntValue = intOrNull.intValue();
            if (str2 != null && str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                long jLongValue = longOrNull.longValue();
                if (str4 != null) {
                    C20460314v0 c20460314v02 = new C20460314v0(iIntValue, jLongValue, str2, str4);
                    c20460314v02.LJI = "";
                    return c20460314v02;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
