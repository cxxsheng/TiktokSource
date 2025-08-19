package X;

import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704880uMF {
    @JvmStatic
    public static EnterpriseMessageCardType LIZ(int i) throws Exception {
        EnterpriseMessageCardType enterpriseMessageCardType = EnterpriseMessageCardType.CONTENT_EVALUATION;
        if (i != enterpriseMessageCardType.getId()) {
            enterpriseMessageCardType = EnterpriseMessageCardType.SERVICE_RATING;
            if (i != enterpriseMessageCardType.getId()) {
                enterpriseMessageCardType = EnterpriseMessageCardType.CUSTOM_INFORMATION_INPUT;
                if (i != enterpriseMessageCardType.getId()) {
                    enterpriseMessageCardType = EnterpriseMessageCardType.PHONE_VERIFICATION;
                    if (i != enterpriseMessageCardType.getId()) {
                        StringBuilder sb = new StringBuilder("Invalid id `");
                        sb.append(i);
                        sb.append("`, available ids are ");
                        EnterpriseMessageCardType[] enterpriseMessageCardTypeArrValues = EnterpriseMessageCardType.values();
                        ArrayList arrayList = new ArrayList(enterpriseMessageCardTypeArrValues.length);
                        for (EnterpriseMessageCardType enterpriseMessageCardType2 : enterpriseMessageCardTypeArrValues) {
                            arrayList.add(Integer.valueOf(enterpriseMessageCardType2.getId()));
                        }
                        sb.append(arrayList);
                        throw new Exception(sb.toString());
                    }
                }
            }
        }
        return enterpriseMessageCardType;
    }
}
