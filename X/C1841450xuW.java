package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841450xuW {
    public static C0H1X LIZ(String sortType) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        switch (sortType.hashCode()) {
            case -1277448874:
                if (!sortType.equals("sort_con_time_for_contact")) {
                    return null;
                }
                return new C0H1X<IMContact>() { // from class: X.0xuX
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        Conversation conversationLIZ;
                        Conversation conversationLIZ2;
                        Long lValueOf;
                        IMContact iMContact = (IMContact) obj;
                        IMContact iMContact2 = (IMContact) obj2;
                        Long lValueOf2 = null;
                        if (iMContact != null) {
                            conversationLIZ = C1841960xvL.LIZ(iMContact);
                        } else {
                            conversationLIZ = null;
                        }
                        if (iMContact2 != null) {
                            conversationLIZ2 = C1841960xvL.LIZ(iMContact2);
                        } else {
                            conversationLIZ2 = null;
                        }
                        if (conversationLIZ != null) {
                            lValueOf = Long.valueOf(conversationLIZ.getSortOrder());
                        } else {
                            lValueOf = null;
                        }
                        if (conversationLIZ2 != null) {
                            lValueOf2 = Long.valueOf(conversationLIZ2.getSortOrder());
                        }
                        int i = -ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
                        if (i == 0) {
                            return -ComparisonsKt__ComparisonsKt.compareValues(conversationLIZ, conversationLIZ2);
                        }
                        return i;
                    }
                };
            case -451471944:
                if (!sortType.equals("sort_con_time_for_con")) {
                    return null;
                }
                return new C0H1X<Conversation>() { // from class: X.0xuc
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        Long lValueOf;
                        Conversation conversation = (Conversation) obj;
                        Conversation conversation2 = (Conversation) obj2;
                        Long lValueOf2 = null;
                        if (conversation != null) {
                            lValueOf = Long.valueOf(conversation.getSortOrder());
                        } else {
                            lValueOf = null;
                        }
                        if (conversation2 != null) {
                            lValueOf2 = Long.valueOf(conversation2.getSortOrder());
                        }
                        int i = -ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
                        if (i == 0) {
                            return -ComparisonsKt__ComparisonsKt.compareValues(conversation, conversation2);
                        }
                        return i;
                    }
                };
            case -11933490:
                if (!sortType.equals("sort_time")) {
                    return null;
                }
                return C1841440xuV.a;
            case 424252887:
                if (!sortType.equals("placed_rear_sort")) {
                    return null;
                }
                return new C0H1X<IMContact>() { // from class: X.0xub
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(C1839710xri.LJFF((IMContact) obj)), Boolean.valueOf(C1839710xri.LJFF((IMContact) obj2)));
                    }
                };
            case 964531271:
                if (!sortType.equals("sort_doubao")) {
                    return null;
                }
                return new C0H1X<IMContact>() { // from class: X.0xuY
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        IMContact.UserSource userSource;
                        IMContact.UserSource userSource2;
                        IMContact.UserSource userSource3;
                        IMContact iMContact = (IMContact) obj;
                        IMContact iMContact2 = (IMContact) obj2;
                        IMContact.UserSource userSource4 = null;
                        if (iMContact != null) {
                            userSource = iMContact.getUserSource();
                        } else {
                            userSource = null;
                        }
                        IMContact.UserSource userSource5 = IMContact.UserSource.Flow;
                        if (userSource != userSource5) {
                            if (iMContact2 != null) {
                                userSource3 = iMContact2.getUserSource();
                            } else {
                                userSource3 = null;
                            }
                            if (userSource3 != userSource5) {
                                return 0;
                            }
                        }
                        if (iMContact != null) {
                            userSource2 = iMContact.getUserSource();
                        } else {
                            userSource2 = null;
                        }
                        if (userSource2 == userSource5 && iMContact.isStickTop()) {
                            return -1;
                        }
                        if (iMContact2 != null) {
                            userSource4 = iMContact2.getUserSource();
                        }
                        if (userSource4 == userSource5 && iMContact2.isStickTop()) {
                            return 1;
                        }
                        return -ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1841490xua.LIZ(iMContact)), Long.valueOf(C1841490xua.LIZ(iMContact2)));
                    }
                };
            case 981639673:
                if (!sortType.equals("sort_for_pin_to_top_self")) {
                    return null;
                }
                return new C0H1X<IMContact>() { // from class: X.0xuZ
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        String uidS;
                        IMContact iMContact = (IMContact) obj;
                        IMContact iMContact2 = (IMContact) obj2;
                        String uidS2 = null;
                        if (iMContact != null) {
                            uidS = iMContact.getUidS();
                        } else {
                            uidS = null;
                        }
                        if (Intrinsics.areEqual(uidS, C1857550yKU.LIZIZ())) {
                            return -1;
                        }
                        if (iMContact2 != null) {
                            uidS2 = iMContact2.getUidS();
                        }
                        if (Intrinsics.areEqual(uidS2, C1857550yKU.LIZIZ())) {
                            return 1;
                        }
                        return -ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1841490xua.LIZ(iMContact)), Long.valueOf(C1841490xua.LIZ(iMContact2)));
                    }
                };
            default:
                return null;
        }
    }
}
