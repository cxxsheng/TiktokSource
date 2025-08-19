package X;

import Y.ACallableS15S1100000_24;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.AwemeACLStruct;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086980eHd {
    public static String LIZ = "share_panel";
    public static String LIZIZ = "";
    public static String LIZJ = "";

    @JvmStatic
    public static final void LIZIZ(Aweme aweme, String str) {
        if (aweme == null) {
            return;
        }
        ArrayList<String> arrayList = C778070UXi.LIZ;
        Task.callInBackground(new ACallableS15S1100000_24(aweme, str, 3));
    }

    @JvmStatic
    public static final void LIZ(Aweme aweme, String str, boolean z) {
        AwemeACLStruct.ACLCommonStruct aclCommonStruct = AwemeACLStruct.LIZ();
        Intrinsics.checkNotNullParameter(aclCommonStruct, "aclCommonStruct");
        aclCommonStruct.setCode(0);
        aclCommonStruct.setShowType(2);
        aclCommonStruct.setToastMsg("");
        aclCommonStruct.setExtra("");
        if (z) {
            return;
        }
        AwemeACLStruct.LIZ().setShowType(0);
        AwemeACLStruct.LIZ().setCode(1);
        LIZ = "long_press_download";
        LIZIZ(aweme, str);
    }
}
