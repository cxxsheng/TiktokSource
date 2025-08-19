package Y;

import X.C11ET;
import X.C11EU;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes33.dex */
public class ACallableS0S0311000_38 implements Callable {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S0311000_38 aCallableS0S0311000_38) {
        C11EU c11eu = C11EU.LIZ;
        C11ET c11et = (C11ET) aCallableS0S0311000_38.l0;
        boolean z = aCallableS0S0311000_38.z3;
        PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition = (PostTabPublishGuideComponent.PublishGuidePosition) aCallableS0S0311000_38.l1;
        int i = aCallableS0S0311000_38.i4;
        Integer num = (Integer) aCallableS0S0311000_38.l2;
        c11eu.getClass();
        C11EU.LJFF("homepage_publish_guide_show_warm", c11et, z, publishGuidePosition, i, num);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS0S0311000_38 aCallableS0S0311000_38) {
        C11EU c11eu = C11EU.LIZ;
        C11ET c11et = (C11ET) aCallableS0S0311000_38.l0;
        boolean z = aCallableS0S0311000_38.z3;
        PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition = (PostTabPublishGuideComponent.PublishGuidePosition) aCallableS0S0311000_38.l1;
        int i = aCallableS0S0311000_38.i4;
        c11eu.getClass();
        C11EU.LJFF("homepage_publish_guide_show", c11et, z, publishGuidePosition, i, null);
        C11EU.LJFF("homepage_publish_guide_show_warm", (C11ET) aCallableS0S0311000_38.l0, aCallableS0S0311000_38.z3, (PostTabPublishGuideComponent.PublishGuidePosition) aCallableS0S0311000_38.l1, aCallableS0S0311000_38.i4, (Integer) aCallableS0S0311000_38.l2);
        return Unit.INSTANCE;
    }

    public ACallableS0S0311000_38(C11ET c11et, boolean z, PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition, int i, Integer num, int i2) {
        this.$t = i2;
        this.l0 = c11et;
        this.z3 = z;
        this.l1 = publishGuidePosition;
        this.i4 = i;
        this.l2 = num;
    }
}
