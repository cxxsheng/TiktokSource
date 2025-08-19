package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ABLongArticle;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576390McM {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{5, 51});
    public static final Set<Integer> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{17, 501, 109});
    public static final Set<Integer> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{27, 30, 111, 116});
    public static final Set<Integer> LIZLLL;

    static {
        Set<Integer> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(8, 77, 12, 117, 141, 2, 153);
        if (ABLongArticle.LIZ()) {
            setMutableSetOf.add(168);
        }
        LIZLLL = setMutableSetOf;
    }

    public static final SireFactory LIZ(RefMsgHint refMsgHint) {
        Integer numValueOf;
        BaseContent refMsgContent;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        if (refMsgHint.isInvalid()) {
            return SireFactory.INVALID;
        }
        if (refMsgHint.isExternalRefMode()) {
            ExternalRefInfo externalRefInfo = refMsgHint.getExternalRefInfo();
            if (externalRefInfo != null && (numValueOf2 = Integer.valueOf(externalRefInfo.getContentType())) != null) {
                if (numValueOf2.intValue() == 8000) {
                    return SireFactory.EXTERNAL_REF_FEED;
                }
                if (numValueOf2.intValue() == 8001) {
                    return SireFactory.EXTERNAL_REF_MATE_APPLY;
                }
            }
            return SireFactory.INVALID;
        }
        if (refMsgHint.getRefMsgType() == 83) {
            return SireFactory.REF_FEED;
        }
        if (refMsgHint.getRefMsgType() == 7) {
            return SireFactory.TEXT;
        }
        if (refMsgHint.getRefMsgType() == 108) {
            return SireFactory.MEDIA_STORY;
        }
        if (LIZ.contains(Integer.valueOf(refMsgHint.getRefMsgType()))) {
            return SireFactory.EMOJI;
        }
        if (LIZIZ.contains(Integer.valueOf(refMsgHint.getRefMsgType()))) {
            return SireFactory.AUDIO;
        }
        if (LIZJ.contains(Integer.valueOf(refMsgHint.getRefMsgType()))) {
            return SireFactory.MEDIA_STORY;
        }
        if (refMsgHint.getRefMsgType() == 141) {
            return SireFactory.SHOOT_TOGETHER;
        }
        if (refMsgHint.getRefMsgType() == 155) {
            return SireFactory.MARKDOWN;
        }
        if (refMsgHint.getRefMsgType() == 153) {
            return SireFactory.NEW_SHOOT_TOGETHER;
        }
        if (refMsgHint.getRefMsgType() == 140 && (refMsgContent = refMsgHint.getRefMsgContent()) != null && refMsgContent.getType() == 14001) {
            return SireFactory.EXCHANGE_REDPACKET;
        }
        if (refMsgHint.getRefMsgType() == 140) {
            return SireFactory.FIRE_GO;
        }
        if (refMsgHint.getRefMsgType() == 74) {
            return SireFactory.RED_PACKET_NORMAL;
        }
        if (refMsgHint.getRefMsgType() == 136) {
            return SireFactory.SHARE_MERGE_TEXT;
        }
        if (!refMsgHint.isBulletWithAwemeMedia() && !LIZLLL.contains(Integer.valueOf(refMsgHint.getRefMsgType()))) {
            if (refMsgHint.getRefMsgType() == 25) {
                if (!C231900oE.LIZ) {
                    return SireFactory.DEFAULT;
                }
                if (ImRefMsgUIOptExp.LIZ()) {
                    return SireFactory.SHARE_USER_CARD_UI_NEW_STYLE;
                }
                Message currentMsg = refMsgHint.getCurrentMsg();
                if (currentMsg != null && (numValueOf = Integer.valueOf(currentMsg.getMsgType())) != null && (numValueOf.intValue() == 17 || numValueOf.intValue() == 501 || numValueOf.intValue() == 109 || numValueOf.intValue() == 5 || numValueOf.intValue() == 27 || numValueOf.intValue() == 30 || numValueOf.intValue() == 91 || numValueOf.intValue() == 92 || numValueOf.intValue() == 110)) {
                    return SireFactory.DEFAULT_2_CLICK;
                }
                return SireFactory.TEXT;
            }
            if (refMsgHint.getRefMsgType() == 152) {
                return SireFactory.TEXT;
            }
            if (refMsgHint.getRefMsgType() == 166) {
                return SireFactory.FACIAL_GUESS;
            }
            return SireFactory.DEFAULT;
        }
        return SireFactory.MEDIA;
    }
}
