package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService;
import com.ss.android.ugc.aweme.sharefeed.ShareFeedDetailServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088190eJa implements IShareFeedDetailService {
    public static final C1088190eJa LIZIZ = new C1088190eJa();
    public final /* synthetic */ IShareFeedDetailService LIZ;

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final List<IMContact> LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final List<IMContact> LIZLLL(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJ(context);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJFF(context);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJI(context);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final int getActionCacheCount() {
        return this.LIZ.getActionCacheCount();
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final int getFriendCacheCount() {
        return this.LIZ.getFriendCacheCount();
    }

    public C1088190eJa() {
        IShareFeedDetailService iShareFeedDetailServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareFeedDetailService.class, false);
        if (serviceFromMap != null) {
            iShareFeedDetailServiceLIZ = (IShareFeedDetailService) serviceFromMap;
        } else {
            iShareFeedDetailServiceLIZ = ShareFeedDetailServiceImpl.LIZ();
        }
        this.LIZ = iShareFeedDetailServiceLIZ;
    }
}
