package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkWindowLeftInterval;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardEventPushConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0tYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674220tYn {
    public static final C1674220tYn LIZ = new C1674220tYn();

    public static List LIZ(int i, List data) {
        boolean z;
        Object objCreateFailure;
        boolean z2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventPushConfig feedCardEventPushConfig;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i >= 0 && i < data.size()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C1675600tb1.LJIILJJIL(null, "getCardWindow but curIdx !in data.indices", "homepage_hot");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - ((Number) AlienCardTemplateByteLinkWindowLeftInterval.LIZ.getValue()).intValue(), 0);
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(data.size() - 1, iCoerceAtLeast);
        for (int i2 = iCoerceAtLeast; i2 <= iCoerceAtLeast2; i2++) {
            try {
                objCreateFailure = (Aweme) CollectionsKt___CollectionsKt.getOrNull(data, i2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.real_time.AlienCardTemplateRealTimeHelper", "getCardWindow", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Aweme aweme = (Aweme) objCreateFailure;
            if (aweme != null) {
                Set<String> set = C1675600tb1.LIZ;
                if (C1675600tb1.LIZLLL(aweme)) {
                    FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                    if (feedEventCardInfo != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo.eventPushConfig) != null && feedCardEventPushConfig.enable) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(aweme);
                    }
                }
            }
        }
        Set<String> set2 = C1675600tb1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCardWindow: curIdx: ");
        sb.append(i);
        sb.append(", window: [");
        sb.append(iCoerceAtLeast);
        sb.append(", ");
        sb.append(iCoerceAtLeast2);
        sb.append("], cards: ");
        sb.append(arrayList.size());
        C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
        return arrayList;
    }

    public final void onReceiveGetServerDataEvent(InterfaceC1659530tB6 feedContext, String aid, String cardUUID) {
        String str;
        Object next;
        String str2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(cardUUID, "cardUUID");
        Iterator it = LIZ(feedContext.feedDataContext().getCurrentPosition(), feedContext.feedDataContext().v3()).iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        if (aweme == null) {
            C1675600tb1.LJIILJJIL(null, "onReceiveGetServerDataEvent but targetCard is null", "homepage_hot");
            return;
        }
        IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(aid);
        if (!(viewHolderByAwemeId instanceof AlienCardViewHolder)) {
            C1675600tb1.LJIILJJIL(null, "onReceiveGetServerDataEvent but view holder is null", "homepage_hot");
            return;
        }
        AlienCardViewHolder alienCardViewHolder = (AlienCardViewHolder) viewHolderByAwemeId;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_id", aweme.getAid());
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null && (feedCardTemplateInfo2 = feedEventCardInfo.feedCardTemplate) != null) {
            str2 = feedCardTemplateInfo2.feedCardUuid;
        } else {
            str2 = null;
        }
        jSONObject.put("feed_card_uuid", str2);
        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
        if (feedEventCardInfo2 != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null) {
            str = feedCardTemplateInfo.serverData;
        }
        jSONObject.put("server_data", str);
        alienCardViewHolder.LJLLI("sendUpdateServerData", jSONObject);
        C1675600tb1.LJIILJJIL(null, "onReceiveGetServerDataEvent, sendUpdateServerData successfully", "homepage_hot");
    }
}
