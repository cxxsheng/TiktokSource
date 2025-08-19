package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580120MiN {
    public static C580130MiO LIZ;
    public static final Map<String, C580130MiO> LIZIZ = new LinkedHashMap();

    public static void LIZ(C580130MiO c580130MiO) {
        if (c580130MiO.LIZLLL.size() == 1 && (c580130MiO.LIZLLL.get(0) instanceof IMUser)) {
            Bundle extras = c580130MiO.LIZJ.getExtras();
            IMContact iMContact = c580130MiO.LIZLLL.get(0);
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            extras.putInt("relation_tag", ((IMUser) iMContact).getFollowStatus());
        }
    }

    @JvmStatic
    public static final synchronized void LIZIZ(SharePackage sharePackage, String str, List list) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        if (LIZ != null) {
            CrashlyticsWrapper.log("ShareStateHelper markShare lastShareState not null");
        }
        if (list.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            if (iMContact instanceof IMUser) {
                String uid = ((IMUser) iMContact).getUid();
                if (uid != null) {
                    lValueOf = Long.valueOf(Long.parseLong(uid));
                } else {
                    lValueOf = null;
                }
                linkedHashMap.put(C1754620veT.LIZIZ(C0G0D.LJII(lValueOf)), Boolean.FALSE);
            } else if (iMContact instanceof IMConversation) {
                linkedHashMap.put(((IMConversation) iMContact).getConversationId(), Boolean.TRUE);
            }
        }
        C580130MiO c580130MiO = new C580130MiO(sharePackage, sharePackage.getItemType(), list, linkedHashMap);
        LIZ = c580130MiO;
        LIZ(c580130MiO);
        if (!TextUtils.isEmpty(str)) {
            Map<String, C580130MiO> map = LIZIZ;
            Intrinsics.checkNotNull(str);
            map.put(str, LIZ);
        }
    }
}
