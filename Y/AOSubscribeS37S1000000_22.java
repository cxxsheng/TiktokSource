package Y;

import X.C1606010rmm;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AOSubscribeS37S1000000_22 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Object> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS37S1000000_22(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS37S1000000_22 aOSubscribeS37S1000000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(aOSubscribeS37S1000000_22.s0);
    }

    public static final void subscribe$1(AOSubscribeS37S1000000_22 aOSubscribeS37S1000000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(aOSubscribeS37S1000000_22.s0);
    }

    public static final void subscribe$2(AOSubscribeS37S1000000_22 aOSubscribeS37S1000000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        if (iHostLiveOpenPlatformLJIJJ != null) {
            iHostLiveOpenPlatformLJIJJ.preloadMiniGame(aOSubscribeS37S1000000_22.s0);
        }
    }

    public static final void subscribe$3(AOSubscribeS37S1000000_22 aOSubscribeS37S1000000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        if (iHostLiveOpenPlatformLJIJJ != null) {
            iHostLiveOpenPlatformLJIJJ.preloadMiniGame(aOSubscribeS37S1000000_22.s0);
        }
    }

    public static final void subscribe$4(AOSubscribeS37S1000000_22 aOSubscribeS37S1000000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        if (iHostLiveOpenPlatformLJIJJ != null) {
            iHostLiveOpenPlatformLJIJJ.preloadMiniGame(aOSubscribeS37S1000000_22.s0);
        }
    }
}
