package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import java.util.List;

/* renamed from: X.0Bu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307070Bu2 implements InterfaceC271210AdI {
    public static void LJJIJIIJIL(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.M();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.M();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1201650765);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.M();
    }

    @Override // X.InterfaceC271200AdH
    public final InterfaceC639450Ovs getLiveStream() {
        InterfaceC295540BbR.S3.getClass();
        InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
        if (interfaceC295540BbRLIZ != null) {
            return interfaceC295540BbRLIZ.Qa();
        }
        InterfaceC307050Bu0.T3.getClass();
        InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
        if (interfaceC307050Bu0LIZ != null) {
            return interfaceC307050Bu0LIZ.getLiveStream();
        }
        return null;
    }

    public final boolean LJJIJL() {
        InterfaceC295540BbR.S3.getClass();
        if (C297010Bdo.LIZ() != null) {
            if (C297010Bdo.LIZ().LLILLIZIL() != 0) {
                return true;
            }
            return false;
        }
        InterfaceC307050Bu0.T3.getClass();
        if (C307650Buy.LIZ() != null) {
            if (C307650Buy.LIZ().LLILLIZIL() != 0) {
                return true;
            }
            return false;
        }
        if (ServiceManager.getService(IPkAudienceLinkOutService.class) == null) {
            return false;
        }
        return ((IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)).isLinkAudience();
    }

    public static List<ILinkPlayerInfoBridge> LJJIJIL(boolean z) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        if (z) {
            InterfaceC295540BbR.S3.getClass();
            InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
            if (interfaceC295540BbRLIZ != null) {
                linkUserCenter = interfaceC295540BbRLIZ.getLinkUserCenter();
                if (linkUserCenter != null && !Lists.isEmpty(linkUserCenter.getOnlineUserList())) {
                    return linkUserCenter.getOnlineUserList();
                }
            }
        } else {
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ != null) {
                linkUserCenter = c0bznLIZ.getLinkUserCenter();
                if (linkUserCenter != null) {
                    return linkUserCenter.getOnlineUserList();
                }
            }
        }
        return null;
    }

    public final boolean LJJIJLIJ(IBaseUser iBaseUser, boolean z) {
        if (!LJJIL(z, iBaseUser)) {
            return false;
        }
        if (z) {
            return true;
        }
        InterfaceC295540BbR.S3.getClass();
        InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
        if (interfaceC295540BbRLIZ != null) {
            return interfaceC295540BbRLIZ.isEngineOn();
        }
        InterfaceC307050Bu0.T3.getClass();
        InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
        if (interfaceC307050Bu0LIZ == null) {
            return false;
        }
        return interfaceC307050Bu0LIZ.isEngineOn();
    }

    public final boolean LJJIL(boolean z, IBaseUser iBaseUser) {
        List<ILinkPlayerInfoBridge> listLJJIJIL = LJJIJIL(z);
        if (iBaseUser != null && !Lists.isEmpty(listLJJIJIL)) {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : listLJJIJIL) {
                if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && iLinkPlayerInfoBridge.getUser().getIdString().equals(iBaseUser.getIdString())) {
                    return true;
                }
            }
        }
        return false;
    }
}
