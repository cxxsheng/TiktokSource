package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842960xwx {
    public static final UrlModel LIZIZ(Context context, SharePackage sharePackage) {
        Object obj;
        Bundle extras;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage == null) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                obj = extras.get("item_id_string");
            } else {
                obj = null;
            }
            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById((String) obj);
        }
        if (context == null) {
            return null;
        }
        return platformAbility.getShare().getAwemeCover(context, awemeExtractAwemeFromSharePackage);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final boolean LIZ(IMContact contact, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, "ContactSelectFragment-checkFollowStatus");
        if (iMUserLIZJ != null && !C1754970vf2.LIZ()) {
            String uid = iMUserLIZJ.getUid();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            if (!Intrinsics.areEqual(uid, strLIZ) && !z && iMUserLIZJ.getFollowStatus() != 2) {
                if (sharePackage == null) {
                    return false;
                }
                String itemType = sharePackage.getItemType();
                switch (itemType.hashCode()) {
                    case -913038159:
                        if (itemType.equals("story_video")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d7);
                            break;
                        }
                        break;
                    case 102340:
                        if (itemType.equals("gif")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f113ead);
                            break;
                        }
                        break;
                    case 110986:
                        if (itemType.equals("pic")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d4);
                            break;
                        }
                        break;
                    case 401060824:
                        if (itemType.equals("share_merge")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d5);
                            break;
                        }
                        break;
                    case 1806822421:
                        if (itemType.equals("share_location")) {
                            UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1145d3);
                            break;
                        }
                        break;
                }
                return false;
            }
            return true;
        }
        return true;
    }
}
