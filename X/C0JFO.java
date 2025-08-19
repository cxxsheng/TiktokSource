package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.utils.LogUtil;
import com.minigame.merge.miniapphost.starksdk.modules.GridGamePanelModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AccountModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AndroidNativeInfoModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AndroidUIModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.AuthenticateRealNameModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloseModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloudGameModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloudStorageModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CreateInvitePanelModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.DyCloudModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameAdvertisingModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameRecorderModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GoldCoinModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GroupModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MiscModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MonitorModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NavigateGameModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NetworkModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.PayModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.RTCEngineModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.RankModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.SCAuthorizeModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ScCommonModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ScreenModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ShareModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.StaticsModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.SubscribeModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.SystemModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.VersionsModule;

/* renamed from: X.0JFO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JFO {
    public static boolean LIZ;
    public static StaticsModule LIZIZ;
    public static MonitorModule LIZJ;
    public static GameAdvertisingModule LIZLLL;
    public static MiscModule LJ;
    public static GameRecorderModule LJFF;
    public static VersionsModule LJI;
    public static AndroidUIModule LJII;
    public static ShareModule LJIIIIZZ;
    public static AccountModule LJIIIZ;
    public static PayModule LJIIJ;
    public static CloseModule LJIIJJI;
    public static NetworkModule LJIIL;
    public static ScCommonModule LJIILIIL;
    public static RTCEngineModule LJIILJJIL;
    public static SCAuthorizeModule LJIILL;
    public static SystemModule LJIILLIIL;
    public static AndroidNativeInfoModule LJIIZILJ;
    public static RankModule LJIJ;
    public static CloudStorageModule LJIJI;
    public static GridGamePanelModule LJIJJ;
    public static GroupModule LJIJJLI;
    public static ScreenModule LJIL;
    public static DyCloudModule LJJ;
    public static SubscribeModule LJJI;
    public static GoldCoinModule LJJIFFI;
    public static CloudGameModule LJJII;
    public static AuthenticateRealNameModule LJJIII;
    public static NavigateGameModule LJJIIJ;
    public static CreateInvitePanelModule LJJIIJZLJL;
    public static boolean LJJIIZ;
    public static boolean LJJIIZI;

    public static GridGamePanelModule LIZJ() {
        return LJIJJ;
    }

    public static MiscModule LIZLLL() {
        return LJ;
    }

    public static NetworkModule LJ() {
        return LJIIL;
    }

    public static RankModule LJFF() {
        return LJIJ;
    }

    public static PayModule LJII() {
        return LJIIJ;
    }

    public static VersionsModule LJIIIIZZ() {
        return LJI;
    }

    public static SubscribeModule LJIIIZ() {
        return LJJI;
    }

    public static AccountModule LIZ(BdpAppContext bdpAppContext) {
        if (LJIIIZ == null) {
            LJIIIZ = new AccountModule(bdpAppContext);
        }
        return LJIIIZ;
    }

    public static GameAdvertisingModule LIZIZ(BdpAppContext bdpAppContext) {
        if (LIZLLL == null) {
            LIZLLL = new GameAdvertisingModule(bdpAppContext);
        }
        return LIZLLL;
    }

    public static ScCommonModule LJI(BdpAppContext bdpAppContext) {
        if (LJIILIIL == null) {
            LJIILIIL = new ScCommonModule(bdpAppContext);
        }
        return LJIILIIL;
    }

    public static void LJIIJ(Activity activity, BdpAppContext bdpAppContext, InterfaceC494530JKu interfaceC494530JKu) {
        synchronized (C0JFO.class) {
            if (LJJIIZ) {
                return;
            }
            LIZ = true;
            LJJIIZ = true;
            LJIIJJI(activity, bdpAppContext, interfaceC494530JKu);
        }
    }

    public static void LJIIJJI(Activity activity, BdpAppContext bdpAppContext, InterfaceC494530JKu interfaceC494530JKu) {
        LogUtil.DEBUG = false;
        LJ = new MiscModule(activity, bdpAppContext, LJIIJJI, LJFF, interfaceC494530JKu);
        LJI = new VersionsModule(activity, bdpAppContext);
        UNBridge.registerBridgeInterceptor(new C0JM3(bdpAppContext));
        if (LIZIZ == null) {
            LIZIZ = new StaticsModule(bdpAppContext);
        }
        UNBridge.registerModule(LIZIZ);
        UNBridge.registerModule(LIZIZ(bdpAppContext));
        UNBridge.registerModule(LJ);
        UNBridge.registerModule(LJI);
        if (LIZ) {
            LJFF = new GameRecorderModule(activity, bdpAppContext);
            LJII = new AndroidUIModule(activity);
            LJIIIIZZ = new ShareModule(activity, bdpAppContext);
            LJIIIZ = new AccountModule(bdpAppContext);
            LJIIJ = new PayModule(bdpAppContext);
            LJIIJJI = new CloseModule(bdpAppContext);
            LJJIIJ = new NavigateGameModule(activity, bdpAppContext);
            if (LJIILIIL == null) {
                LJIILIIL = new ScCommonModule(bdpAppContext);
            }
            LJIIL = new NetworkModule(bdpAppContext);
            LJIILLIIL = new SystemModule(bdpAppContext);
            LJIIZILJ = new AndroidNativeInfoModule(bdpAppContext);
            LJIILJJIL = new RTCEngineModule(bdpAppContext);
            LJIILL = new SCAuthorizeModule(bdpAppContext);
            LJJIIJZLJL = new CreateInvitePanelModule(bdpAppContext);
            LJIJ = new RankModule(bdpAppContext);
            LJIJJ = new GridGamePanelModule(bdpAppContext);
            LJIJI = new CloudStorageModule(bdpAppContext);
            LJIJJLI = new GroupModule(bdpAppContext);
            LJIL = new ScreenModule(bdpAppContext);
            LJJ = new DyCloudModule(bdpAppContext);
            LJJI = new SubscribeModule(bdpAppContext);
            LJJIFFI = new GoldCoinModule(bdpAppContext);
            LJJIII = new AuthenticateRealNameModule(bdpAppContext);
            LJJII = new CloudGameModule(bdpAppContext);
            UNBridge.registerModule(LJFF);
            UNBridge.registerModule(LJII);
            UNBridge.registerModule(LJIIIIZZ);
            UNBridge.registerModule(LJIIIZ);
            UNBridge.registerModule(LJIIJ);
            UNBridge.registerModule(LJIIJJI);
            UNBridge.registerModule(LJJIIJ);
            UNBridge.registerModule(LJIILIIL);
            UNBridge.registerModule(LJIIL);
            UNBridge.registerModule(LJIILLIIL);
            UNBridge.registerModule(LJIIZILJ);
            UNBridge.registerModule(LJIILJJIL);
            UNBridge.registerModule(LJIILL);
            UNBridge.registerModule(LJJIIJZLJL);
            UNBridge.registerModule(LJIJ);
            UNBridge.registerModule(LJIJJ);
            UNBridge.registerModule(LJIJI);
            UNBridge.registerModule(LJIJJLI);
            UNBridge.registerModule(LJIL);
            UNBridge.registerModule(LJJ);
            UNBridge.registerModule(LJJI);
            UNBridge.registerModule(LJJIFFI);
            UNBridge.registerModule(LJJIII);
            UNBridge.registerModule(LJJII);
        }
        UNBridge.setCheckParamNull(false);
    }
}
