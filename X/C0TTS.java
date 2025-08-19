package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TTS {
    public volatile C0TQH LIZ;
    public volatile PublishModel LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public volatile C0TTO LJ;
    public long LJFF;
    public PublishTask LJI;

    public final void LIZIZ(C0TTO value) {
        PublishTask publishTask;
        C0TTT c0ttt;
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ = value;
        if ((this.LIZJ || this.LJFF == -1 || !(value instanceof C0TTQ)) && (publishTask = this.LJI) != null && (c0ttt = publishTask.e) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change state to:");
            sb.append(value);
            c0ttt.LIZ(StringBuilderCache.release(sb));
        }
        if ((value instanceof C0TTQ) && this.LJFF == -1) {
            this.LJFF = SystemClock.uptimeMillis();
        }
    }

    public final void LIZ(EndResult result, PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(result, "result");
        LIZIZ(new C0TTR(result, publishModel));
        SystemClock.uptimeMillis();
        this.LJI = null;
    }

    public C0TTS(C0TQH from, PublishModel publishModel, PublishTask publishTask, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = from;
        this.LIZIZ = publishModel;
        this.LIZJ = z;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZLLL = string;
        this.LJ = C0TTP.LIZ;
        this.LJFF = -1L;
        this.LJI = publishTask;
    }
}
