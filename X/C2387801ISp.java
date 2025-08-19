package X;

import com.ss.android.ugc.aweme.closefriends.moment3.cache.SocialAwemeCacheTasksManager;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOCameraFirstFrameTask;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOPreCreateCameraViewTask;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOPreInitVESDKTask;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOPreOpenCameraTask;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOUIFirstFrameTask;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387801ISp {
    public static final List<InterfaceC1404990mYY> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1404990mYY[]{new InterfaceC1404990mYY() { // from class: X.1ISq
        @Override // X.InterfaceC1404990mYY
        public final boolean LIZIZ(MomentFeedPageParam params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return true;
        }

        @Override // X.InterfaceC1404990mYY
        public final void LIZ(MomentFeedPageParam params) {
            Intrinsics.checkNotNullParameter(params, "params");
            SocialAwemeCacheTasksManager.LIZ(false);
        }
    }, new InterfaceC1404990mYY() { // from class: X.0mWT
        @Override // X.InterfaceC1404990mYY
        public final boolean LIZIZ(MomentFeedPageParam params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return true;
        }

        @Override // X.InterfaceC1404990mYY
        public final void LIZ(MomentFeedPageParam params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String enterFrom = params.getEnterFrom();
            String enterType = params.getEnterType();
            C1403690mWS.LIZ = System.currentTimeMillis();
            C1403690mWS.LIZIZ = enterFrom;
            C1403690mWS.LIZJ = enterType;
            C1403690mWS.LIZLLL = false;
            C1403690mWS.LJ = false;
            C1403690mWS.LJFF = false;
            C1403690mWS.LJI = false;
            C1403690mWS.LJII = null;
        }
    }, new MPOCameraFirstFrameTask(), new MPOUIFirstFrameTask(), new MPOPreOpenCameraTask(), new MPOPreCreateCameraViewTask(), new MPOPreInitVESDKTask()});
}
