package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFP extends C0HFQ {
    public final String LJIIIIZZ;
    public final int LJIIIZ;

    public final void LJ() {
        Iterator<AbstractProcess> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        ((ArrayList) this.LJII).clear();
        LIZJ();
    }

    @Override // X.C0HFQ
    public final void LIZ(Message m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
        if (m2.what == this.LJIIIZ) {
            try {
                C0HFE c0hfe = new C0HFE(this, null);
                C0HFF c0hff = new C0HFF(this, c0hfe);
                ((ArrayList) this.LJII).add(c0hff);
                ((ArrayList) this.LJII).add(c0hfe);
                c0hff.LIZLLL(AbstractProcess.Action.CHECK_STATE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.cha5.pro90", "pro26int1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.LJIIIIZZ, e);
                LIZIZ(ResultType.NATIVE_EXCEPTION, e);
            }
        }
    }

    @Override // X.C0HFQ
    public final void LIZIZ(ResultType res, Object obj) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (C0HFN.LIZ[res.ordinal()] == 1) {
            try {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.bdp.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.ShortcutStatus");
                C441290HCa c441290HCa = (C441290HCa) obj;
                ShortcutResultCallback.ShortcutInfo shortcutInfo = new ShortcutResultCallback.ShortcutInfo(c441290HCa.LIZ, c441290HCa.LIZIZ);
                C0HFX c0hfx = this.LJFF;
                if (c0hfx != null) {
                    c0hfx.LIZJ(shortcutInfo);
                }
                LJ();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.cha5.pro90", "ocom21", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.LJIIIIZZ, e);
                ResultType res2 = ResultType.NATIVE_EXCEPTION;
                Intrinsics.checkNotNullParameter(res2, "res");
                C0HFX c0hfx2 = this.LJFF;
                if (c0hfx2 != null) {
                    c0hfx2.LIZ(res2);
                }
                LJ();
                return;
            }
        }
        C0HFX c0hfx3 = this.LJFF;
        if (c0hfx3 != null) {
            c0hfx3.LIZ(res);
        }
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HFP(BdpAppContext context, ShortcutRequest request, Looper looper) {
        super(context, request, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.LJIIIIZZ = "ProcessChainCheckStatus";
        this.LJIIIZ = 1000;
    }
}
