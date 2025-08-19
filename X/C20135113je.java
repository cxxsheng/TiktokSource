package X;

import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.BlockMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.LoadMoreMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20135113je implements InterfaceC19892912lg, InterfaceC20134313jW {
    public static boolean LIZIZ;
    public static InterfaceC20134313jW LJ;
    public static final C20135113je LIZ = new C20135113je();
    public static BlockType LIZJ = BlockType.Unblock;
    public static final QArchLiveData<Boolean> LIZLLL = new QArchLiveData<>();

    @Override // X.InterfaceC19892912lg
    public final QArchLiveData<Boolean> LIZLLL() {
        return LIZLLL;
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZ() {
        int i = BlockMonitor.LIZIZ;
        Disposable disposable = BlockMonitor.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC19892912lg
    public final boolean LJ() {
        if (!LIZIZ || TTNetInit.getEffectiveConnectionType() > 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19892912lg
    public final void LJI() {
        Lazy lazy = LoadMoreMonitor.LIZ;
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        Disposable disposable = LoadMoreMonitor.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LoadMoreMonitor.LIZIZ = ((Observable) LoadMoreMonitor.LIZ.getValue()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS924S0100000_40(this, 100), 57));
    }

    @Override // X.InterfaceC19892912lg
    public final void LJIIIIZZ(InterfaceC20134313jW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJ = listener;
    }

    @Override // X.InterfaceC19892912lg
    public final void onRenderFirstFrame(String str) {
        if (TextUtils.isEmpty(str) || LIZJ == BlockType.BlockTimeOutOfRange) {
            return;
        }
        reset(str);
    }

    @Override // X.InterfaceC19892912lg
    public final void reset(String str) {
        LIZJ = BlockType.Unblock;
        LIZIZ = false;
        if (str != null) {
            int i = BlockMonitor.LIZIZ;
            BlockMonitor.LIZ = System.currentTimeMillis();
            BlockMonitor.LIZIZ = 0;
            C20135313jg.LIZ = 0;
            Lazy lazy = LoadMoreMonitor.LIZ;
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void onPlayPrepare(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        int i = C20135313jg.LIZ;
        if (i == 0) {
            C20135313jg.LIZIZ = System.currentTimeMillis();
        } else if (i >= 3 && System.currentTimeMillis() - C20135313jg.LIZIZ >= PageSessionHandleDelay.DEFAULT) {
            LJFF(BlockType.PrepareButNotRendered, true);
        }
        C20135313jg.LIZ++;
        Lazy lazy = LoadMoreMonitor.LIZ;
        int i2 = BlockMonitor.LIZIZ;
        BlockMonitor.LIZ = System.currentTimeMillis();
        BlockMonitor.LIZIZ = 0;
        BlockMonitor.LIZ(str, this);
    }

    @Override // X.InterfaceC20134313jW
    public final void LJFF(BlockType blockType, boolean z) {
        InterfaceC20135413jh interfaceC20135413jh;
        InterfaceC20134313jW interfaceC20134313jW;
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        if (!z) {
            return;
        }
        LIZJ = blockType;
        LIZIZ = true;
        if (TTNetInit.getEffectiveConnectionType() <= 3 && NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext()) && (interfaceC20134313jW = LJ) != null) {
            interfaceC20134313jW.LJFF(LIZJ, z);
        }
        if (LIZIZ && TTNetInit.getEffectiveConnectionType() <= 3 && (interfaceC20135413jh = C20135213jf.LIZ().a) != null) {
            C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
            if (C19576411bj.LIZ != 0) {
                c20135513ji.LIZ(false);
            }
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZJ(long j, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BlockMonitor.LIZIZ(j, this);
    }

    @Override // X.InterfaceC19892912lg
    public final void LJII(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i = BlockMonitor.LIZIZ;
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        if (z) {
            System.currentTimeMillis();
            BlockMonitor.LIZ(str, this);
        } else {
            Disposable disposable = BlockMonitor.LIZLLL;
            if (disposable == null) {
                return;
            }
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }
}
