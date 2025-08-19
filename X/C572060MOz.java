package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572060MOz {
    public static final Observable LIZIZ(Long l, List messages) throws JSONException, NumberFormatException {
        ChapterShareContent chapterShareContent;
        long j;
        int shareTimestamp;
        int startTime;
        int index;
        int iIntValue;
        ChapterInfo chapterInfo;
        Integer numIsRecommendChapter;
        ChapterInfo chapterInfo2;
        ChapterInfo chapterInfo3;
        ChapterInfo chapterInfo4;
        String awemeId;
        Object next;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (l == null) {
            Iterator it = messages.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Message) next).getConversationShortId() != 0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message = (Message) next;
            if (message == null || (l = Long.valueOf(message.getConversationShortId())) == null) {
                return null;
            }
        }
        l.longValue();
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message message2 = (Message) obj;
            if (i < 50) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                if (baseContentLIZ instanceof ChapterShareContent) {
                    chapterShareContent = (ChapterShareContent) baseContentLIZ;
                } else {
                    chapterShareContent = null;
                }
                JSONObject jSONObject = new JSONObject();
                if (chapterShareContent != null && (awemeId = chapterShareContent.getAwemeId()) != null) {
                    j = Long.parseLong(awemeId);
                } else {
                    j = 0;
                }
                jSONObject.put("item_id", j);
                if (chapterShareContent != null && (chapterInfo4 = chapterShareContent.getChapterInfo()) != null) {
                    shareTimestamp = chapterInfo4.getShareTimestamp();
                } else {
                    shareTimestamp = 0;
                }
                jSONObject.put("share_timestamp", shareTimestamp);
                if (chapterShareContent != null && (chapterInfo3 = chapterShareContent.getChapterInfo()) != null) {
                    startTime = chapterInfo3.getStartTime();
                } else {
                    startTime = 0;
                }
                jSONObject.put("chapter_node_timestamp", startTime);
                if (chapterShareContent != null && (chapterInfo2 = chapterShareContent.getChapterInfo()) != null) {
                    index = chapterInfo2.getIndex();
                } else {
                    index = -1;
                }
                jSONObject.put("chapter_node_index", index);
                if (chapterShareContent != null && (chapterInfo = chapterShareContent.getChapterInfo()) != null && (numIsRecommendChapter = chapterInfo.isRecommendChapter()) != null) {
                    iIntValue = numIsRecommendChapter.intValue();
                } else {
                    iIntValue = 0;
                }
                jSONObject.put("is_recommend_chapter", iIntValue);
                jSONArray.put(jSONObject);
            }
            i = i2;
        }
        return ChatRoomApiUtil.LIZ.getChapterStatusInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("chapter_share_req_info", jSONArray)), l.longValue());
    }

    public static final void LIZ(Message message, SessionInfo sessionInfo, View view, AbstractC1714740uc9 abstractC1714740uc9, List<Message> messageList) {
        ChapterShareContent chapterShareContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (sessionInfo != null && view != null && C1732790v5G.LJIIIIZZ(message) && !message.isRecalled() && !message.isDeleted()) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof ChapterShareContent) && (chapterShareContent = (ChapterShareContent) baseContentLIZ) != null) {
                LIZJ(message, sessionInfo, view, chapterShareContent, abstractC1714740uc9, messageList);
            }
        }
    }

    public static final void LIZJ(Message curMessage, SessionInfo sessionInfo, View v, ChapterShareContent chapterShareContent, AbstractC1714740uc9 abstractC1714740uc9, List<Message> messageList) {
        int index;
        int value;
        ChapterInfo chapterInfo;
        Intrinsics.checkNotNullParameter(curMessage, "curMessage");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(chapterShareContent, "chapterShareContent");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (CommonExtKt.LJIJJLI(curMessage) && (chapterInfo = chapterShareContent.getChapterInfo()) != null) {
            index = chapterInfo.getIndex();
        } else {
            index = -1;
        }
        if (abstractC1714740uc9 == null && !MsgExtKt.LIZIZ(curMessage)) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeChapter().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curMessage.getIndex());
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        Bundle bundle = new Bundle();
        platformAbility.getAwemeChapter().LJII();
        Integer chapterStatus = chapterShareContent.getChapterStatus();
        if (chapterStatus != null) {
            value = chapterStatus.intValue();
        } else {
            value = ChapterStatus.VALID.getValue();
        }
        bundle.putInt("chapter_share_status", value);
        platformAbility.getAwemeChapter().LJIIL();
        bundle.putInt("chapter_share_index", index);
        C1732430v4g.LJ(v, curMessage, strRelease, true, abstractC1714740uc9, sessionInfo, messageList, bundle);
    }
}
