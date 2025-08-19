package X;

import android.util.SparseArray;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerSelectPanelEvent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428190n9y {
    public static final /* synthetic */ int LIZ = 0;

    public static C1436560nNT LIZIZ(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        if (C1428340nAD.LIZ(liveEffectScene)) {
            C1436560nNT<Integer> c1436560nNT = InterfaceC1432320nGd.LJIJJ;
            Intrinsics.checkNotNull(c1436560nNT);
            return c1436560nNT;
        }
        C1436560nNT<Integer> c1436560nNT2 = InterfaceC1432320nGd.LJIJI;
        Intrinsics.checkNotNull(c1436560nNT2);
        return c1436560nNT2;
    }

    public static C1436560nNT LIZJ(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        if (C1428340nAD.LIZ(liveEffectScene)) {
            C1436560nNT<HashMap<String, C1432000nG7>> c1436560nNT = InterfaceC1432320nGd.LJJI;
            Intrinsics.checkNotNull(c1436560nNT);
            return c1436560nNT;
        }
        C1436560nNT<HashMap<String, C1432000nG7>> c1436560nNT2 = InterfaceC1432320nGd.LJJ;
        Intrinsics.checkNotNull(c1436560nNT2);
        return c1436560nNT2;
    }

    public static C1436560nNT LIZLLL(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        if (C1428340nAD.LIZ(liveEffectScene)) {
            C1436560nNT<Integer> c1436560nNT = InterfaceC1432320nGd.LJIILJJIL;
            Intrinsics.checkNotNull(c1436560nNT);
            return c1436560nNT;
        }
        C1436560nNT<Integer> c1436560nNT2 = InterfaceC1432320nGd.LJIILIIL;
        Intrinsics.checkNotNull(c1436560nNT2);
        return c1436560nNT2;
    }

    public static C1436560nNT LJ(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        if (C1428340nAD.LIZ(liveEffectScene)) {
            C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJII;
            Intrinsics.checkNotNull(c1436560nNT);
            return c1436560nNT;
        }
        C1436560nNT<Boolean> c1436560nNT2 = InterfaceC1432320nGd.LJJIFFI;
        Intrinsics.checkNotNull(c1436560nNT2);
        return c1436560nNT2;
    }

    public static C1436560nNT LJFF(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        if (C1428340nAD.LIZ(liveEffectScene)) {
            C1436560nNT<SparseArray<HashMap<String, C1432000nG7>>> c1436560nNT = InterfaceC1432320nGd.LJIL;
            Intrinsics.checkNotNull(c1436560nNT);
            return c1436560nNT;
        }
        C1436560nNT<SparseArray<HashMap<String, C1432000nG7>>> c1436560nNT2 = InterfaceC1432320nGd.LJIJJLI;
        Intrinsics.checkNotNull(c1436560nNT2);
        return c1436560nNT2;
    }

    public static void LIZ(Function1 callback, LiveEffectScene liveEffectScene, OpenStickerSelectPanelEvent event) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String selectEffectID = event.getSelectEffectID();
        final ALambdaS253S0300000_30 aLambdaS253S0300000_30 = new ALambdaS253S0300000_30(callback, (Function1<? super LiveDialogFragment, Unit>) liveEffectScene, (LiveEffectScene) event, (OpenStickerSelectPanelEvent) 29);
        if (selectEffectID.length() == 0) {
            aLambdaS253S0300000_30.invoke(null);
        } else {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(selectEffectID, new IFetchEffectListener() { // from class: X.0GAk
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        aLambdaS253S0300000_30.invoke(C1434660nKP.LIZIZ(effect2));
                    } else {
                        aLambdaS253S0300000_30.invoke(null);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    aLambdaS253S0300000_30.invoke(null);
                }
            });
        }
    }
}
