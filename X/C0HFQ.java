package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.bdp.appbase.util.RomUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HFQ {
    public final BdpAppContext LIZ;
    public final ShortcutRequest LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final BdpHandler LJ;
    public C0HFX LJFF;
    public RomUtil.RomEntity LJI;
    public final List<AbstractProcess> LJII;

    public abstract void LIZ(Message message);

    public abstract void LIZIZ(ResultType resultType, Object obj);

    public final void LIZJ() {
        try {
            QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.cha5.abs99", "relhan", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZJ, e);
            BdpLogger.logOrThrow(this.LIZJ, "release with exception:", e);
        }
    }

    public final void LIZLLL(int i, long j) {
        BdpHandler bdpHandler = this.LJ;
        bdpHandler.sendMessageDelayed(Message.obtain(bdpHandler, i), j);
    }

    public C0HFQ(BdpAppContext context, ShortcutRequest request, Looper looper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.LIZ = context;
        this.LIZIZ = request;
        this.LIZJ = "AbstractProcessChain";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.LIZLLL = string;
        BdpHandler bdpHandler = new BdpHandler(looper, new Handler.Callback() { // from class: X.0HFS
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                try {
                    StackCarrier.replay(it);
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.a.LIZ(it);
                    StackCarrier.restore();
                    return false;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(bdpHandler, "AbstractProcessChain_<init>_handler");
        this.LJ = bdpHandler;
        this.LJII = new ArrayList();
    }
}
