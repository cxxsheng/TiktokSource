package X;

import android.content.Context;
import com.bytedance.common.push.interfaze.IHostWidgetService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HXP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXP implements C0HW5 {
    public final Context LIZ;
    public final Map<Integer, Integer> LIZIZ;

    public final boolean LIZIZ() {
        C0HYR c0hyrLIZ = LIZ(this.LIZ);
        if (c0hyrLIZ.LIZLLL >= 0 && c0hyrLIZ.LJ >= 0) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(11);
            int i2 = (i * 60) + calendar.get(12);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getCurFlipperInterval]curTimeStamp:");
            sb.append(i2);
            sb.append(" effectiveTimeStampStart:");
            sb.append(c0hyrLIZ.LIZLLL);
            sb.append(" effectiveTimeStampEnd:");
            sb.append(c0hyrLIZ.LJ);
            C0HTH.LIZ("WidgetDepthsService", StringBuilderCache.release(sb));
            int i3 = c0hyrLIZ.LJ;
            int i4 = c0hyrLIZ.LIZLLL;
            if (i3 > i4) {
                if (i2 < i4 || i2 > i3) {
                    return false;
                }
            } else {
                if (i2 >= i4 || i2 <= i3) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final C0HYR LIZ(Context context) {
        C0HTH.LIZ("WidgetDepthsService", "[getWidgetFlipperDepthsClientConfig]");
        return ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LJJJLIIL();
    }

    public final boolean LIZJ(Context context) {
        C0HTH.LIZ("WidgetDepthsService", "[supportWidgetFlipperDepths]");
        C0HYR c0hyrLIZ = LIZ(context);
        c0hyrLIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[allowWidgetFlipperDepths]enableWidgetFlipperDepths:");
        sb.append(c0hyrLIZ.LIZ);
        C0HTH.LIZ("WidgetDepthsService", StringBuilderCache.release(sb));
        if (!c0hyrLIZ.LIZ) {
            C0HTH.LIZ("WidgetDepthsService", "[supportWidgetFlipperDepths]return false because enableWidgetLiveDepths from sdk settings is false");
            return false;
        }
        C0HTH.LIZ("WidgetDepthsService", "[allowWidgetFlipperDepths]return true");
        IHostWidgetService hostWidgetService = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getHostWidgetService();
        if (hostWidgetService == null) {
            C0HTH.LIZ("WidgetDepthsService", "[supportWidgetFlipperDepths]return false because hostWidgetService is null");
            return false;
        }
        if (!hostWidgetService.isWidgetUser()) {
            C0HTH.LIZ("WidgetDepthsService", "[supportWidgetFlipperDepths]return false because hostWidgetService.isWidgetUser() is false");
            return false;
        }
        C0HTH.LIZ("WidgetDepthsService", "[supportWidgetFlipperDepths]return true");
        return true;
    }

    public C0HXP(Context context) {
        HashMap map = new HashMap();
        this.LIZIZ = map;
        this.LIZ = context;
        map.put(3, Integer.valueOf(R.layout.__res_0x7f0d2c19));
        map.put(6, Integer.valueOf(R.layout.__res_0x7f0d2c1e));
        map.put(10, Integer.valueOf(R.layout.__res_0x7f0d2c13));
        map.put(15, Integer.valueOf(R.layout.__res_0x7f0d2c16));
        map.put(30, Integer.valueOf(R.layout.__res_0x7f0d2c1a));
        map.put(45, Integer.valueOf(R.layout.__res_0x7f0d2c1d));
        map.put(60, Integer.valueOf(R.layout.__res_0x7f0d2c1f));
        map.put(120, Integer.valueOf(R.layout.__res_0x7f0d2c15));
        map.put(180, Integer.valueOf(R.layout.__res_0x7f0d2c17));
        map.put(Integer.valueOf(ReportExperiment.MASK_REPORT), Integer.valueOf(R.layout.__res_0x7f0d2c18));
        map.put(300, Integer.valueOf(R.layout.__res_0x7f0d2c1b));
        map.put(3600, Integer.valueOf(R.layout.__res_0x7f0d2c1c));
        map.put(10800, Integer.valueOf(R.layout.__res_0x7f0d2c14));
    }
}
