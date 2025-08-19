package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelOpenAwemeDialog;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.AlogEnableSetting;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21331418Td {
    public static long LIZ;

    public static final void LIZLLL() {
        LIZ = System.currentTimeMillis();
    }

    public static final long LJ() {
        return SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI;
    }

    public static final void LJFF(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        MLChannelOpenAwemeDialog.LIZ();
        if (!LocalTest.get().isMLChannelDebugOpen()) {
            ALog.e("ml_video_channel", info);
        }
    }

    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        MLChannelOpenAwemeDialog.LIZ();
        if (!LocalTest.get().isMLChannelDebugOpen() && ((Boolean) AlogEnableSetting.LIZ.getValue()).booleanValue()) {
            ALog.i("ml_video_channel", info);
        }
    }

    public static final void LIZJ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("耗时, ");
        sb.append(title);
        sb.append(": ");
        sb.append(jCurrentTimeMillis - LIZ);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public static final void LIZ(String title, List list) {
        Intrinsics.checkNotNullParameter(title, "title");
        LIZIZ(title);
        if (list != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("list size = ");
            sb.append(list.size());
            LIZIZ(StringBuilderCache.release(sb));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aid ");
                sb2.append(aweme.getAid());
                sb2.append(" desc ");
                sb2.append(aweme.getDesc());
                LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
