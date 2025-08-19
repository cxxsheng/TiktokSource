package X;

import android.os.Handler;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobConfigSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;

/* renamed from: X.0uMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705290uMu {
    public boolean LIZIZ;
    public Handler LIZJ;
    public final ConcurrentHashSet<Long> LIZ = new ConcurrentHashSet<>();
    public final ArrayList<Message> LIZLLL = new ArrayList<>();
    public final RunnableC1705280uMt LJ = new RunnableC1705280uMt(this);

    public final void LIZ() {
        Handler handler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyy startMobRefresh immediately ");
        sb.append(this.LIZIZ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (this.LIZIZ && (handler = this.LIZJ) != null) {
            handler.postDelayed(this.LJ, ((Number) ImAddCardShowAndClickMobConfigSettings.LIZ.getValue()).longValue());
        }
    }
}
