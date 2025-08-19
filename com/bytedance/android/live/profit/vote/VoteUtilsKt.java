package com.bytedance.android.live.profit.vote;

import X.C0AQE;
import X.C0PW7;
import X.C17CZ;
import X.C17OO;
import X.C658270Pl8;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.live.profit.vote.model.VoteType;
import com.bytedance.android.livesdk.message.model.IGiftVoteMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class VoteUtilsKt {
    public static final String LJ(C0AQE c0aqe) {
        Intrinsics.checkNotNullParameter(c0aqe, "<this>");
        String str = c0aqe.LIZLLL;
        if (str.length() == 0) {
            return c0aqe.LIZJ;
        }
        return str;
    }

    public static final String LIZLLL(List<C0AQE> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt___CollectionsKt.joinToString$default(list, null, "[", "]", 0, null, AFLambdaS357S0000000_5.get$arr$(38), 25, null);
    }

    public static final boolean LJFF(C17OO c17oo) {
        Intrinsics.checkNotNullParameter(c17oo, "<this>");
        if (c17oo.LIZIZ == VoteType.Ktv.getValue()) {
            return true;
        }
        return false;
    }

    public static final void LJI(Map<String, String> map) {
        KtvMusic ktvMusicLIZJ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        C0PW7 ktvRoomInfo = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getKtvRoomInfo();
        if (ktvRoomInfo != null && (ktvMusicLIZJ = ktvRoomInfo.LIZJ()) != null) {
            map.put("song_name", ktvMusicLIZJ.getTitle());
            map.put("song_id", String.valueOf(ktvMusicLIZJ.getId()));
        }
    }

    public static final String LIZIZ(IVoteModel iVoteModel) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(iVoteModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoteDto(vote_id=");
        sb.append(iVoteModel.getVoteId());
        sb.append(", status=");
        sb.append(iVoteModel.getStatus());
        sb.append(", vote_type=");
        sb.append(iVoteModel.getVoteType());
        sb.append(", time=");
        sb.append(iVoteModel.getCurrentTime());
        sb.append('/');
        sb.append(iVoteModel.getFinishTime());
        sb.append(", results=[");
        List<IGiftVoteResult> voteItems = iVoteModel.getVoteItems();
        if (voteItems != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(voteItems, null, null, null, 0, null, AFLambdaS357S0000000_5.get$arr$(37), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append("])");
        return StringBuilderCache.release(sb);
    }

    public static final String LIZJ(IGiftVoteMessage iGiftVoteMessage) {
        Intrinsics.checkNotNullParameter(iGiftVoteMessage, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftVoteMessage(vote_id=");
        sb.append(iGiftVoteMessage.getVoteId());
        sb.append(", msg_type=");
        sb.append(iGiftVoteMessage.getMsgType());
        sb.append(", vote_type=");
        sb.append(iGiftVoteMessage.getVoteType());
        sb.append(", time=");
        sb.append(iGiftVoteMessage.getCurrentTime());
        sb.append('/');
        sb.append(iGiftVoteMessage.getFinishTime());
        sb.append(", results=[");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(iGiftVoteMessage.getResults(), null, null, null, 0, null, AFLambdaS357S0000000_5.get$arr$(36), 31, null));
        sb.append("])");
        return StringBuilderCache.release(sb);
    }

    public static final VoteCompare LIZ(C0AQE c0aqe, C0AQE rhs) {
        Intrinsics.checkNotNullParameter(c0aqe, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        long j = c0aqe.LIZ;
        long j2 = rhs.LIZ;
        if (j > j2) {
            return VoteCompare.LeftWin;
        }
        if (j < j2) {
            return VoteCompare.RightWin;
        }
        return VoteCompare.Draw;
    }

    public static final void LJII(Map<String, String> map, C17OO vote) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(vote, "vote");
        if (vote.LIZIZ == VoteType.Normal.getValue()) {
            strValueOf = "gift_pk";
        } else if (LJFF(vote)) {
            strValueOf = "song_pk";
        } else {
            strValueOf = String.valueOf(vote.LIZIZ);
        }
        map.put("vote_type", strValueOf);
    }
}
