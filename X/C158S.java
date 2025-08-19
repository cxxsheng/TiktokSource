package X;

import Y.AObjectS79S0101000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiCacheManager;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiUseCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.158S, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158S implements InterfaceC19388710mY {
    public static final NoticeApi b;
    public static final C158S c = new C158S();
    public volatile NoticeApiCacheManager a;

    static {
        new ArrayList();
        b = (NoticeApi) PlatformAbility.LIZIZ.getNetwork().LIZ(NoticeApi.class, "https://aweme.snssdk.com");
    }

    public C158S() {
        NoticeApiCacheManager noticeApiCacheManager;
        if (((C14GA) NoticeApiUseCache.LIZIZ.getValue()).LIZIZ()) {
            noticeApiCacheManager = new NoticeApiCacheManager(C1857550yKU.LIZIZ());
        } else {
            noticeApiCacheManager = null;
        }
        this.a = noticeApiCacheManager;
        PlatformAbility.LIZIZ.getAccount().LIZLLL(this);
    }

    public static Observable<NoticeDetailResponse> LIZJ(List<C0G0G> list) {
        try {
            return b.getNoticeDetail(GsonUtil.toJson(list), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.not4", "getNoticeDetail", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return Observable.error(e);
        }
    }

    public static Observable<MultiNoticeResponse> LIZ(List<C205079156k> list, boolean z) {
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILJJIL || list == null || list.size() <= 0) {
            return null;
        }
        Iterator<C205079156k> it = list.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        return (Observable) AwemePaasTargetUtilsKt.call(new AObjectS79S0101000_41(list, z ? 1 : 0, 1));
    }

    public static Observable<NoticeResponse> LIZLLL(int i, int i2) {
        int[] iArrLIZ = C10K4.LIZ(101);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append("_");
        sb.append(iArrLIZ[1]);
        String strRelease = StringBuilderCache.release(sb);
        int[] iArrLIZ2 = C10K4.LIZ(LivePhotoEditExperiments.DEFAULT);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iArrLIZ2[0]);
        sb2.append("_");
        sb2.append(iArrLIZ2[1]);
        return b.markAsRead(0L, 0L, i2, i, null, 1, Integer.valueOf(PlatformAbility.LIZIZ.getContact().LIZIZ()), Integer.valueOf(C1294110jfi.LIZIZ()), 1, strRelease, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC19388710mY
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        NoticeApiCacheManager noticeApiCacheManager;
        if (!z) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAccount().LJIJI();
        if (i != 1) {
            platformAbility.getAccount().LJIIJ();
            if (i != 2) {
                return;
            }
        }
        if (((C14GA) NoticeApiUseCache.LIZIZ.getValue()).LIZIZ()) {
            noticeApiCacheManager = new NoticeApiCacheManager(C1857550yKU.LIZIZ());
        } else {
            noticeApiCacheManager = null;
        }
        this.a = noticeApiCacheManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse LIZIZ(long r50, long r52, int r54, int r55, java.lang.Integer r56, int r57, int r58, boolean r59, int r60, boolean r61, java.lang.String r62, int r63, java.lang.String r64, int r65, long r66, int r68, java.lang.Integer r69, int r70) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C158S.LIZIZ(long, long, int, int, java.lang.Integer, int, int, boolean, int, boolean, java.lang.String, int, java.lang.String, int, long, int, java.lang.Integer, int):com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse");
    }
}
