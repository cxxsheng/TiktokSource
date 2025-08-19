package Y;

import X.AbstractC659440Pn1;
import X.C0PRK;
import X.C0PRP;
import X.C0QCN;
import X.C1435400nLb;
import X.C1479980oVV;
import X.C637810OtE;
import X.C672780QKj;
import X.C672790QKk;
import X.InterfaceC2399651Iq0;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AConsumerS274S0200000_15 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS274S0200000_15 aConsumerS274S0200000_15, Object obj) {
        C0PRK c0prk = (C0PRK) aConsumerS274S0200000_15.l0;
        MusicPanel musicPanel = (MusicPanel) aConsumerS274S0200000_15.l1;
        c0prk.getClass();
        KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel, new C0PRP(c0prk), false, null, c0prk.LIZIZ, 12);
    }

    public static final void accept$1(AConsumerS274S0200000_15 aConsumerS274S0200000_15, Object obj) {
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        try {
            ((ArrayList) ((PlayListContainerView) aConsumerS274S0200000_15.l0).c).clear();
            ((ArrayList) ((PlayListContainerView) aConsumerS274S0200000_15.l0).c).addAll((ArrayList) aConsumerS274S0200000_15.l1);
            diffResult.dispatchUpdatesTo(((PlayListContainerView) aConsumerS274S0200000_15.l0).getAdapter());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.PlayListContainerView$handleSelectedMusicListChanged$4", "accept", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void accept$0(AConsumerS274S0200000_15 aConsumerS274S0200000_15, Object obj) {
        C672790QKk c672790QKk = (C672790QKk) aConsumerS274S0200000_15.l0;
        Runnable runnable = (Runnable) aConsumerS274S0200000_15.l1;
        C672780QKj c672780QKj = c672790QKk.LIZIZ;
        if (!c672780QKj.f2023m) {
            c672780QKj.f2023m = true;
            C0QCN c0qcn = c672780QKj.o;
            if (c0qcn != null) {
                c0qcn.LLILII(c672780QKj.f);
                StickerEffectHandler stickerEffectHandlerLLIIZ = c672780QKj.o.LLIIZ();
                c672780QKj.j = stickerEffectHandlerLLIIZ;
                AbstractC659440Pn1 abstractC659440Pn1 = c672780QKj.f;
                if (abstractC659440Pn1 != null) {
                    ((C637810OtE) abstractC659440Pn1).LIZLLL(stickerEffectHandlerLLIIZ);
                }
            }
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJIIIIZZ(C1479980oVV.LIZJ().LIZ());
            InterfaceC2399651Iq0 interfaceC2399651Iq0 = c672780QKj.k;
            if (interfaceC2399651Iq0 != null) {
                interfaceC2399651Iq0.v7();
            }
            runnable.run();
        }
    }

    public AConsumerS274S0200000_15(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
