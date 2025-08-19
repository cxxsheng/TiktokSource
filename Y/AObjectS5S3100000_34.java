package Y;

import X.C1754740vef;
import android.content.Context;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.IMDeleteSessionTipsExpr;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class AObjectS5S3100000_34 implements Function0 {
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS5S3100000_34 aObjectS5S3100000_34) {
        String str = aObjectS5S3100000_34.s0;
        String str2 = aObjectS5S3100000_34.s1;
        String str3 = aObjectS5S3100000_34.s2;
        Context context = (Context) aObjectS5S3100000_34.l3;
        HashMap map = new HashMap();
        map.put("delete_from", "long_press");
        map.put("delete_status", LiveAudienceAvatarConfig.DEFAULT);
        C1754740vef.LIZ.getClass();
        C1754740vef.LJFF(str, map);
        ARunnableS1S3000000_34 aRunnableS1S3000000_34 = new ARunnableS1S3000000_34(str, str2, str3, 1);
        if (IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ()) {
            C1754740vef.LJ(context, str, false, new AObjectS324S0100000_34(aRunnableS1S3000000_34, 3));
            return null;
        }
        aRunnableS1S3000000_34.run();
        return null;
    }

    public static final Object invoke$1(AObjectS5S3100000_34 aObjectS5S3100000_34) {
        String str = aObjectS5S3100000_34.s0;
        String str2 = aObjectS5S3100000_34.s1;
        String str3 = aObjectS5S3100000_34.s2;
        Context context = (Context) aObjectS5S3100000_34.l3;
        HashMap map = new HashMap();
        map.put("delete_from", "long_press");
        map.put("delete_status", LiveAudienceAvatarConfig.DEFAULT);
        C1754740vef.LIZ.getClass();
        C1754740vef.LJFF(str, map);
        ARunnableS1S3000000_34 aRunnableS1S3000000_34 = new ARunnableS1S3000000_34(str, str2, str3, 0);
        if (IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ()) {
            C1754740vef.LJ(context, str, false, new AObjectS324S0100000_34(aRunnableS1S3000000_34, 2));
            return null;
        }
        aRunnableS1S3000000_34.run();
        return null;
    }

    public AObjectS5S3100000_34(Context context, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = "stranger_message";
        this.s2 = "long_press";
        this.l3 = context;
    }

    public AObjectS5S3100000_34(Context context, String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = "message";
        this.s2 = str2;
        this.l3 = context;
    }
}
