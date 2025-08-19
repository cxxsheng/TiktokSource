package Y;

import X.C01VX;
import X.C13YI;
import android.view.View;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class AObjectS4S3100000_33 implements Function0 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS4S3100000_33 aObjectS4S3100000_33) {
        View view = (View) aObjectS4S3100000_33.l3;
        String str = aObjectS4S3100000_33.s0;
        String str2 = aObjectS4S3100000_33.s1;
        String str3 = aObjectS4S3100000_33.s2;
        view.setVisibility(8);
        ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(view, "VideoHolderHelper-SBg", str, str2, str3);
        return null;
    }

    public static final Object invoke$2(AObjectS4S3100000_33 aObjectS4S3100000_33) {
        View view = (View) aObjectS4S3100000_33.l3;
        String str = aObjectS4S3100000_33.s0;
        String str2 = aObjectS4S3100000_33.s1;
        String str3 = aObjectS4S3100000_33.s2;
        view.setVisibility(8);
        ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(view, "VideoHolderHelper-SBg2", str, str2, str3);
        return null;
    }

    public static final Object invoke$0(AObjectS4S3100000_33 aObjectS4S3100000_33) {
        View view = (View) aObjectS4S3100000_33.l3;
        String str = aObjectS4S3100000_33.s0;
        String str2 = aObjectS4S3100000_33.s1;
        String str3 = aObjectS4S3100000_33.s2;
        if (view != null) {
            if (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()) {
                view.clearAnimation();
            }
            view.setVisibility(8);
            ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(view, "VideoHolderHelper-HBg", str, str2, str3);
            return null;
        }
        return null;
    }

    public AObjectS4S3100000_33(CoverImageView coverImageView, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = coverImageView;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
