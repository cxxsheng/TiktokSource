package Y;

import X.AnonymousClass1938;
import X.AnonymousClass1955;
import X.C146D;
import X.C192F;
import X.C195J;
import X.C21377318eW;
import X.C877410YNk;
import X.C877950YPm;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ARunnableS21S0110000_44 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    public static final void run$1(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        VideoController.initVideoEngineAndPlay$lambda$2((VideoController) aRunnableS21S0110000_44.l0, aRunnableS21S0110000_44.z1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        C21377318eW this$0 = (C21377318eW) aRunnableS21S0110000_44.l0;
        boolean z = aRunnableS21S0110000_44.z1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJFF(z);
    }

    public static final void run$3(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        ((ButtonAdBottomLabelView) aRunnableS21S0110000_44.l0).LJJI(aRunnableS21S0110000_44.z1);
    }

    public static final void run$4(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        ButtonAdBottomLabelView buttonAdBottomLabelView = (ButtonAdBottomLabelView) aRunnableS21S0110000_44.l0;
        boolean z = aRunnableS21S0110000_44.z1;
        buttonAdBottomLabelView.getClass();
        FeedRawAdLogServiceImpl.LJLLI().LJJJZ(buttonAdBottomLabelView.getContext(), buttonAdBottomLabelView.Q, z);
    }

    public static final void run$5(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS21S0110000_44.l0;
        boolean z = aRunnableS21S0110000_44.z1;
        if (anonymousClass1955.LJIILLIIL != null && !z) {
            C195J c195j = anonymousClass1955.LJJIJL;
            if (c195j != null) {
                c195j.a.setValue(new C192F(false, AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL)));
            }
            anonymousClass1955.LJIILLIIL();
        }
    }

    public static final void run$2(ARunnableS21S0110000_44 aRunnableS21S0110000_44) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String searchKeyWord;
        ButtonAdBottomLabelView buttonAdBottomLabelView = (ButtonAdBottomLabelView) aRunnableS21S0110000_44.l0;
        boolean z = aRunnableS21S0110000_44.z1;
        buttonAdBottomLabelView.getClass();
        FeedRawAdLogServiceImpl.LJLLI().LJJJZ(buttonAdBottomLabelView.f9132m, buttonAdBottomLabelView.Q, z);
        InteractivePlayableServiceImpl.LJI().LIZIZ(buttonAdBottomLabelView.r, false);
        C146D c146d = buttonAdBottomLabelView.Q;
        if (c146d != null && CommonAdDataBaseUtils.LJJJJJL(c146d.getEventType()) && (aweme = buttonAdBottomLabelView.r) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C877950YPm c877950YPm = C877950YPm.LIZ;
            Aweme aweme2 = buttonAdBottomLabelView.r;
            if (awemeRawAdLIZIZ.getSearchKeyWord() == null) {
                searchKeyWord = "";
            } else {
                searchKeyWord = awemeRawAdLIZIZ.getSearchKeyWord();
            }
            String strLJIIIIZZ = C877410YNk.LJIIIIZZ(buttonAdBottomLabelView.r);
            c877950YPm.getClass();
            C877950YPm.LIZLLL(searchKeyWord, 1, aweme2, strLJIIIIZZ);
        }
    }

    public ARunnableS21S0110000_44(ButtonAdBottomLabelView buttonAdBottomLabelView, int i) {
        this.$t = i;
        this.l0 = buttonAdBottomLabelView;
        this.z1 = false;
    }

    public ARunnableS21S0110000_44(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
