package com.aweme.im.platform.host.inner.business.format;

import X.InterfaceC1500105nI;
import X.InterfaceC1820250xMK;
import android.content.Context;
import com.bytedance.android.format.service.IFormatSDKService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FormatAbilityImpl implements InterfaceC1820250xMK {
    public static final FormatAbilityImpl LIZ = new FormatAbilityImpl();
    public static final ILiveOuterService LIZIZ = LiveOuterService.LLLLLLIL();

    @Override // X.InterfaceC1820250xMK
    public final boolean inFormatLiveRoom() {
        ILive live;
        IFormatSDKService formatSDKService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null && formatSDKService.inFormatLiveRoom()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1820250xMK
    public final boolean useNativeProfile() {
        ILive live;
        IFormatSDKService formatSDKService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null && formatSDKService.useNativeProfile()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1820250xMK
    public final boolean LIZJ() {
        ILive live;
        IFormatSDKService formatSDKService;
        InterfaceC1500105nI formatProfitService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null && (formatProfitService = formatSDKService.getFormatProfitService()) != null && formatProfitService.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1820250xMK
    public final void exitFormatLiveRoom(Function0<Unit> function0) {
        ILive live;
        IFormatSDKService formatSDKService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null) {
            formatSDKService.exitFormatLiveRoom(function0);
        }
    }

    @Override // X.InterfaceC1820250xMK
    public final void LIZIZ(Function0<Unit> function0) {
        ILive live;
        IFormatSDKService formatSDKService;
        InterfaceC1500105nI formatProfitService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (formatSDKService = live.getFormatSDKService()) != null && (formatProfitService = formatSDKService.getFormatProfitService()) != null) {
            formatProfitService.LIZIZ(new ALambdaS877S0100000_46(function0, (Function0<Unit>) 0));
        }
    }

    @Override // X.InterfaceC1820250xMK
    public final void launchUserProfile(String avatarUid, Context context, boolean z, HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IFormatSDKService formatSDKService = LIZIZ.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatSDKService.launchUserProfile(avatarUid, context, z, extra);
        }
    }
}
