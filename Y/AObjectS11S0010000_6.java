package Y;

import X.C0Q6W;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AObjectS11S0010000_6 implements Observer {
    public final int $t;
    public boolean z0;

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
        }
    }

    public AObjectS11S0010000_6(int i) {
        this.$t = i;
    }

    public static final void onChanged$0(AObjectS11S0010000_6 aObjectS11S0010000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && !Intrinsics.areEqual(Boolean.valueOf(aObjectS11S0010000_6.z0), bool)) {
            boolean zBooleanValue = bool.booleanValue();
            aObjectS11S0010000_6.z0 = zBooleanValue;
            if (zBooleanValue && C0Q6W.LJZI()) {
                TalkRoomLogUtils.LLIIL();
            }
        }
    }

    public static final void onChanged$1(AObjectS11S0010000_6 aObjectS11S0010000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && !Intrinsics.areEqual(Boolean.valueOf(aObjectS11S0010000_6.z0), bool)) {
            boolean zBooleanValue = bool.booleanValue();
            aObjectS11S0010000_6.z0 = zBooleanValue;
            if (zBooleanValue && C0Q6W.LJZI()) {
                TalkRoomLogUtils.LLIIL();
            }
        }
    }

    public static final void onChanged$2(AObjectS11S0010000_6 aObjectS11S0010000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && !Intrinsics.areEqual(Boolean.valueOf(aObjectS11S0010000_6.z0), bool)) {
            boolean zBooleanValue = bool.booleanValue();
            aObjectS11S0010000_6.z0 = zBooleanValue;
            if (zBooleanValue && C0Q6W.LJZI()) {
                TalkRoomLogUtils.LLIIL();
            }
        }
    }
}
