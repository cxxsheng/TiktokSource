package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFoldUsePadLogicAB;

@ABKey("search_pad_single_list_op")
/* renamed from: X.0Z8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899050Z8q {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!((Boolean) SearchFoldUsePadLogicAB.LIZ.getValue()).booleanValue() ? !C1211300hW9.LIZJ() || ABManager.getInstance().getIntValue(true, "search_pad_single_list_op", 31744, 1) != 1 : !C1211300hW9.LIZLLL() || ABManager.getInstance().getIntValue(true, "search_pad_single_list_op", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
