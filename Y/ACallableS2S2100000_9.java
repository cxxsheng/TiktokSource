package Y;

import X.AbstractC1023460cdB;
import X.C0LMC;
import X.C0LPE;
import X.C410060Fvl;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ACallableS2S2100000_9 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S2100000_9 aCallableS2S2100000_9) {
        return DetailApi.LIZIZ.loadMoreVideoDiaryAwemes(((C410060Fvl) aCallableS2S2100000_9.l2).f, 6, ProfileManager.VERSION, aCallableS2S2100000_9.s0, aCallableS2S2100000_9.s1, ProfileManager.VERSION).execute().body();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    public static final Object call$1(ACallableS2S2100000_9 aCallableS2S2100000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[copyDirMultiRecordData]: start copy srcDir = ");
        sb.append(aCallableS2S2100000_9.s0);
        sb.append(" destDir = ");
        sb.append(aCallableS2S2100000_9.s1);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        ((Ref.ObjectRef) aCallableS2S2100000_9.l2).element = DraftFileUtils.LIZIZ(aCallableS2S2100000_9.s0, aCallableS2S2100000_9.s1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[copyDirMultiRecordData]: end copy srcDir = ");
        sb2.append(aCallableS2S2100000_9.s0);
        sb2.append(" destDir = ");
        sb2.append(aCallableS2S2100000_9.s1);
        sb2.append(" retCode : + ");
        sb2.append((String) ((Ref.ObjectRef) aCallableS2S2100000_9.l2).element);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS2S2100000_9 aCallableS2S2100000_9) {
        try {
            C0LPE.LJ = -1;
            List<Aweme> listLLLL = C0LMC.LLLL((AbstractC1023460cdB) aCallableS2S2100000_9.l2, aCallableS2S2100000_9.s0);
            if (listLLLL != null) {
                int i = 0;
                for (Aweme aweme : listLLLL) {
                    if (-1 == C0LPE.LJ && TextUtils.equals(aCallableS2S2100000_9.s1, aweme.getAid())) {
                        C0LPE.LJ = i;
                    }
                    Intrinsics.checkNotNull(aweme);
                    AwemeUtilsKt.LIZ(aweme);
                    i++;
                }
            }
            C0LPE.LJFF = listLLLL;
            return Boolean.TRUE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ut.DetailAwemeListHelper$preProcessAwemeList$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return Boolean.FALSE;
        }
    }

    public ACallableS2S2100000_9(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
