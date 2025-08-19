package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847650y4W implements InterfaceC1727300uwP {
    public final IMContact LIZ;

    @Override // X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT() { // from class: X.0y4V
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                IMContact iMContact = this.LIZ.LIZ;
                String str = "";
                if (iMContact instanceof IMUser) {
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid != null) {
                        str = uid;
                    }
                    linkedHashMap.put("to_user_id", str);
                    linkedHashMap.put("relation_tag", String.valueOf(((IMUser) this.LIZ.LIZ).getFollowStatus()));
                    linkedHashMap.put("conversation_id", C1754620veT.LIZJ(((IMUser) this.LIZ.LIZ).getUid()));
                } else {
                    if (iMContact instanceof IMConversation) {
                        String conversationId = ((IMConversation) iMContact).getConversationId();
                        if (conversationId != null) {
                            str = conversationId;
                        }
                        linkedHashMap.put("conversation_id", str);
                        return linkedHashMap;
                    }
                    if (iMContact instanceof IMShareFakeRecentContact) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (IMContact iMContact2 : ((IMShareFakeRecentContact) this.LIZ.LIZ).getRecentList()) {
                            if (iMContact2 instanceof IMUser) {
                                IMUser iMUser = (IMUser) iMContact2;
                                String uid2 = iMUser.getUid();
                                if (uid2 == null) {
                                    uid2 = "";
                                }
                                arrayList.add(uid2);
                                arrayList3.add(String.valueOf(iMUser.getFollowStatus()));
                                arrayList2.add(C1754620veT.LIZJ(iMUser.getUid()));
                            } else if (iMContact2 instanceof IMConversation) {
                                String conversationId2 = ((IMConversation) iMContact2).getConversationId();
                                if (conversationId2 == null) {
                                    conversationId2 = "";
                                }
                                arrayList2.add(conversationId2);
                                arrayList.add("NULL");
                                arrayList3.add("NULL");
                            }
                        }
                        linkedHashMap.put("to_user_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        linkedHashMap.put("relation_tag", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        linkedHashMap.put("conversation_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        return linkedHashMap;
                    }
                }
                return linkedHashMap;
            }
        });
    }

    public C1847650y4W(IMContact imContact) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        this.LIZ = imContact;
    }
}
