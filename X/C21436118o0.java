package X;

import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21436118o0 {
    @JvmStatic
    public static IRewardCompleteListener.RewardCompleteParams LIZ(int i, int i2, C21433118nW c21433118nW, VideoCacheModel videoCacheModel) throws NumberFormatException {
        IRewardCompleteListener.RewardCompleteParams rewardCompleteParams = new IRewardCompleteListener.RewardCompleteParams(i, i2);
        if (c21433118nW != null) {
            int i3 = c21433118nW.LIZLLL - 1;
            c21433118nW.LIZ();
            c21433118nW.LIZIZ();
            if (videoCacheModel != null) {
                videoCacheModel.getCurrentNextRewardContext();
            }
            ((ConcurrentHashMap) c21433118nW.LIZ).get("rit");
            C21436218o1 c21436218o1 = new C21436218o1(i3);
            if (videoCacheModel != null) {
                videoCacheModel.getCurrentNextRewardContext();
            }
            rewardCompleteParams.LIZLLL = c21436218o1;
        }
        if (videoCacheModel != null) {
            videoCacheModel.getShowTimes();
            rewardCompleteParams.LJFF = videoCacheModel.getShowTimesWithoutChangeAd();
        }
        return rewardCompleteParams;
    }
}
