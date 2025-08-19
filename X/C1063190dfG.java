package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063190dfG {
    public final Context LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;
    public final MentionEditText.MentionSpan[] LJFF;
    public final Map<String, User> LJI;
    public final List<Conversation> LJII;
    public final C1055690dTA LJIIIIZZ;

    public C1063190dfG() {
        this(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063190dfG)) {
            return false;
        }
        C1063190dfG c1063190dfG = (C1063190dfG) obj;
        return Intrinsics.areEqual(this.LIZ, c1063190dfG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063190dfG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063190dfG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1063190dfG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1063190dfG.LJ) && Intrinsics.areEqual(this.LJFF, c1063190dfG.LJFF) && Intrinsics.areEqual(this.LJI, c1063190dfG.LJI) && Intrinsics.areEqual(this.LJII, c1063190dfG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1063190dfG.LJIIIIZZ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MentionEditText.MentionSpan[] mentionSpanArr = this.LJFF;
        int iHashCode5 = (((((iHashCode4 + (mentionSpanArr == null ? 0 : Arrays.hashCode(mentionSpanArr))) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        C1055690dTA c1055690dTA = this.LJIIIIZZ;
        return iHashCode5 + (c1055690dTA != null ? c1055690dTA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mention2GroupClickParams(context=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", selectUids=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(", editText=");
        sb.append(this.LJ);
        sb.append(", mentionList=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", userMap=");
        sb.append(this.LJI);
        sb.append(", conversationData=");
        sb.append(this.LJII);
        sb.append(", inputContext=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063190dfG(Context context, String str, List selectUids, Aweme aweme, String str2, MentionEditText.MentionSpan[] mentionSpanArr, Map userMap, List conversationData, C1055690dTA c1055690dTA, int i) {
        context = (i & 1) != 0 ? null : context;
        str = (i & 2) != 0 ? null : str;
        selectUids = (i & 4) != 0 ? new ArrayList() : selectUids;
        aweme = (i & 8) != 0 ? null : aweme;
        str2 = (i & 16) != 0 ? null : str2;
        mentionSpanArr = (i & 32) != 0 ? null : mentionSpanArr;
        userMap = (i & 64) != 0 ? new LinkedHashMap() : userMap;
        conversationData = (i & 128) != 0 ? new ArrayList() : conversationData;
        c1055690dTA = (i & 256) != 0 ? null : c1055690dTA;
        Intrinsics.checkNotNullParameter(selectUids, "selectUids");
        Intrinsics.checkNotNullParameter(userMap, "userMap");
        Intrinsics.checkNotNullParameter(conversationData, "conversationData");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = selectUids;
        this.LIZLLL = aweme;
        this.LJ = str2;
        this.LJFF = mentionSpanArr;
        this.LJI = userMap;
        this.LJII = conversationData;
        this.LJIIIIZZ = c1055690dTA;
    }
}
