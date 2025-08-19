package X;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.ss.android.ugc.aweme.commerce.service.models.AdLogExtra;

/* renamed from: X.0Ntb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612560Ntb {
    public static final ECAdLogExtra LIZ(AdLogExtra adLogExtra) {
        if (adLogExtra == null) {
            return null;
        }
        ECAdLogExtra eCAdLogExtra = new ECAdLogExtra("", "", "", "");
        eCAdLogExtra.setCreativeId(adLogExtra.getCreativeId());
        eCAdLogExtra.setAdExtraData(adLogExtra.getAdExtraData());
        eCAdLogExtra.setGroupId(adLogExtra.getGroupId());
        eCAdLogExtra.setLogExtra(adLogExtra.getLogExtra());
        return eCAdLogExtra;
    }
}
