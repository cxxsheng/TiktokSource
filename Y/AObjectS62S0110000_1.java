package Y;

import X.C16EO;
import X.C21629519e6;
import X.C709902j8;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.guide.FollowTabPinTopGuideComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AObjectS62S0110000_1 implements Observer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public AObjectS62S0110000_1(FollowTabPinTopGuideComponent followTabPinTopGuideComponent, int i) {
        this.$t = i;
        this.l0 = followTabPinTopGuideComponent;
        this.z1 = true;
    }

    public static final void onChanged$0(AObjectS62S0110000_1 aObjectS62S0110000_1, Object obj) {
        Integer num = (Integer) obj;
        ViewGroup.LayoutParams layoutParams = ((ECWindowDialogStyledBackgroundPresenter) aObjectS62S0110000_1.l0).q0().getLayoutParams();
        if (layoutParams == null) {
            Intrinsics.checkNotNull(num);
            layoutParams = new ViewGroup.LayoutParams(-1, num.intValue());
        }
        Intrinsics.checkNotNull(num);
        layoutParams.height = num.intValue();
        if (aObjectS62S0110000_1.z1) {
            View view = ((ECWindowDialogStyledBackgroundPresenter) aObjectS62S0110000_1.l0).getQuery().find(R.id.g27).view();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ECWindowDialogStyledBackgroundPresenter) aObjectS62S0110000_1.l0).q0(), layoutParams);
    }

    public static final void onChanged$1(AObjectS62S0110000_1 aObjectS62S0110000_1, Object obj) {
        Aweme currentAweme;
        int duration;
        Music music;
        Pair data = (Pair) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C709902j8.LIZ(data.getSecond(), C16EO.LIZIZ(((FollowTabPinTopGuideComponent) aObjectS62S0110000_1.l0).getCurrentAweme())) && C21629519e6.LJJJIL(((FollowTabPinTopGuideComponent) aObjectS62S0110000_1.l0).getCurrentAweme()) && (currentAweme = ((FollowTabPinTopGuideComponent) aObjectS62S0110000_1.l0).getCurrentAweme()) != null && currentAweme.getMusic() != null) {
            Aweme currentAweme2 = ((FollowTabPinTopGuideComponent) aObjectS62S0110000_1.l0).getCurrentAweme();
            if (currentAweme2 != null && (music = currentAweme2.getMusic()) != null) {
                duration = music.getDuration();
            } else {
                duration = 0;
            }
            float fFloatValue = ((Number) data.getFirst()).floatValue() / 100;
            if (duration > 0 && duration * (1 - fFloatValue) <= 1.5f) {
                if (aObjectS62S0110000_1.z1) {
                    ((FollowTabPinTopGuideComponent) aObjectS62S0110000_1.l0).LJJZ();
                    aObjectS62S0110000_1.z1 = false;
                    return;
                }
                return;
            }
            aObjectS62S0110000_1.z1 = true;
        }
    }

    public AObjectS62S0110000_1(ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter, boolean z, int i) {
        this.$t = i;
        this.l0 = eCWindowDialogStyledBackgroundPresenter;
        this.z1 = z;
    }
}
