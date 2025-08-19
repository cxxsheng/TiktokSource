package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1456330ntM extends AbstractC1456340ntN {
    public final MessageSource LIZ;
    public final List<AbstractC1456340ntN> LIZIZ;

    public MessageSource LJFF() {
        return this.LIZ;
    }

    @Override // X.AbstractC1456340ntN
    public final void LIZ() {
        Iterator<AbstractC1456340ntN> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.AbstractC1456340ntN
    public void LIZIZ() {
        Iterator<AbstractC1456340ntN> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.AbstractC1456340ntN
    public final void LIZLLL() {
        Iterator<AbstractC1456340ntN> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    public final void LJI() {
        MessageSource source = LJFF();
        Intrinsics.checkNotNullParameter(source, "source");
        Map<String, String> mapLJ = C1456350ntO.LJ();
        mapLJ.put("info_content", C1456350ntO.LJI(source));
        C2359291HGy.LIZLLL().sendLog("livesdk_infomation_notice_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickMessage:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1456340ntN
    public void LIZJ() {
        MessageSource source = LJFF();
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != MessageSource.GIFT_INFO && source != MessageSource.COMMENT) {
            Map<String, String> mapLJ = C1456350ntO.LJ();
            mapLJ.put("info_content", C1456350ntO.LJI(source));
            C2359291HGy.LIZLLL().sendLog("livesdk_infomation_notice_show", mapLJ, new Object[0]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showMessage:");
            sb.append(mapLJ);
            FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC1456340ntN) it.next()).LIZJ();
        }
    }

    public final void LJ(AbstractC1456340ntN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(listener);
    }

    public AbstractC1456330ntM(MessageSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = new ArrayList();
    }
}
