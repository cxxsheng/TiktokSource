package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import java.util.Comparator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yMU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858790yMU<T> implements Comparator {
    public static final C1858790yMU<T> a = new C1858790yMU<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws NumberFormatException {
        long jLJIL;
        long jLJIL2;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str;
        long j;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext2;
        String str2;
        AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) obj;
        AbstractC1859050yMu abstractC1859050yMu2 = (AbstractC1859050yMu) obj2;
        int iCompare = Intrinsics.compare(abstractC1859050yMu2.LJIILL(), abstractC1859050yMu.LJIILL());
        if (iCompare == 0) {
            long j2 = 0;
            if (!ImCancelTopSortOptExp.LIZ() || !(abstractC1859050yMu instanceof IMConsultSession) || !(abstractC1859050yMu2 instanceof IMConsultSession) || ((IMConsultSession) abstractC1859050yMu).LJJZZI()) {
                jLJIL = abstractC1859050yMu.LJIL();
            } else {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(abstractC1859050yMu.LJIIZILJ());
                if (conversationLJII != null && (settingInfo2 = conversationLJII.getSettingInfo()) != null && (ext2 = settingInfo2.getExt()) != null && (str2 = ext2.get("a:cell_sort_time")) != null) {
                    j = Long.parseLong(str2);
                } else {
                    j = 0;
                }
                jLJIL = Math.max(j * 1000, abstractC1859050yMu.LJIL());
            }
            if (!ImCancelTopSortOptExp.LIZ() || !(abstractC1859050yMu instanceof IMConsultSession) || !(abstractC1859050yMu2 instanceof IMConsultSession) || ((IMConsultSession) abstractC1859050yMu2).LJJZZI()) {
                jLJIL2 = abstractC1859050yMu2.LJIL();
            } else {
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(abstractC1859050yMu2.LJIIZILJ());
                if (conversationLJII2 != null && (settingInfo = conversationLJII2.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null && (str = ext.get("a:cell_sort_time")) != null) {
                    j2 = Long.parseLong(str);
                }
                jLJIL2 = Math.max(j2 * 1000, abstractC1859050yMu2.LJIL());
            }
            return Intrinsics.compare(jLJIL2, jLJIL);
        }
        return iCompare;
    }
}
