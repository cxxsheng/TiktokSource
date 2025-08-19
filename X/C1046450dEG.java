package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046450dEG extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public C1051640dMd a;
    public Fragment b;
    public Aweme c;
    public CommentListAdapter d;
    public VideoCommentPageParam e;
    public boolean f;
    public InterfaceC1051880dN1 g;
    public InterfaceC1051710dMk h;

    public C1046450dEG() {
        new MutableLiveData();
    }

    public final String getEnterFrom() {
        String enterFrom;
        VideoCommentPageParam videoCommentPageParam = this.e;
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public final C1045970dDU Yk1() {
        String aid;
        Long creativeId;
        String eventType;
        Integer numValueOf;
        int i2;
        Integer numValueOf2;
        String secAuthorUid;
        int i3;
        List<SuggestWord> list;
        List<SuggestOneWord> list2;
        String groupId;
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        String groupId2;
        C1045970dDU c1045970dDU = new C1045970dDU();
        c1045970dDU.LJFF = C1050820dLJ.LIZ(this.c);
        c1045970dDU.LIZ = getEnterFrom();
        Aweme aweme = this.c;
        Long favoriteCommentTimestamp = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1045970dDU.LIZIZ = aid;
        String string = "";
        c1045970dDU.LJI = "";
        if (this.c == null) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            VideoCommentPageParam videoCommentPageParam = this.e;
            if (videoCommentPageParam != null) {
                groupId2 = videoCommentPageParam.getGroupId();
            } else {
                groupId2 = null;
            }
            this.c = iAwemeServiceLJIJI.LJI(groupId2);
        }
        Aweme aweme2 = this.c;
        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && !CommonAdDataBaseUtils.LJJJJL(this.c) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.c)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        c1045970dDU.LJII = creativeId;
        VideoCommentPageParam videoCommentPageParam2 = this.e;
        if (videoCommentPageParam2 == null || (eventType = videoCommentPageParam2.getEventType()) == null) {
            eventType = "";
        }
        c1045970dDU.LIZJ = C16EP.LIZ(eventType);
        c1045970dDU.LIZLLL = C1006140cBF.LJI();
        Aweme aweme3 = this.c;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            numValueOf = Integer.valueOf(author.getFollowerCount());
        } else {
            numValueOf = null;
        }
        c1045970dDU.LJIIIIZZ = numValueOf;
        Aweme aweme4 = this.c;
        int i4 = 1;
        if (aweme4 == null) {
            numValueOf2 = null;
        } else {
            if (aweme4.isFamiliar()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            numValueOf2 = Integer.valueOf(i2);
        }
        c1045970dDU.LJIIIZ = numValueOf2;
        Aweme aweme5 = this.c;
        if (aweme5 != null) {
            secAuthorUid = aweme5.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        c1045970dDU.LJIIJ = secAuthorUid;
        Aweme aweme6 = this.c;
        if (aweme6 == null || !aweme6.isAwemeFromXiGua()) {
            i4 = 0;
        }
        c1045970dDU.LJ = i4;
        if (this.c == null) {
            IAwemeService iAwemeServiceLJIJI2 = AwemeService.LJIJI();
            VideoCommentPageParam videoCommentPageParam3 = this.e;
            if (videoCommentPageParam3 != null) {
                groupId = videoCommentPageParam3.getGroupId();
            } else {
                groupId = null;
            }
            this.c = iAwemeServiceLJIJI2.LJI(groupId);
        }
        Aweme aweme7 = this.c;
        if (aweme7 != null) {
            i3 = aweme7.commentAggregation;
        } else {
            i3 = 0;
        }
        c1045970dDU.LJIIJJI = i3;
        if (aweme7 != null) {
            StringBuilder sb = new StringBuilder();
            SuggestWords suggestWords = aweme7.getSuggestWords();
            if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
                for (SuggestWord suggestWord : list) {
                    if (Intrinsics.areEqual(suggestWord.scene, "comment_top_rec") && (list2 = suggestWord.words) != null) {
                        int i5 = 0;
                        for (Object obj : list2) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SuggestOneWord suggestOneWord = (SuggestOneWord) obj;
                            if (i5 != 0) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            String str = suggestOneWord.word;
                            if (str == null) {
                                str = "";
                            }
                            sb.append(str);
                            i5 = i6;
                        }
                    }
                }
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        c1045970dDU.LJIIL = string;
        c1045970dDU.LJIILIIL = 10;
        VideoCommentPageParam videoCommentPageParam4 = this.e;
        if (videoCommentPageParam4 != null) {
            favoriteCommentTimestamp = videoCommentPageParam4.getFavoriteCommentTimestamp();
        }
        c1045970dDU.LJIILLIIL = favoriteCommentTimestamp;
        return c1045970dDU;
    }
}
