package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserLargeCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307310k10 {
    public static final Aweme LIZIZ(InterfaceC1310030k5O interfaceC1310030k5O) {
        TeenUserLargeCard userLargeCard;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(interfaceC1310030k5O, "<this>");
        GeneralCard data = interfaceC1310030k5O.getData();
        int cardType = data.getCardType();
        if (cardType != 1) {
            if (cardType != 4 || (userLargeCard = data.getUserLargeCard()) == null || (awemeList = userLargeCard.getAwemeList()) == null) {
                return null;
            }
            return (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
        }
        TeenVideoCard videoCard = data.getVideoCard();
        if (videoCard == null) {
            return null;
        }
        return videoCard.getAwemeInfo();
    }

    public static final List<Aweme> LIZ(InterfaceC1310030k5O interfaceC1310030k5O) {
        Aweme awemeInfo;
        Aweme awemeInfo2;
        TeenUserLargeCard userLargeCard;
        Intrinsics.checkNotNullParameter(interfaceC1310030k5O, "<this>");
        GeneralCard data = interfaceC1310030k5O.getData();
        int cardType = data.getCardType();
        if (cardType != 1) {
            if (cardType != 2) {
                if (cardType != 4 || (userLargeCard = data.getUserLargeCard()) == null) {
                    return null;
                }
                return userLargeCard.getAwemeList();
            }
            TeenAlbumCard albumCard = data.getAlbumCard();
            if (albumCard == null || (awemeInfo2 = albumCard.getAwemeInfo()) == null) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(awemeInfo2);
        }
        TeenVideoCard videoCard = data.getVideoCard();
        if (videoCard == null || (awemeInfo = videoCard.getAwemeInfo()) == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(awemeInfo);
    }
}
