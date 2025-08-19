package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860240yOp {
    @JvmStatic
    public static final void LIZ(Conversation conversation, C1754790vek c1754790vek) {
        String userLabelInfo;
        if (!C568800MCl.LJFF()) {
            if (conversation == null || c1754790vek == null) {
                return;
            }
            IMLog.i("setStrangerLabel one session call");
            String str = "";
            if (C1731340v2v.LIZLLL(conversation)) {
                IMUser iMUserLIZIZ = IMUserLabelManager.LIZIZ(conversation);
                if (iMUserLIZIZ != null && (userLabelInfo = iMUserLIZIZ.getUserLabelInfo()) != null) {
                    str = userLabelInfo;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("strangerLabelStr ");
                sb.append(str);
                IMLog.i(StringBuilderCache.release(sb));
            } else {
                if (conversation.isInStrangerBox()) {
                    return;
                }
                String str2 = conversation.getLocalExt().get("aweme:stranger_label");
                if (str2 != null) {
                    str = str2;
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            LIZJ(str, c1754790vek);
            return;
        }
        throw new IllegalStateException("cannot call in main thread");
    }

    @JvmStatic
    public static final void LIZIZ(List<? extends Conversation> list, List<C1754790vek> sessionList) {
        C1754790vek c1754790vek;
        String userLabelInfo;
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        if (list == null) {
            return;
        }
        IMLog.i("setStrangerLabel session list call");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbstractC1859050yMu abstractC1859050yMu : sessionList) {
            linkedHashMap.put(abstractC1859050yMu.LJIIZILJ(), abstractC1859050yMu);
        }
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : list) {
            if (C1731340v2v.LIZLLL(conversation)) {
                arrayList.add(conversation);
            } else if (!conversation.isInStrangerBox()) {
                String str = conversation.getLocalExt().get("aweme:stranger_label");
                C1754790vek c1754790vek2 = (C1754790vek) linkedHashMap.get(conversation.getConversationId());
                if (c1754790vek2 != null && !TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    LIZJ(str, c1754790vek2);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStrangerLabel conversationList2Query size is ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        Map mapLIZJ = IMUserLabelManager.LIZJ(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversation2 = (Conversation) it.next();
            IMUser iMUser = (IMUser) ((LinkedHashMap) mapLIZJ).get(conversation2.getConversationId());
            if (iMUser != null && (c1754790vek = (C1754790vek) linkedHashMap.get(conversation2.getConversationId())) != null && (userLabelInfo = iMUser.getUserLabelInfo()) != null && userLabelInfo.length() != 0) {
                LIZJ(userLabelInfo, c1754790vek);
            }
        }
    }

    public static void LIZJ(String str, C1754790vek c1754790vek) {
        int iIntValue;
        int iIntValue2;
        C964080b5P c964080b5P = (C964080b5P) C20437514rK.LIZ(C964080b5P.class, str);
        if (c964080b5P == null) {
            return;
        }
        c1754790vek.LLD(c964080b5P.LJFF());
        Integer numLJ = c964080b5P.LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 5;
        }
        c1754790vek.E = iIntValue;
        if (c964080b5P.LIZ() != null) {
            InterfaceC576910MdC socialCommon = PlatformAbility.LIZIZ.getSocialCommon();
            String strLIZ = c964080b5P.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            c1754790vek.LJZ(socialCommon.LIZJ(strLIZ));
        }
        int iIntValue3 = -1;
        if (c964080b5P.LJI() != null) {
            Integer numLJI = c964080b5P.LJI();
            if (numLJI != null) {
                iIntValue2 = numLJI.intValue();
            } else {
                iIntValue2 = -1;
            }
            c1754790vek.LLF(iIntValue2);
        } else {
            String strLJFF = c964080b5P.LJFF();
            StringBuilder sb = new StringBuilder();
            if (strLJFF != null && strLJFF.length() > 0) {
                int length = strLJFF.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = strLJFF.charAt(i);
                    if ('0' <= cCharAt && cCharAt < ':') {
                        sb.append(strLJFF.charAt(i));
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string.length() > 0) {
                    String string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    c1754790vek.LLF(Integer.parseInt(string2));
                }
            }
        }
        if (c964080b5P.LIZJ() != null) {
            Integer numLIZJ = c964080b5P.LIZJ();
            if (numLIZJ != null) {
                iIntValue3 = numLIZJ.intValue();
            }
            c1754790vek.LJZI(iIntValue3);
        }
        if (c964080b5P.LIZLLL() != null) {
            c1754790vek.LJZL(c964080b5P.LIZLLL());
        }
        if (c964080b5P.LIZIZ() != null) {
            c1754790vek.LL(c964080b5P.LIZIZ());
        }
    }
}
