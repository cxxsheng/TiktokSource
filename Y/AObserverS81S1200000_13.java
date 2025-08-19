package Y;

import X.C1341050ktQ;
import X.C788780Uq9;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.mid.JxAppBottomView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AObserverS81S1200000_13 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$3(AObserverS81S1200000_13 aObserverS81S1200000_13, Object it) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(it, "it");
        JxAppBottomView jxAppBottomView = (JxAppBottomView) aObserverS81S1200000_13.l1;
        String str = aObserverS81S1200000_13.s0;
        VideoItemParams videoItemParams = (VideoItemParams) aObserverS81S1200000_13.l2;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        jxAppBottomView.LJJIII(aweme, str);
    }

    public static final void onChanged$0(AObserverS81S1200000_13 aObserverS81S1200000_13, Object obj) {
        int duration;
        Aweme aweme;
        Aweme aweme2;
        Video video;
        float fFloatValue = ((Number) obj).floatValue();
        JxAppBottomView jxAppBottomView = (JxAppBottomView) aObserverS81S1200000_13.l1;
        float f = fFloatValue / 100;
        VideoItemParams videoItemParams = (VideoItemParams) aObserverS81S1200000_13.l2;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (video = aweme2.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        jxAppBottomView.r = (int) ((f * duration) / 1000);
        JxAppBottomView jxAppBottomView2 = (JxAppBottomView) aObserverS81S1200000_13.l1;
        String str = aObserverS81S1200000_13.s0;
        VideoItemParams videoItemParams2 = (VideoItemParams) aObserverS81S1200000_13.l2;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        jxAppBottomView2.LJJIII(aweme, str);
    }

    public static final void onChanged$1(AObserverS81S1200000_13 aObserverS81S1200000_13, Object obj) {
        String aid;
        Aweme aweme;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        VideoItemParams videoItemParams = (VideoItemParams) aObserverS81S1200000_13.l1;
        Aweme aweme2 = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            ((JxAppBottomView) aObserverS81S1200000_13.l2).s = Boolean.valueOf(it.LIZIZ);
            JxAppBottomView jxAppBottomView = (JxAppBottomView) aObserverS81S1200000_13.l2;
            String str2 = aObserverS81S1200000_13.s0;
            VideoItemParams videoItemParams2 = (VideoItemParams) aObserverS81S1200000_13.l1;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            }
            jxAppBottomView.LJJIII(aweme2, str2);
        }
    }

    public static final void onChanged$2(AObserverS81S1200000_13 aObserverS81S1200000_13, Object obj) {
        String aid;
        Aweme aweme;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strId = ((C1341050ktQ) it.getFirst()).id();
        VideoItemParams videoItemParams = (VideoItemParams) aObserverS81S1200000_13.l1;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(strId, aid)) {
            ((JxAppBottomView) aObserverS81S1200000_13.l2).f11240t = Boolean.valueOf(((C1341050ktQ) it.getFirst()).LIZ());
            ((JxAppBottomView) aObserverS81S1200000_13.l2).LJJIII(((VideoItemParams) aObserverS81S1200000_13.l1).getAweme(), aObserverS81S1200000_13.s0);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObserverS81S1200000_13(com.ss.android.ugc.aweme.feed.model.VideoItemParams r2, com.ss.android.ugc.aweme.mid.JxAppBottomView r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 0: goto L18;
                case 1: goto L10;
                case 2: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l1 = r3
            r0.s0 = r4
            r0.l2 = r2
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l1 = r2
            r0.l2 = r3
            r0.s0 = r4
            goto Lc
        L18:
            r0 = r1
            r0.l1 = r3
            r0.l2 = r2
            r0.s0 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS81S1200000_13.<init>(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.mid.JxAppBottomView, java.lang.String, int):void");
    }
}
