package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730810v24 extends AbstractC1843740xyD<C1730820v25, Emoji> {
    public String A;
    public Function2<? super View, ? super Integer, Unit> y;
    public SessionInfo z;

    public C1730810v24() {
        super(null);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1730820v25(parent);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        boolean z;
        String str2;
        String str3;
        Integer numValueOf;
        String string;
        String conversationId;
        String conversationId2;
        long jLongValue;
        String imprId;
        boolean z2;
        int iHashCode;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetEmojiViewHolder");
        C1730820v25 c1730820v25 = (C1730820v25) viewHolder;
        Emoji item = getItem(i);
        if (item != null) {
            SessionInfo sessionInfo = this.z;
            String str4 = this.A;
            HashMap<String, String> map = c1730820v25.d;
            if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                str = "greet";
            } else {
                str = "click_greet_emoji";
            }
            map.put("emoji_from", str);
            HashMap<String, String> map2 = c1730820v25.d;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            map2.put("enter_method", str4);
            HashMap<String, String> map3 = c1730820v25.d;
            if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str2 = "chat";
            } else {
                str2 = "chat_half";
            }
            map3.put("enter_from", str2);
            HashMap<String, String> map4 = c1730820v25.d;
            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            map4.put("chat_type", str3);
            if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            HashMap<String, String> map5 = c1730820v25.d;
            if (numValueOf == null || (string = numValueOf.toString()) == null) {
                string = "";
            }
            map5.put("relation_tag", string);
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            c1730820v25.e = Long.valueOf(C1754620veT.LJ(conversationId));
            if (sessionInfo != null) {
                conversationId2 = sessionInfo.getConversationId();
            } else {
                conversationId2 = null;
            }
            c1730820v25.f = conversationId2;
            c1730820v25.b = item;
            C0MOY.LIZLLL(c1730820v25.a, item.getAnimateUrl(), null);
            RemoteImageView remoteImageView = c1730820v25.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e99));
            sb.append(i + 1);
            C1435805cv.LIZIZ(remoteImageView, StringBuilderCache.release(sb));
            C1739040vFL c1739040vFL = new C1739040vFL();
            c1739040vFL.LIZ.LJIIJ = c1730820v25.d.get("chat_type");
            String str6 = c1730820v25.d.get("emoji_from");
            if (str6 == null) {
                str6 = "";
            }
            c1739040vFL.LIZ.LJJIFFI = str6;
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(item.getStickerType())));
            Long l = c1730820v25.e;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            c1739040vFL.LIZ.LJIIJJI = jLongValue;
            String str7 = c1730820v25.d.get("enter_from");
            if (str7 != null) {
                str5 = str7;
            }
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LIZ = str5;
            c1739000vFH.LJIILLIIL = "chat";
            c1739000vFH.LJIIIIZZ = c1730820v25.f;
            c1739040vFL.LIZ.LJJIII = c1730820v25.d.get("relation_tag");
            LogPbBean logPb = item.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            c1739040vFL.LIZ.LJJII = imprId;
            String str8 = c1730820v25.d.get("enter_method");
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LIZLLL = str8;
            if (item.getId() != 0) {
                z2 = true;
                iHashCode = Arrays.hashCode(new Object[]{Long.valueOf(item.getId()), item.getDisplayName()});
            } else {
                z2 = true;
                iHashCode = Arrays.hashCode(new Object[]{item.getJokerId(), item.getDisplayName()});
            }
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LIZLLL = item;
            EmojiBusinessMobHelper.LJIIJ(-1, c1739000vFH2, iHashCode, baseEmoji, i, z2, z2, false, 128);
            c1730820v25.c = this.y;
        }
    }
}
