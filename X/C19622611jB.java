package X;

import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622611jB extends WidgetEffect {
    public final Context d;
    public final String e;
    public final TransmitHandler f;
    public RunnableC19622711jC g;

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        RunnableC19622711jC runnableC19622711jC = this.g;
        if (runnableC19622711jC != null) {
            QmiHandler.removeCallbacks2(this.f, runnableC19622711jC);
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [X.11jC, java.lang.Runnable] */
    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        final C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        final HashMap map = new HashMap();
        map.put("promoter_id", String.valueOf(c19619511ig.LIZLLL));
        map.put("game_id", String.valueOf(c19619511ig.LIZ));
        map.put("game_name", String.valueOf(c19619511ig.LJJLIL));
        map.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ));
        if (C1921410zzU.LIZ.getValue().booleanValue()) {
            map.put("report_params", C19548911To.LJFF(String.valueOf(c19619511ig.LJI)));
        }
        map.put("enter_from", String.valueOf(c19619511ig.LIZIZ));
        map.put("room_id", String.valueOf(c19619511ig.LJ));
        map.put("video_id", String.valueOf(c19619511ig.LJIIL));
        map.put("preload_lynx_card_ids", String.valueOf(c19619511ig.LJJIJIIJIL));
        ?? r1 = new Runnable() { // from class: X.11jC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19622611jB c19622611jB = this.a;
                c19622611jB.g = null;
                C19619511ig c19619511ig2 = c19619511ig;
                if (c19619511ig2.LJJLJLI != null) {
                    GameCPLogger.LIZJ("LynxPreLoadEffect", "hasCache, skip preload lynx");
                    return;
                }
                GameDetailHybridCardPool.LJI(c19622611jB.d, c19619511ig2.LIZ, c19622611jB.e, map);
            }
        };
        this.g = r1;
        AsyncStackHandler.sendMessageAtFrontOfQueue(this.f, Message.obtain(this.f, (Runnable) r1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19622611jB(Context context, String str, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = context;
        this.e = str;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameDetailLynxPreLoadEffect_<init>_handler");
        this.f = transmitHandler;
    }
}
