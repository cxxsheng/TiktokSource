package X;

import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194701AoD {
    public static final String LIZ(Video video) {
        Intrinsics.checkNotNullParameter(video, "<this>");
        ArrayList<NetArtistLink> artists = video.getArtists();
        ArrayList arrayList = new ArrayList();
        Iterator<NetArtistLink> it = artists.iterator();
        while (it.hasNext()) {
            NetArtistLink next = it.next();
            Intrinsics.checkNotNullParameter(next, "<this>");
            String name = next.getName();
            if (StringsKt__StringsKt.isBlank(name)) {
                UserBrief userInfo = next.getUserInfo();
                if (userInfo != null) {
                    name = userInfo.getNickname();
                }
            }
            if (name != null) {
                arrayList.add(name);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
    }
}
