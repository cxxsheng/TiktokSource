package X;

import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.media.AudioManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPS, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EPS {
    public final InterfaceC1591810rPs LIZ;
    public final C0CBI LIZIZ;
    public final LifecycleOwner LIZJ;
    public final AudioManager LIZLLL;
    public int LJ;
    public final int LJFF;
    public float LJI;
    public final CompositeDisposable LJII;
    public boolean LJIIIIZZ;

    public final void LIZJ() {
        CompositeDisposable compositeDisposable = this.LJII;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.LJIIIIZZ = false;
    }

    public final boolean LIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        InterfaceC1591810rPs interfaceC1591810rPs = this.LIZ;
        if (interfaceC1591810rPs != null && (interfaceC1162204ZtUa = interfaceC1591810rPs.Ua()) != null && interfaceC1162204ZtUa.getValue().booleanValue()) {
            return true;
        }
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.LIZ;
        if (interfaceC1591810rPs2 != null && (interfaceC1162204ZtBb = interfaceC1591810rPs2.bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        float f;
        if (!((Boolean) C0Q6W.d1.getValue(null, C0Q6W.LIZ[339])).booleanValue()) {
            return;
        }
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZLLL, 3);
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.LIZLLL, 3);
        if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume > 0) {
            f = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume / iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        } else {
            f = 0.0f;
        }
        this.LJI = f;
    }

    public final void LIZIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        Observable<Boolean> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        Disposable disposableLIZ2;
        if (!((Boolean) C0Q6W.d1.getValue(null, C0Q6W.LIZ[339])).booleanValue() || this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        if (!LIZ()) {
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.LIZLLL, 0);
            float f = this.LJI;
            if (f > 0.0f) {
                int i = (int) (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume * f);
                if (i <= iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume) {
                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = i;
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZLLL, 0) <= iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume) {
                    if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(this.LIZLLL, 0, iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume, 0);
                    }
                    this.LJI = 0.0f;
                }
            } else {
                this.LJI = 0.0f;
            }
        }
        this.LJII.add(((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(AnonymousClass0774.class).as(C1634230sWI.LJFF(this.LIZJ))).LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 93), 42)));
        InterfaceC1591810rPs interfaceC1591810rPs = this.LIZ;
        if (interfaceC1591810rPs != null && (interfaceC1162204ZtUa = interfaceC1591810rPs.Ua()) != null && (observableOnValueChanged2 = interfaceC1162204ZtUa.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(C1634230sWI.LJFF(this.LIZJ))) != null && (disposableLIZ2 = interfaceC918970Zue2.LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 91), 42))) != null) {
            this.LJII.add(disposableLIZ2);
        }
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.LIZ;
        if (interfaceC1591810rPs2 != null && (interfaceC1162204ZtBb = interfaceC1591810rPs2.bb()) != null && (observableOnValueChanged = interfaceC1162204ZtBb.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this.LIZJ))) != null && (disposableLIZ = interfaceC918970Zue.LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 92), 42))) != null) {
            this.LJII.add(disposableLIZ);
        }
    }

    public C1EPS(Context context, InterfaceC1591810rPs interfaceC1591810rPs, C0CBI c0cbi, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = interfaceC1591810rPs;
        this.LIZIZ = c0cbi;
        this.LIZJ = lifecycleOwner;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.LIZLLL = (AudioManager) systemService;
        this.LJ = 100;
        this.LJFF = ((Number) C0Q6W.e1.getValue(null, C0Q6W.LIZ[340])).intValue();
        this.LJII = new CompositeDisposable();
    }
}
