package X;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZXB {
    public static int LIZ(IBaseStreamUrl streamUrl, String resolutionSdkKey) {
        List<? extends IQuality> qualityList;
        String sdkKey;
        Object next;
        int level;
        String sdkKey2;
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(resolutionSdkKey, "resolutionSdkKey");
        List<? extends IQuality> qualityList2 = streamUrl.getQualityList();
        Object obj = null;
        if (qualityList2 != null) {
            Iterator<T> it = qualityList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IQuality iQuality = (IQuality) next;
                    if (iQuality != null) {
                        sdkKey2 = iQuality.getSdkKey();
                    } else {
                        sdkKey2 = null;
                    }
                    if (Intrinsics.areEqual(sdkKey2, resolutionSdkKey)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IQuality iQuality2 = (IQuality) next;
            if (iQuality2 != null && (level = iQuality2.getLevel()) != 0) {
                return level;
            }
        }
        ILiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        if (liveCoreSDKData != null && (qualityList = liveCoreSDKData.getQualityList()) != null) {
            Iterator<T> it2 = qualityList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                IQuality iQuality3 = (IQuality) next2;
                if (iQuality3 != null) {
                    sdkKey = iQuality3.getSdkKey();
                } else {
                    sdkKey = null;
                }
                if (Intrinsics.areEqual(sdkKey, resolutionSdkKey)) {
                    obj = next2;
                    break;
                }
            }
            IQuality iQuality4 = (IQuality) obj;
            if (iQuality4 != null) {
                return iQuality4.getLevel();
            }
        }
        return 0;
    }
}
