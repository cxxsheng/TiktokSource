package com.bytedance.android.livesdk.chatroom.broadcast.startlive;

import X.C630130Ogq;
import X.C631570OjA;
import X.C638280Otz;
import X.InterfaceC1449330ni4;
import X.InterfaceC1485280oe3;
import X.InterfaceC638250Otw;
import X.InterfaceC639450Ovs;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class StartLivePageListener extends C638280Otz {
    public final InterfaceC638250Otw a;
    public final Lazy b;

    public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(244342287);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void Q1() {
        this.a.Q1();
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void onCloseButtonClick() {
        this.a.xG(null);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final InterfaceC1449330ni4 s1() {
        return (C631570OjA) this.b.getValue();
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void T() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            new CameraDirtyCheckController(liveStream, "live_take_page").LIZJ("live_take_page");
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJJJLL() {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.LJI();
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.setEffect("");
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJJJZI() {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.composerSetMode(1, 0);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerSetMode(1, 0);
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void MI(Map<String, String> map) {
        this.a.xG(map);
    }

    public StartLivePageListener(InterfaceC638250Otw broadcastProvider) {
        Intrinsics.checkNotNullParameter(broadcastProvider, "broadcastProvider");
        this.a = broadcastProvider;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 255));
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void LJJLIIJ(int i) {
        if (i == 0) {
            InterfaceC639450Ovs liveStream = this.a.getLiveStream();
            if (liveStream != null) {
                LIZ(liveStream, 2);
                return;
            }
            return;
        }
        InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
        if (liveStream2 == null) {
            return;
        }
        LIZ(liveStream2, i);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJIIJ(String[] strArr) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.composerRemoveNodes(strArr, strArr.length);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerRemoveNodes(strArr, strArr.length);
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJIJIL(String[] strArr) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.composerSetNodes(strArr, strArr.length);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerSetNodes(strArr, strArr.length);
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJLIIIJJI(String str, String str2) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.setCustomEffect(str, str2);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 != null && (liveCore = liveStream3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.setCustomEffect(str, str2);
        }
        return -1;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void G0(String str, boolean z) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        HSImageView hSImageViewY0 = this.a.y0();
        if (hSImageViewY0 == null) {
            return;
        }
        if (z) {
            hSImageViewY0.setImageAlpha(255);
            hSImageViewY0.setVisibility(0);
            float screenWidth = UIUtils.getScreenWidth(hSImageViewY0.getContext()) / UIUtils.getScreenHeight(hSImageViewY0.getContext());
            if (!TextUtils.isEmpty(str)) {
                hSImageViewY0.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0860af);
                ImageLoader.LJIIJ(hSImageViewY0, str);
                return;
            }
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && currentUser.getAvatarMedium() != null) {
                ImageLoader.LJIIIZ(hSImageViewY0, interfaceC1485280oe3User.getCurrentUser().getAvatarMedium(), new LiveBlurProcessor(5, screenWidth, null));
                return;
            } else {
                hSImageViewY0.setVisibility(0);
                hSImageViewY0.setImageAlpha(0);
                return;
            }
        }
        hSImageViewY0.setVisibility(0);
        hSImageViewY0.setImageAlpha(0);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && liveStream.LJIJJ()) {
            InterfaceC639450Ovs liveStream2 = this.a.getLiveStream();
            if (liveStream2 != null && (effect = liveStream2.getEffect()) != null) {
                effect.sendEffectMsg(i, i2, i3, str);
                return;
            }
            return;
        }
        InterfaceC639450Ovs liveStream3 = this.a.getLiveStream();
        if (liveStream3 == null || (liveCore = liveStream3.getLiveCore()) == null || (videoFilterMgr = liveCore.getVideoFilterMgr()) == null) {
            return;
        }
        videoFilterMgr.sendEffectMsg(i, i2, i3, str);
    }
}
