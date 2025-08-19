package Y;

import X.C21604219a1;
import X.C21605119aA;
import X.C21605419aD;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class AObjectS56S0110000_44 implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final Object invoke$1(AObjectS56S0110000_44 aObjectS56S0110000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS56S0110000_44.l0;
        boolean z = aObjectS56S0110000_44.z1;
        c21604219a1.getClass();
        C21605119aA c21605119aA = new C21605119aA(c21604219a1, z);
        AnimationImageView animationImageView = c21604219a1.D;
        if (animationImageView != null) {
            animationImageView.addAnimatorListener(c21605119aA);
        }
        c21604219a1.LJJLIIIJJIZ();
        c21604219a1.L = true;
        return null;
    }

    public static final Object invoke$0(AObjectS56S0110000_44 aObjectS56S0110000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS56S0110000_44.l0;
        if (aObjectS56S0110000_44.z1) {
            SmartImageView smartImageView = c21604219a1.H;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            SmartAvatarBorderView smartAvatarBorderView = c21604219a1.x;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setVisibility(8);
            }
            AvatarImageWithLive avatarImageWithLive = c21604219a1.y;
            if (avatarImageWithLive != null) {
                avatarImageWithLive.setVisibility(8);
                return null;
            }
            return null;
        }
        SmartImageView smartImageView2 = c21604219a1.H;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
        if (c21604219a1.x == null) {
            return null;
        }
        if (c21604219a1.LJJLIIIJLJLI(c21604219a1.LJJJLIIL(c21604219a1.LJJIJIIJIL()))) {
            c21604219a1.y.setVisibility(0);
            c21604219a1.x.setVisibility(8);
            return null;
        }
        c21604219a1.x.setVisibility(0);
        c21604219a1.y.setVisibility(8);
        return null;
    }

    public static final Object invoke$2(AObjectS56S0110000_44 aObjectS56S0110000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS56S0110000_44.l0;
        boolean z = aObjectS56S0110000_44.z1;
        if (c21604219a1.L) {
            c21604219a1.L = false;
            AnimationImageView animationImageView = c21604219a1.D;
            if (animationImageView != null) {
                animationImageView.cancelAnimation();
            }
            c21604219a1.LJJJJZ();
            return null;
        }
        if (c21604219a1.D != null && z) {
            AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(c21604219a1, 10));
            c21604219a1.D.playAnimation();
            if (c21604219a1.V == null) {
                c21604219a1.V = new C21605419aD(c21604219a1);
            }
            c21604219a1.D.addAnimatorListener(c21604219a1.V);
            return null;
        }
        c21604219a1.b.LJIIJ(R.id.jbj).LJIILIIL(C21604219a1.LJJJLL());
        return null;
    }

    public AObjectS56S0110000_44(C21604219a1 c21604219a1, boolean z, int i) {
        this.$t = i;
        this.l0 = c21604219a1;
        this.z1 = z;
    }
}
