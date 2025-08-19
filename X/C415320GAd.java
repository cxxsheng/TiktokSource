package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.virgo.tracker.VirgoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415320GAd {
    public final C415340GAf LIZ;

    public C415320GAd(final VirgoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = new C415340GAf(model);
        new Object(model) { // from class: X.0GAg
            {
                Intrinsics.checkNotNullParameter(model, "model");
            }
        };
    }

    public static void LIZ(C415320GAd c415320GAd, Map map) {
        c415320GAd.getClass();
        C415340GAf c415340GAf = c415320GAd.LIZ;
        c415340GAf.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c415340GAf.LIZ.name());
        sb.append(" ===> ");
        sb.append("PlatformManager#init");
        sb.append(' ');
        sb.append(map);
        ALog.d("VIRGO_SDK", StringBuilderCache.release(sb));
    }
}
