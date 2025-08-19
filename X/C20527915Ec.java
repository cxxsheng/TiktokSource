package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.15Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20527915Ec {
    public static void LIZ(InterfaceC20522015Bv interfaceC20522015Bv, List list) {
        Object obj;
        String conversationId;
        InterfaceC20518715Ao interfaceC20518715Ao = ((C15B1) interfaceC20522015Bv).LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        Iterator it = ((ArrayList) list).iterator();
        boolean z = false;
        while (it.hasNext()) {
            C2250901Cwf c2250901Cwf = (C2250901Cwf) it.next();
            Object obj2 = c2250901Cwf.LIZJ;
            boolean z2 = obj2 instanceof IMConversation;
            if (z2) {
                conversationId = ((IMConversation) obj2).getConversationId();
            } else {
                conversationId = c2250901Cwf.LIZ;
            }
            C1585380rFV c1585380rFV = new C1585380rFV(obj2, 0, !z2, false, "", (ImageModel) null, conversationId);
            if (obj2 instanceof IMContact) {
                c1585380rFV.LJFF = ((IMContact) c2250901Cwf.LIZJ).getDisplayName();
            }
            copyOnWriteArrayList3.add(c1585380rFV);
            boolean z3 = true;
            if (!TextUtils.isEmpty(c2250901Cwf.LIZ)) {
                if (obj2 instanceof IMUser) {
                    copyOnWriteArrayList.add(((IMUser) obj2).getUid());
                }
            } else if (z2) {
                IMConversation iMConversation = (IMConversation) obj2;
                if (!z) {
                    if (iMConversation.getGroupType() != 17) {
                        z3 = false;
                    }
                    z = z3;
                }
                copyOnWriteArrayList2.add(iMConversation.getConversationId());
            }
        }
        HashMap map = new HashMap();
        int size = copyOnWriteArrayList2.size() + copyOnWriteArrayList.size();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_repeat", obj);
        if (copyOnWriteArrayList2.isEmpty()) {
            str = "0";
        }
        map.put("is_group", str);
        map.put("friend_list", GsonUtil.toJson(copyOnWriteArrayList));
        map.put("group_list", GsonUtil.toJson(copyOnWriteArrayList2));
        map.put("number", String.valueOf(size));
        if (interfaceC20518715Ao != null) {
            interfaceC20518715Ao.LIZIZ(copyOnWriteArrayList3, map);
        }
    }
}
