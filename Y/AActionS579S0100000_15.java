package Y;

import X.C0P9S;
import X.C0PS0;
import X.C650550PWw;
import X.C650560PWx;
import X.InterfaceC647670PLu;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentSingerScoreFinishFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.live.livelink.kmp.impl.base.thread.TaskExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import io.reactivex.functions.Action;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AActionS579S0100000_15 implements Action {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void run$13(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((Function0) aActionS579S0100000_15.l0).invoke();
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public static final void run$5(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((KSongOrderSongDialog) aActionS579S0100000_15.l0).dismissDialog();
    }

    public static final void run$6(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((KtvComponentSingerScoreFinishFragment) aActionS579S0100000_15.l0).dismissAllowingStateLoss();
    }

    public static final void run$9(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((Set) aActionS579S0100000_15.l0).clear();
    }

    public static final void run$1(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((InterfaceC647670PLu) aActionS579S0100000_15.l0).LIZ(1);
    }

    public static final void run$2(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((IInputVideoStream) aActionS579S0100000_15.l0).stop();
        ((IInputVideoStream) aActionS579S0100000_15.l0).release();
    }

    public static final void run$0(AActionS579S0100000_15 aActionS579S0100000_15) {
        ALogger.i("LiveProDualDeviceStatusWidget", "real destroy");
        ((InterfaceC647670PLu) aActionS579S0100000_15.l0).LIZ(0);
        ((InterfaceC647670PLu) aActionS579S0100000_15.l0).onDestroy();
    }

    public static final void run$3(AActionS579S0100000_15 aActionS579S0100000_15) {
        ((HSImageView) aActionS579S0100000_15.l0).setVisibility(8);
        UtilityKotlinExtentionsKt.removeFromParent((HSImageView) aActionS579S0100000_15.l0);
    }

    public static final void run$7(AActionS579S0100000_15 aActionS579S0100000_15) {
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel = (KtvPreviewSongsViewModel) aActionS579S0100000_15.l0;
        int i = ktvPreviewSongsViewModel.c;
        for (int i2 = 0; i2 < i; i2++) {
            if (!ktvPreviewSongsViewModel.f6731m.isEmpty()) {
                ktvPreviewSongsViewModel.f6731m.removeFirst();
            }
        }
    }

    public static final void run$10(AActionS579S0100000_15 aActionS579S0100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCleared ;; ");
        sb.append(((C0PS0) aActionS579S0100000_15.l0).getClass().getSimpleName());
        sb.append(" ;; ");
        sb.append(((C0PS0) aActionS579S0100000_15.l0).hashCode());
        ALogger.i("OrderedSongDataContext", StringBuilderCache.release(sb));
        ((C0PS0) aActionS579S0100000_15.l0).b.clear();
    }

    public static final void run$11(AActionS579S0100000_15 aActionS579S0100000_15) {
        InterfaceC650530PWu interfaceC650530PWu = ((C650560PWx) aActionS579S0100000_15.l0).b;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.clearData();
        }
        InterfaceC651310PZu interfaceC651310PZu = ((C650560PWx) aActionS579S0100000_15.l0).c;
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.clearData();
        }
        C650560PWx c650560PWx = (C650560PWx) aActionS579S0100000_15.l0;
        c650560PWx.b = null;
        c650560PWx.c = null;
        c650560PWx.d.clear();
    }

    public static final void run$12(AActionS579S0100000_15 aActionS579S0100000_15) {
        InterfaceC650530PWu interfaceC650530PWu = ((C650550PWw) aActionS579S0100000_15.l0).b;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.clearData();
        }
        InterfaceC651310PZu interfaceC651310PZu = ((C650550PWw) aActionS579S0100000_15.l0).c;
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.clearData();
        }
        C650550PWw c650550PWw = (C650550PWw) aActionS579S0100000_15.l0;
        c650550PWw.b = null;
        c650550PWw.c = null;
        c650550PWw.d.clear();
    }

    public static final void run$4(AActionS579S0100000_15 aActionS579S0100000_15) {
        InterfaceC650530PWu interfaceC650530PWu = ((SoloKtvTuningDataContext) aActionS579S0100000_15.l0).b;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.clearData();
        }
        InterfaceC651310PZu interfaceC651310PZu = ((SoloKtvTuningDataContext) aActionS579S0100000_15.l0).c;
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.clearData();
        }
        SoloKtvTuningDataContext soloKtvTuningDataContext = (SoloKtvTuningDataContext) aActionS579S0100000_15.l0;
        soloKtvTuningDataContext.b = null;
        soloKtvTuningDataContext.c = null;
        soloKtvTuningDataContext.d.clear();
    }

    public static final void run$8(AActionS579S0100000_15 aActionS579S0100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((TaskExecutor) aActionS579S0100000_15.l0);
        sb.append(" delay shutdown");
        C0P9S.LIZJ("TaskExecutor", StringBuilderCache.release(sb));
        ((TaskExecutor) aActionS579S0100000_15.l0).LJFF.dispose();
        ((TaskExecutor) aActionS579S0100000_15.l0).LJFF.clear();
        ((TaskExecutor) aActionS579S0100000_15.l0).LIZLLL.clear();
    }

    public AActionS579S0100000_15(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AActionS579S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
