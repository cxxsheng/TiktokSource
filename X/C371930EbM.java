package X;

import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.base.LiveCoreSDKData;
import com.bytedance.kmp.live.bean.base.StreamUrl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371930EbM {
    public static final String LIZIZ(Room room) {
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PullData pullData;
        LiveCoreSDKData.Options options;
        LiveCoreSDKData.Quality quality;
        Intrinsics.checkNotNullParameter(room, "<this>");
        StreamUrl streamUrl = room.LJIIJJI;
        if (streamUrl == null || (liveCoreSDKData = streamUrl.LJIILL) == null || (pullData = liveCoreSDKData.LIZ) == null || (options = pullData.LIZIZ) == null || (quality = options.LIZ) == null) {
            return null;
        }
        return quality.LJ;
    }

    public static final String LIZ(Room room) {
        LiveCoreSDKData.PullData pullData;
        StreamUrl.OpenStreamUrlEncrypt openStreamUrlEncrypt;
        Intrinsics.checkNotNullParameter(room, "<this>");
        StreamUrl streamUrl = room.LJIIJJI;
        if (streamUrl == null) {
            return null;
        }
        if (streamUrl.LIZ != null) {
            StreamUrl streamUrl2 = room.LJIIJJI;
            if (streamUrl2 == null || (openStreamUrlEncrypt = streamUrl2.LIZ) == null) {
                return null;
            }
            return openStreamUrlEncrypt.LIZLLL;
        }
        StreamUrl streamUrl3 = room.LJIIJJI;
        if (streamUrl3 == null) {
            return null;
        }
        StreamUrl.OpenStreamUrlEncrypt openStreamUrlEncrypt2 = streamUrl3.LIZ;
        if (openStreamUrlEncrypt2 != null) {
            return openStreamUrlEncrypt2.LIZLLL;
        }
        LiveCoreSDKData liveCoreSDKData = streamUrl3.LJIILL;
        if (liveCoreSDKData == null || (pullData = liveCoreSDKData.LIZ) == null) {
            return null;
        }
        return pullData.LIZJ;
    }
}
