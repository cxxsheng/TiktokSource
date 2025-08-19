package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850920y9n {
    public static final String LIZLLL(ChatSession chatSession) {
        Intrinsics.checkNotNullParameter(chatSession, "<this>");
        if (chatSession instanceof C1859640yNr) {
            C1859640yNr c1859640yNr = (C1859640yNr) chatSession;
            c1859640yNr.LLFZ();
            return LIZIZ(c1859640yNr, "session.name.stranger_v2", c1859640yNr.LLFZ());
        }
        if (chatSession instanceof C1754790vek) {
            chatSession.LJIIZILJ();
            return LIZ(chatSession, "session.name.stranger_v2", chatSession.LJIIZILJ());
        }
        chatSession.LJIIZILJ();
        return LIZ(chatSession, "session.name", chatSession.LJIIZILJ());
    }

    public static final String LIZJ(RecommendFriendsInfo recommendFriendsInfo) {
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "<this>");
        String name = recommendFriendsInfo.getName();
        if (name == null) {
            name = "";
        }
        if (recommendFriendsInfo.LJI() != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convType: ");
            sb.append(recommendFriendsInfo.LJI());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return name;
        }
        if (!C579200Mgt.LIZIZ(-1L, recommendFriendsInfo.LJIIL())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkUid failed: ");
            sb2.append(recommendFriendsInfo.LJIIL());
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            return name;
        }
        String strLIZJ = C579200Mgt.LIZJ("contact.name", null, recommendFriendsInfo.LJIIL(), name, null, null, 34);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static final String LIZ(ChatSession chatSession, String str, String str2) {
        String strLJIIZILJ = str2;
        long jLJJZZIII = chatSession.LJJZZIII();
        String strLJJLJ = chatSession.LJJLJ();
        String strValueOf = null;
        if (!C579200Mgt.LIZIZ(jLJJZZIII, strLJJLJ)) {
            return null;
        }
        chatSession.LJIIZILJ();
        if (jLJJZZIII > 0) {
            strValueOf = String.valueOf(jLJJZZIII);
        }
        if (strLJIIZILJ == null) {
            strLJIIZILJ = chatSession.LJIIZILJ();
        }
        return C579200Mgt.LIZJ(str, strValueOf, strLJJLJ, "", strLJIIZILJ, null, 32);
    }

    public static final String LIZIZ(C1859640yNr c1859640yNr, String str, String str2) {
        String strLLFZ;
        String strLLFZ2 = str2;
        if (strLLFZ2 == null) {
            strLLFZ = c1859640yNr.LLFZ();
        } else {
            strLLFZ = strLLFZ2;
        }
        long jLJ = C1754620veT.LJ(strLLFZ);
        String strLJJLJ = c1859640yNr.LJJLJ();
        String strValueOf = null;
        if (!C579200Mgt.LIZIZ(jLJ, strLJJLJ)) {
            return null;
        }
        if (jLJ > 0) {
            strValueOf = String.valueOf(jLJ);
        }
        if (strLLFZ2 == null) {
            strLLFZ2 = c1859640yNr.LLFZ();
        }
        return C579200Mgt.LIZJ(str, strValueOf, strLJJLJ, "", strLLFZ2, null, 32);
    }
}
