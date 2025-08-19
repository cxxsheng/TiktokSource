package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046590dEU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String aid, long j, String option, String keyword, int i, int i2, String str, InterfaceC1046060dDd responseListener) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        IRetrofit iRetrofit = CommentApi.LIZ;
        Single singleFromObservable = Single.fromObservable(((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).fetchCmtManagerList(aid, j, 20, option, keyword, Integer.valueOf(i), i2, str));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        C1046140dDl.LIZ(singleFromObservable, responseListener);
    }

    public static void LIZIZ(String str, String str2, String str3, long j, String str4, String str5, C1046600dEV c1046600dEV, InterfaceC1046060dDd responseListener) {
        int i;
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        IRetrofit iRetrofit = CommentApi.LIZ;
        int awemeType = 0;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
        CommentRealApi commentRealApi = (CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class);
        String strLJI = C1006140cBF.LJI();
        String strLJ = CommentApi.LJ();
        String strLIZIZ = C1043930dAC.LIZIZ();
        String str6 = c1046600dEV.LIZ;
        String str7 = c1046600dEV.LIZIZ;
        String str8 = c1046600dEV.LIZJ;
        if (awemeById != null) {
            i = awemeById.is24Story;
            awemeType = awemeById.getAwemeType();
        } else {
            i = 0;
        }
        Single singleFromObservable = Single.fromObservable(commentRealApi.fetchReplyTreeListPOST(str, j, 20, "", str2, "", null, 0, strLJI, 0, 0, strLJ, str3, 0, "", null, null, str4, 0, "0", "0", "0", null, null, strLIZIZ, str5, null, 0, str6, str7, str8, 0, Integer.valueOf(i), Integer.valueOf(awemeType)));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        C1046140dDl.LIZ(singleFromObservable, responseListener);
    }
}
