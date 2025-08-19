package Y;

import X.C0TS2;
import X.C530420KkP;
import X.C751200TRz;
import android.content.Context;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Lazy;

/* loaded from: classes11.dex */
public class ARunnableS0S2500100_18 implements Runnable {
    public final int $t;
    public long j7;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S2500100_18 aRunnableS0S2500100_18) {
        C0TS2 c0ts2 = (C0TS2) aRunnableS0S2500100_18.l2;
        Context context = (Context) aRunnableS0S2500100_18.l3;
        AwemeDraft awemeDraft = (AwemeDraft) aRunnableS0S2500100_18.l4;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aRunnableS0S2500100_18.l5;
        DraftLoadFrom draftLoadFrom = (DraftLoadFrom) aRunnableS0S2500100_18.l6;
        String str = aRunnableS0S2500100_18.s0;
        String str2 = aRunnableS0S2500100_18.s1;
        long j = aRunnableS0S2500100_18.j7;
        Lazy lazy = DraftMonitorLog.LJ;
        DraftMonitorLog.LIZJ = System.currentTimeMillis();
        C751200TRz.LJII(c0ts2, context, awemeDraft, videoPublishEditModel, draftLoadFrom, str, str2, j);
    }

    public static final void run$1(ARunnableS0S2500100_18 aRunnableS0S2500100_18) {
        C530420KkP.LIZIZ(new ARunnableS0S2500100_18((C0TS2) aRunnableS0S2500100_18.l2, (Context) aRunnableS0S2500100_18.l3, (AwemeDraft) aRunnableS0S2500100_18.l4, (VideoPublishEditModel) aRunnableS0S2500100_18.l5, (DraftLoadFrom) aRunnableS0S2500100_18.l6, aRunnableS0S2500100_18.s0, aRunnableS0S2500100_18.s1, aRunnableS0S2500100_18.j7, 0));
    }

    public ARunnableS0S2500100_18(C0TS2 c0ts2, Context context, AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, DraftLoadFrom draftLoadFrom, String str, String str2, long j, int i) {
        this.$t = i;
        this.l2 = c0ts2;
        this.l3 = context;
        this.l4 = awemeDraft;
        this.l5 = videoPublishEditModel;
        this.l6 = draftLoadFrom;
        this.s0 = str;
        this.s1 = str2;
        this.j7 = j;
    }
}
