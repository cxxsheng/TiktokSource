package Y;

import X.AbstractC1859050yMu;
import X.C1723450uqC;
import X.C1743770vMy;
import X.C1754270vdu;
import X.C1818510xJW;
import X.C1831660xej;
import X.C1839710xri;
import X.C1841440xuV;
import X.C1841960xvL;
import X.C1859640yNr;
import X.C1859720yNz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes31.dex */
public class AComparatorS87S0000000_36 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS87S0000000_36(int i) {
        this.$t = i;
    }

    public static long LIZ$0(AbstractC1859050yMu abstractC1859050yMu) throws NumberFormatException {
        long j;
        Map<String, String> localExt;
        String str;
        long jLJIL = 0;
        try {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(abstractC1859050yMu.LJIIZILJ());
            if (conversationLJII != null) {
                long jLJJJI = C1754270vdu.LJFF().LJJJI(conversationLJII);
                Gson gson = C1743770vMy.LIZ;
                long jLJFF = C1743770vMy.LJFF(conversationLJII);
                long draftTime = conversationLJII.getDraftTime();
                if (ConversationExtKt.LJLJLLL(conversationLJII) && (localExt = conversationLJII.getLocalExt()) != null && (str = localExt.get("a:s_ref_msg_update_timestamp")) != null && str.length() != 0) {
                    try {
                        j = Long.parseLong(str);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "guref3msti", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        IMLog.e("refMsg", "getUpdateRefMsgTime NumberFormatException");
                    }
                    jLJIL = Math.max(j, Math.max(Math.max(jLJFF, draftTime), jLJJJI));
                } else {
                    j = 0;
                    jLJIL = Math.max(j, Math.max(Math.max(jLJFF, draftTime), jLJJJI));
                }
            } else {
                jLJIL = abstractC1859050yMu.LJIL();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.MessageTabComparatorHelper$1", "getTimestampForSort", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
        if (abstractC1859050yMu instanceof C1859640yNr) {
            if (C1859720yNz.LIZ(((C1859640yNr) abstractC1859050yMu).LLIFFJFJJ())) {
                return jLJIL % 100000000000L;
            }
            return jLJIL;
        }
        if (!(abstractC1859050yMu instanceof IMBaseSession) || !C1859720yNz.LIZ(((IMBaseSession) abstractC1859050yMu).LJJLIIIIJ())) {
            return jLJIL;
        }
        return jLJIL % 100000000000L;
    }

    public static final int compare$0(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1818510xJW) obj).LIZJ.getValue()), Integer.valueOf(((C1818510xJW) obj2).LIZJ.getValue()));
    }

    public static final int compare$1(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1831660xej) obj).LIZ.LJ()), Integer.valueOf(((C1831660xej) obj2).LIZ.LJ()));
    }

    public static final int compare$2(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return Long.compare(((AbstractC1859050yMu) obj2).LJIJJ(), ((AbstractC1859050yMu) obj).LJIJJ());
    }

    public static final int compare$6(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(C1839710xri.LJFF((IMContact) obj)), Boolean.valueOf(C1839710xri.LJFF((IMContact) obj2)));
    }

    public static final int compare$7(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(C1839710xri.LJFF((IMContact) obj)), Boolean.valueOf(C1839710xri.LJFF((IMContact) obj2)));
    }

    public static final int compare$3(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) throws NumberFormatException {
        AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) obj;
        AbstractC1859050yMu abstractC1859050yMu2 = (AbstractC1859050yMu) obj2;
        if (abstractC1859050yMu.LJIILL() == abstractC1859050yMu2.LJIILL()) {
            return Long.compare(LIZ$0(abstractC1859050yMu2), LIZ$0(abstractC1859050yMu));
        }
        return Integer.compare(abstractC1859050yMu2.LJIILL(), abstractC1859050yMu.LJIILL());
    }

    public static final int compare$4(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        boolean z;
        IMContact iMContact = (IMContact) obj;
        boolean z2 = true;
        if ((iMContact instanceof IMUser) && C1839710xri.LJFF(iMContact)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        IMContact iMContact2 = (IMContact) obj2;
        if (!(iMContact2 instanceof IMUser) || !C1839710xri.LJFF(iMContact2)) {
            z2 = false;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z2));
    }

    public static final int compare$5(AComparatorS87S0000000_36 aComparatorS87S0000000_36, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(C1841440xuV.LIZ(C1841960xvL.LIZ((IMContact) obj2))), Integer.valueOf(C1841440xuV.LIZ(C1841960xvL.LIZ((IMContact) obj))));
    }
}
