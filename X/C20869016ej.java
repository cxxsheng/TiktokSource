package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS65S1100000_43;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20869016ej {
    public boolean LIZLLL;
    public String LJ;
    public String LJI;
    public Disposable LJIIIIZZ;
    public String LIZ = "";
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LJFF = -1;
    public long LJII = -1;
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 231));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 232));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 233));

    public final void LIZJ() {
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LJFF = -1L;
        this.LJI = null;
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZ() {
        C906330ZaG currentClient;
        if (C21000716zy.LIZ.LIZIZ().getEnable() && (currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient()) != null) {
            C906370ZaK c906370ZaKLIZLLL = currentClient.LIZLLL();
            if (Intrinsics.areEqual(c906370ZaKLIZLLL.LIZLLL().getValue(), Boolean.TRUE)) {
                this.LIZIZ = SystemClock.uptimeMillis();
            }
            if (!this.LIZLLL) {
                this.LIZLLL = true;
                MutableLiveData<String> seiUpdate = c906370ZaKLIZLLL.getSeiUpdate();
                if (seiUpdate != null) {
                    seiUpdate.observeForever((Observer) this.LJIIIZ.getValue());
                }
                MutableLiveData<Boolean> mutableLiveDataLIZLLL = c906370ZaKLIZLLL.LIZLLL();
                if (mutableLiveDataLIZLLL != null) {
                    mutableLiveDataLIZLLL.observeForever((Observer) this.LJIIJ.getValue());
                }
                MutableLiveData<Boolean> mutableLiveDataLIZJ = c906370ZaKLIZLLL.LIZJ();
                if (mutableLiveDataLIZJ != null) {
                    mutableLiveDataLIZJ.observeForever((Observer) this.LJIIJJI.getValue());
                }
            }
        }
    }

    public static boolean LIZLLL(String str) {
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(String str) {
        boolean z;
        long j = this.LJFF;
        long j2 = this.LIZJ;
        if (1 <= j2 && j2 <= j) {
            z = true;
        } else {
            z = false;
        }
        long j3 = 0;
        if (z) {
            if (Math.abs(j - j2) < C21000716zy.LIZ.LIZIZ().getDetectInterval()) {
                j3 = this.LIZJ - this.LIZIZ;
            }
            LJFF(str, j3);
            LIZJ();
            return;
        }
        long j4 = this.LIZIZ;
        if (1 <= j4 && j4 < j && j2 < 0) {
            this.LJI = str;
            return;
        }
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(this, str, 14), MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(261), 883));
    }

    public final void LJFF(String str, long j) {
        int iLIZJ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl0;
        String value;
        String requestId;
        String strValueOf;
        String strLIZ;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        String strG81;
        if (SystemClock.uptimeMillis() - this.LJII < C21000716zy.LIZ.LIZIZ().getSampleInterval()) {
            return;
        }
        HashMap map = new HashMap();
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        boolean zLIZ = C270180Abd.LIZ(iLIZJ, 4);
        String str2 = LiveAudienceAvatarConfig.DEFAULT;
        if (zLIZ) {
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ != null && (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1LJIIJ.LLLLLLLLL()) != null && (strG81 = interfaceC20882216grLLLLLLLLL.G81()) != null) {
                str2 = strG81;
            }
            map.put("live_source", str2);
        } else {
            InterfaceC20893416if interfaceC20893416ifLJIJJ = C20901916k2.LJIJJ();
            if (interfaceC20893416ifLJIJJ != null && (interfaceC1162204ZtAl0 = interfaceC20893416ifLJIJJ.Al0()) != null && (value = interfaceC1162204ZtAl0.getValue()) != null) {
                str2 = value;
            }
            map.put("live_source", str2);
        }
        InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
        String str3 = "";
        if (interfaceC20919816mvLJFF == null || (requestId = interfaceC20919816mvLJFF.getRequestId()) == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        map.put("channel_id", this.LIZ);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null && (strLIZ = c20900016jjLJJJJZI.LIZ()) != null) {
            str3 = strLIZ;
        }
        map.put("anchor_connect_status", str3);
        if (j >= 0) {
            strValueOf = String.valueOf(j);
        } else {
            strValueOf = "0";
        }
        map.put("connection_stuck_duration", strValueOf);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            this.LJII = SystemClock.uptimeMillis();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
