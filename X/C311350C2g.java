package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0C2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311350C2g {
    public static final boolean LIZ = ((Boolean) C0Q6W.LJJZ.getValue(null, C0Q6W.LIZ[70])).booleanValue();
    public static final boolean LIZIZ = C0Q6W.LJJII();
    public static C311320C2d LIZJ;
    public static InterfaceC1591810rPs LIZLLL;
    public static String LJ;

    @JvmStatic
    public static final KtvSingMode LIZ() {
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
            return interfaceC1162204ZtHl1.getValue();
        }
        return null;
    }

    @JvmStatic
    public static final AvatarGender LIZJ() {
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getGender() == 2) {
            return AvatarGender.Female;
        }
        return AvatarGender.Male;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        KtvSingMode value;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
            value = interfaceC1162204ZtHl1.getValue();
        } else {
            value = null;
        }
        if (value == KtvSingMode.VIDEO) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final List LIZIZ(IRoom iRoom, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(VideoShowMode.VIDEO);
            if (C309430Bxq.LJJJJL(iRoom, z, z2)) {
                arrayList.add(VideoShowMode.DIGIT_AVATAR);
            }
        } else {
            arrayList.add(VideoShowMode.AUDIO);
            if (VideoCameraABUtils.isSupportCamera(z, C0C58.LJIIL().LJJIIZ) && LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() && !LinkPanelUtilKt.LJIILIIL(null)) {
                arrayList.add(VideoShowMode.VIDEO);
            }
            if (C309430Bxq.LJJJJL(iRoom, z, z2)) {
                arrayList.add(VideoShowMode.DIGIT_AVATAR);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSupportedVideoShowMode ");
        sb.append(arrayList);
        ALogger.d("KtvDigitAvatar", StringBuilderCache.release(sb));
        return arrayList;
    }
}
