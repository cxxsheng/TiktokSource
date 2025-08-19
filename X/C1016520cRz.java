package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0cRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016520cRz {
    public static Integer LJI;
    public static String LJII = "full";
    public final int LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public Integer LJFF;

    @Subscribe
    public final void onErrorData(C1016530cS0 errData) {
        Intrinsics.checkNotNullParameter(errData, "errData");
        if (!this.LIZJ) {
            this.LIZJ = true;
            C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
            HashMap map = new HashMap();
            map.put("config_peek_height", String.valueOf(this.LJ));
            map.put("config_max_height", String.valueOf(this.LJFF));
            String str = this.LIZLLL;
            if (str == null) {
                str = "";
            }
            map.put("update_type", str);
            map.put("feed_type", LJII);
            map.put("style", String.valueOf(this.LIZ));
            map.put("full_enable", String.valueOf(this.LIZIZ));
            Integer num = LJI;
            if (num != null) {
                map.put("feed_scroll", String.valueOf(num.intValue()));
            }
            map.put("max_value", String.valueOf(errData.LIZ));
            map.put("min_value", String.valueOf(errData.LIZIZ));
            map.put("collapse_offset", String.valueOf(errData.LIZJ));
            map.put("parent_height", String.valueOf(errData.LIZLLL));
            map.put("peek_height", String.valueOf(errData.LJ));
            map.put("last_peek_height", String.valueOf(errData.LJFF));
            Schedulers.io().scheduleDirect(new RunnableC548601yD("err_invalidate_data", map));
        }
    }

    public C1016520cRz(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }

    public final void LIZ(int i, int i2, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJ = Integer.valueOf(i);
        this.LJFF = Integer.valueOf(i2);
        this.LIZLLL = type;
    }
}
