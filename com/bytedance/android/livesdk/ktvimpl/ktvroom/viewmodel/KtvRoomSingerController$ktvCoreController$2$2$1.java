package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.C0PQ6;
import X.C0PQ7;
import X.C0PQ8;
import X.C0PQ9;
import X.C0PUY;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWP;
import X.C269880Ab9;
import X.C651240PZn;
import X.InterfaceC1616790s4A;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvRoomSingerController$ktvCoreController$2$2$1 extends FunctionReferenceImpl implements Function1<C0PQ6, Unit> {
    public KtvRoomSingerController$ktvCoreController$2$2$1(Object obj) {
        super(1, obj, KtvRoomSingerController.class, "handleAudioProgressEvent", "handleAudioProgressEvent(Lcom/bytedance/android/livesdk/ktvapi/AudioProgressEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0PQ6 c0pq6) throws JSONException {
        invoke2(c0pq6);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0PQ6 p0) throws JSONException {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        C0PVZ curState2;
        InterfaceC1616790s4A<C0PUY> interfaceC1616790s4ABl1;
        C0PVZ curState3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        KtvRoomSingerController ktvRoomSingerController = (KtvRoomSingerController) this.receiver;
        ktvRoomSingerController.getClass();
        if (p0 instanceof C0PQ8) {
            ktvRoomSingerController.LJIILJJIL = false;
            BaseCoreViewModel baseCoreViewModelLJIILJJIL = ktvRoomSingerController.LJIILJJIL();
            if (baseCoreViewModelLJIILJJIL != null && (curState3 = baseCoreViewModelLJIILJJIL.getCurState()) != null && curState3.LIZIZ() != null) {
                BaseCoreViewModel baseCoreViewModelLJIILJJIL2 = ktvRoomSingerController.LJIILJJIL();
                if (baseCoreViewModelLJIILJJIL2 != null) {
                    baseCoreViewModelLJIILJJIL2.aQ(new C651240PZn(null, null, 10L), "KtvRoomSingerController");
                }
                ktvRoomSingerController.LJIIZILJ(3);
            }
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioProgressEvent.OnStart");
            sb.append(", invoke class :");
            sb.append(KtvRoomSingerController.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            ktvRoomSingerController.LJIL = false;
            return;
        }
        if (p0 instanceof C0PQ9) {
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudioProgressEvent.OnStop");
            sb2.append(", invoke class :");
            sb2.append(KtvRoomSingerController.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
            if (ktvRoomSingerController.LJIL) {
                return;
            }
            ktvRoomSingerController.LJIILJJIL = true;
            ktvRoomSingerController.LJIL = true;
            ktvRoomSingerController.LJIILL = LiveAudienceAvatarConfig.DEFAULT;
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1616790s4ABl1 = ktvContextLJI.bl1()) != null) {
                interfaceC1616790s4ABl1.LIZ(C0PUY.LIZJ);
            }
            ktvRoomSingerController.LJJ = 0L;
            KtvRoomSingerController.LJIIJJI(ktvRoomSingerController);
            return;
        }
        if (!(p0 instanceof C0PQ7)) {
            return;
        }
        C0PQ7 c0pq7 = (C0PQ7) p0;
        if (System.currentTimeMillis() - ktvRoomSingerController.LJJ > ktvRoomSingerController.LJJI) {
            ktvRoomSingerController.LJJ = System.currentTimeMillis();
            Long lLJFF = ktvRoomSingerController.LJIILL().LJFF();
            if (lLJFF != null) {
                long jLongValue = lLJFF.longValue() - ktvRoomSingerController.LJIILL().LIZIZ();
                KtvContext.L1.getClass();
                C0PWP.LJI().bl1().LIZ(new C0PUY(lLJFF.longValue(), jLongValue));
            }
        }
        BaseCoreViewModel baseCoreViewModelLJIILJJIL3 = ktvRoomSingerController.LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL3 == null || (curState = baseCoreViewModelLJIILJJIL3.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null) {
            return;
        }
        BaseCoreViewModel baseCoreViewModelLJIILJJIL4 = ktvRoomSingerController.LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL4 != null) {
            curState2 = baseCoreViewModelLJIILJJIL4.getCurState();
        } else {
            curState2 = null;
        }
        if (!(curState2 instanceof C0PWA) || !ktvRoomSingerController.LJJIFFI.Fl1()) {
            return;
        }
        BaseCoreViewModel baseCoreViewModelLJIILJJIL5 = ktvRoomSingerController.LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL5 != null) {
            baseCoreViewModelLJIILJJIL5.aQ(new C651240PZn(null, null, (long) (c0pq7.LIZ + (musicPanelLIZIZ.getMusic().LJIJI() * 1000))), "KtvRoomSingerController");
        }
        ktvRoomSingerController.LJIIZILJ(0);
    }
}
