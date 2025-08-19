package X;

import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21432218nN {
    public static final C21433118nW LIZJ(AdJs2NativeParams adJs2NativeParams) {
        Intrinsics.checkNotNullParameter(adJs2NativeParams, "<this>");
        return adJs2NativeParams.getRewardOneMoreFragmentListener().getRewardOnceMoreAdParams();
    }

    public static final INextRewardListener.RequestParams LIZIZ(AdJs2NativeParams adJs2NativeParams) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(adJs2NativeParams, "<this>");
        C21433118nW c21433118nWLIZJ = LIZJ(adJs2NativeParams);
        if (c21433118nWLIZJ == null) {
            return null;
        }
        int i = c21433118nWLIZJ.LIZLLL - 1;
        c21433118nWLIZJ.LIZ();
        c21433118nWLIZJ.LIZIZ();
        INextRewardListener.RequestParams requestParams = new INextRewardListener.RequestParams(i);
        ((ConcurrentHashMap) c21433118nWLIZJ.LIZ).get("rit");
        return requestParams;
    }

    public static final INextRewardListener.IRequestNextInspireCallback LIZ(AdJs2NativeParams adJs2NativeParams, VideoCacheModel videoCacheModel) {
        INextRewardListener nextRewardListener;
        INextRewardListener.RequestParams requestParamsLIZIZ;
        Intrinsics.checkNotNullParameter(adJs2NativeParams, "<this>");
        if (videoCacheModel != null && (nextRewardListener = videoCacheModel.getNextRewardListener()) != null && (requestParamsLIZIZ = LIZIZ(adJs2NativeParams)) != null) {
            return nextRewardListener.getNextInspireCallback(requestParamsLIZIZ);
        }
        return null;
    }
}
