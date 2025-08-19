package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant_base.experiment.VideoWatchExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405440FoJ {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public String LIZIZ = "";
    public String LIZJ;
    public long LIZLLL;

    public final boolean LIZ() {
        if (((Boolean) VideoWatchExperiment.LIZ.getValue()).booleanValue()) {
            return this.LIZ.containsKey(this.LIZIZ);
        }
        return TextUtils.equals(this.LIZJ, this.LIZIZ);
    }

    public final void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZJ = tag;
        this.LIZ.put(tag, Long.valueOf(this.LIZLLL));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStopPlayVideoWhenActive:");
        sb.append(tag);
        ALog.i("NewGiftVideoPlayerState", StringBuilderCache.release(sb));
    }
}
