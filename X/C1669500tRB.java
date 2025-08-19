package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.experiment.LongPressLockBlockListSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0tRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669500tRB {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, String str) {
        if ((!LIZJ(aweme, str) && !PhotosService.LIZIZ.LJJIJIIJIL(aweme)) || C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        int[] iArr = LongPressLockBlockListSetting.LIZ;
        if (aweme != null) {
            aweme.getAwemeType();
            if (ArraysKt___ArraysKt.contains((int[]) LongPressLockBlockListSetting.LIZIZ.getValue(), aweme.getAwemeType())) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        if (FeedPinchService.INSTANCE.getSpeedService().LIZJ(aweme, str)) {
            return false;
        }
        if (aweme != null && (aweme.getAwemeType() == 108 || aweme.isMeteor())) {
            return false;
        }
        MomentService momentService = MomentService.INSTANCE;
        if (momentService.LJJJI().LJI(aweme) || momentService.LJIILLIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme, String str) {
        if (FeedPinchService.INSTANCE.getSpeedService().LJIILIIL(aweme, str) || C21629519e6.LJJIJL(aweme)) {
            return false;
        }
        if (aweme != null && (aweme.getAwemeType() == 108 || aweme.getAwemeType() == 68)) {
            return false;
        }
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(aweme)) {
            return false;
        }
        if ((aweme != null && aweme.isMeteor()) || MomentService.INSTANCE.LJJJI().LJI(aweme) || PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return false;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJIILIIL(aweme)) {
            return false;
        }
        return true;
    }
}
