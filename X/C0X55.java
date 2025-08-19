package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0X55, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X55 {
    public static void LIZ() {
        if (C0X56.p) {
            int iCurrentSetting = TiktokSkinHelper.currentSetting();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("show_scene", C0X56.f2422m);
            eventMapBuilder.appendParam("show_reason", C0X56.l);
            eventMapBuilder.appendParam("show_cnt", C0X56.j);
            eventMapBuilder.appendParam("enter_setting", Boolean.valueOf(C0X56.n));
            eventMapBuilder.appendParam("last_ret", C0X56.o);
            eventMapBuilder.appendParam("show_ret", iCurrentSetting);
            C0X4Y.LIZIZ("prf_theme_guide_for_power", eventMapBuilder.builder());
            C0X56.p = false;
            C0X56.b.storeBoolean(C0X56.i, C0X56.p);
        }
    }
}
