package Y;

import X.C1072730due;
import X.C21629419e5;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommentVideoCaptionParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class AObjectS184S0200000_4 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS184S0200000_4 aObjectS184S0200000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS184S0200000_4.l0).lambda$handleVideoEvent$14((C21629419e5) aObjectS184S0200000_4.l1, (VideoScalingParams) obj);
    }

    public static final Object invoke$1(AObjectS184S0200000_4 aObjectS184S0200000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS184S0200000_4.l0).lambda$handleVideoEvent$16((CommentVideoCaptionParams) aObjectS184S0200000_4.l1, (C1072730due) obj);
    }

    public static final Object invoke$2(AObjectS184S0200000_4 aObjectS184S0200000_4, Object obj) {
        return ((BaseListFragmentPanel) aObjectS184S0200000_4.l0).lambda$onVideoCommentListEvent$22((Aweme) aObjectS184S0200000_4.l1, (C1072730due) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS184S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
