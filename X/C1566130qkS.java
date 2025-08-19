package X;

import Y.AObjectS168S0100000_31;
import android.content.Context;
import android.media.MediaPlayer;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.AnimationContainerLoadStatus;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566130qkS {
    public final Context LIZ;
    public final C1566260qkf LIZIZ;
    public final Map<String, MediaPlayer> LIZJ;
    public C1572910qvO LIZLLL;
    public final AObjectS168S0100000_31 LJ;
    public IRifleContainerViewHandler LJFF;
    public C1673740tY1 LJI;
    public final AObjectS168S0100000_31 LJII;
    public final AObjectS168S0100000_31 LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public IRifleContainerViewHandler LJIIJ;
    public AnimationContainerLoadStatus LJIIJJI;
    public String LJIIL;

    public final void LIZIZ() {
        try {
            for (MediaPlayer mediaPlayer : ((LinkedHashMap) this.LIZJ).values()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
                mediaPlayer.release();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ly.car.mixcard.pre.InteractivePresenter", "releaseMediaPlayers", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((LinkedHashMap) this.LIZJ).clear();
    }

    public static List LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1510080pI3(providerFactory));
        arrayList.add(new C1509350pGs(providerFactory));
        arrayList.add(new C1566140qkT(providerFactory));
        arrayList.add(new C1566150qkU(providerFactory));
        arrayList.add(new C1566110qkQ(providerFactory));
        arrayList.add(new C1509280pGl(providerFactory));
        return arrayList;
    }

    public C1566130qkS(Context context, C1566260qkf c1566260qkf) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c1566260qkf;
        this.LIZJ = new LinkedHashMap();
        this.LJ = new AObjectS168S0100000_31(this, 31);
        this.LJII = new AObjectS168S0100000_31(this, 33);
        this.LJIIIIZZ = new AObjectS168S0100000_31(this, 32);
        this.LJIIJJI = AnimationContainerLoadStatus.INIT;
        this.LJIIL = "";
    }

    public final void LIZJ(String str, String str2, String str3, Map<String, Object> map) {
        C1566190qkY c1566190qkY;
        C1566260qkf c1566260qkf = this.LIZIZ;
        if (c1566260qkf != null && (c1566190qkY = c1566260qkf.g) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c1566190qkY.LIZJ);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            C1566250qke c1566250qke = c1566190qkY.LIZ;
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, str2, c1566250qke.LIZJ, c1566250qke.LIZLLL, String.valueOf(c1566250qke.LJ), null);
            c19818112ZcLIZ.LIZLLL(str3, "refer");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str3)) {
                c19818112ZcLIZ.LIZJ(str3, "sub_refer");
            }
            c19818112ZcLIZ.LIZ(linkedHashMap);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
