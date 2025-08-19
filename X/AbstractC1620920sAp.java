package X;

import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1620920sAp implements InterfaceC1620830sAg {
    public final InterfaceC1620870sAk LIZ;
    public final CompositeDisposable LIZIZ;

    public abstract String LIZ();

    @Override // X.InterfaceC1620830sAg
    public void onRelease() {
        this.LIZIZ.clear();
    }

    public AbstractC1620920sAp(AbstractC1620850sAi context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new CompositeDisposable();
    }

    public final void LIZIZ(C1621110sB8 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(" 生产source:");
        sb.append(source);
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        this.LIZ.zU().processSource(source);
    }
}
