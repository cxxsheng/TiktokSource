package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishABTest;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.favorite.TeenLikeAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenMineWorkAwemeListFragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307790k1m {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ() {
        int iLJIILIIL;
        if (UiExtKt.LJIILIIL() * 2 <= UiExtKt.LJIIL()) {
            iLJIILIIL = C14HE.LJIILIIL(UiExtKt.LJI());
        } else {
            iLJIILIIL = 0;
        }
        return (UiExtKt.LJIILIIL() / 3) + (iLJIILIIL / 2);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        boolean zIsCreationEnable = TeenCreationSettings.INSTANCE.isCreationEnable();
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f085e5d);
        if (zIsCreationEnable && TeenCreationPublishABTest.INSTANCE.isPublishValid()) {
            arrayList.add(new C1307800k1n(TeenMineWorkAwemeListFragment.class, 1, "personal_work_tab", UiExtKt.LJIILJJIL(R.string.__res_0x7f1189b8), numValueOf));
        }
        arrayList.add(new C1307800k1n(TeenLikeAwemeListFragment.class, 2, "personal_homepage_like", UiExtKt.LJIILJJIL(R.string.__res_0x7f11899b)));
        arrayList.add(new C1307800k1n(TeenCollectTabFragment.class, 3, "personal_homepage_favourite", UiExtKt.LJIILJJIL(R.string.__res_0x7f118982)));
        TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZLLL();
        TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
        if (curUser != null && Intrinsics.areEqual(curUser.getMinorHasPrivateList(), Boolean.TRUE)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            arrayList.add(new C1307800k1n(TeenMineWorkAwemeListFragment.class, 1, "personal_work_tab", UiExtKt.LJIILJJIL(R.string.__res_0x7f1189b8), numValueOf));
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
            }
            callScope.getCallResult();
        }
        return arrayList;
    }

    public static UrlModel LIZIZ(TeenUserSelf userSelf) {
        List<UrlModel> whiteCoverUrl;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(userSelf, "userSelf");
        if (TiktokSkinHelper.isNightMode() || (whiteCoverUrl = userSelf.getWhiteCoverUrl()) == null || (urlModel = (UrlModel) CollectionsKt___CollectionsKt.getOrNull(whiteCoverUrl, 0)) == null) {
            List<UrlModel> coverUrls = userSelf.getCoverUrls();
            if (coverUrls == null) {
                return null;
            }
            return (UrlModel) CollectionsKt___CollectionsKt.getOrNull(coverUrls, 0);
        }
        return urlModel;
    }

    public static String[] LIZLLL(TeenUserSelf teenUserSelf) {
        List<String> urlList;
        if (teenUserSelf == null) {
            return null;
        }
        UrlModel avatarLarger = teenUserSelf.getAvatarLarger();
        if ((avatarLarger == null && (avatarLarger = teenUserSelf.getAvatarMedium()) == null && (teenUserSelf == null || (avatarLarger = teenUserSelf.getAvatarThumb()) == null)) || (urlList = avatarLarger.getUrlList()) == null) {
            return null;
        }
        return (String[]) urlList.toArray(new String[0]);
    }
}
