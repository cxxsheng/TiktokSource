package Y;

import X.C1638160scd;
import X.C21075517Ss;
import X.C21075617St;
import X.C21102417bH;
import X.C21200617r7;
import X.C21200817r9;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.widget.TreasureBoxCircleProgressView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AObjectS15S0102000_43 implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS15S0102000_43 aObjectS15S0102000_43) {
        int i = aObjectS15S0102000_43.i1;
        int i2 = aObjectS15S0102000_43.i2;
        C21200617r7 c21200617r7 = (C21200617r7) aObjectS15S0102000_43.l0;
        if (i != 0 && i2 != 0) {
            RxUtilKt.LIZIZ(C21102417bH.LIZ(C21075517Ss.LIZ(i), new C21075617St(1000)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21200617r7, 44), 59)), c21200617r7.b);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS15S0102000_43 aObjectS15S0102000_43) {
        int i = aObjectS15S0102000_43.i1;
        int i2 = aObjectS15S0102000_43.i2;
        C21200817r9 c21200817r9 = (C21200817r9) aObjectS15S0102000_43.l0;
        if (i > 0 && i2 > 0) {
            HSImageView hSImageView = c21200817r9.f;
            if (hSImageView != null) {
                C1638160scd.LJ(hSImageView);
            }
            TreasureBoxCircleProgressView treasureBoxCircleProgressView = c21200817r9.e;
            if (treasureBoxCircleProgressView != null) {
                C1638160scd.LJ(treasureBoxCircleProgressView);
            }
            HSImageView hSImageView2 = c21200817r9.g;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView2);
            }
            RxUtilKt.LIZIZ(C21102417bH.LIZ(C21075517Ss.LIZ(i), new C21075617St(40)).doOnComplete(new AActionS602S0100000_43(c21200817r9, 30)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS14S0102000_43(i, i2, c21200817r9, 0), 465)), c21200817r9.b);
        } else {
            TreasureBoxCircleProgressView treasureBoxCircleProgressView2 = c21200817r9.e;
            if (treasureBoxCircleProgressView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(treasureBoxCircleProgressView2);
            }
            HSImageView hSImageView3 = c21200817r9.f;
            if (hSImageView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView3);
            }
            HSImageView hSImageView4 = c21200817r9.g;
            if (hSImageView4 != null) {
                C1638160scd.LJ(hSImageView4);
            }
            c21200817r9.LJIL();
        }
        return Unit.INSTANCE;
    }

    public AObjectS15S0102000_43(int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = obj;
    }
}
