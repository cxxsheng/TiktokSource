package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317600kHb {
    public static final C1317630kHe LJJJJIZL = new C1317630kHe();
    public static final Keva LJJJJJ = Keva.getRepo("anti_addiction_display_state");
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public C1317660kHh LJJIIZI;
    public C1316650kG4 LJJIJ;
    public List<C1318070kIM> LJJIJIIJI;
    public C1317570kHY LJJIJIIJIL;
    public Map<String, Integer> LJJIJIL;
    public C1317650kHg LJJIJL;
    public C0UY2 LJJIJLIJ;
    public C1318850kJc LJJIL;
    public int LJJIZ;
    public final String LJJJ;
    public final String LJJJI;
    public final AtomicBoolean LJJJIL;
    public List<C1318080kIN> LJJJJ;
    public List<C1318070kIM> LJJJJI;

    public final C1314450kCW LIZIZ() {
        Keva keva = LJJJJJ;
        if (!keva.contains(this.LJJJ)) {
            return null;
        }
        try {
            return (C1314450kCW) GsonUtil.fromJson(keva.getString(this.LJJJ, ""), C1314450kCW.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "gcusrel10sty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final C1314450kCW LIZJ() {
        Keva keva = LJJJJJ;
        if (!keva.contains(this.LJJJI)) {
            return null;
        }
        try {
            return (C1314450kCW) GsonUtil.fromJson(keva.getString(this.LJJJI, ""), C1314450kCW.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "gcusslesty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final RemindEvent LIZLLL() {
        Keva keva = LJJJJJ;
        if (!keva.contains(this.LJI)) {
            return null;
        }
        try {
            return (RemindEvent) GsonUtil.fromJson(keva.getString(this.LJI, ""), RemindEvent.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "gkeealie", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final RemindEvent LJI() {
        Keva keva = LJJJJJ;
        if (!keva.contains(this.LJFF)) {
            return null;
        }
        try {
            return (RemindEvent) GsonUtil.fromJson(keva.getString(this.LJFF, ""), RemindEvent.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "glassev2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LJII() {
        Keva keva = LJJJJJ;
        String string = keva.getString(this.LJIIIZ, "");
        int length = string.length();
        int i = C012V.LIZ;
        int i2 = C012V.LIZ;
        if (length <= i2) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        keva.storeString(this.LJIIIZ, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previousDisplayRelieveAwemePassback length ");
        sb.append(string.length());
        sb.append(" over limitation ");
        sb.append(i2);
        sb.append(", clear");
        ALog.i("DisplayStatePersistence", StringBuilderCache.release(sb));
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: all -> 0x0227, TryCatch #4 {, blocks: (B:7:0x0018, B:9:0x0020, B:11:0x0033, B:13:0x0039, B:17:0x0069, B:21:0x0072, B:22:0x0076, B:24:0x007c, B:26:0x0082, B:27:0x0086, B:29:0x008c, B:30:0x0090, B:34:0x00ac, B:36:0x00b2, B:40:0x00e2, B:42:0x00f7, B:44:0x00fd, B:48:0x012d, B:50:0x0142, B:52:0x0148, B:56:0x0178, B:58:0x018d, B:60:0x0193, B:64:0x01c3, B:66:0x01d8, B:68:0x01de, B:72:0x020e, B:74:0x0216, B:75:0x021a, B:70:0x01f1, B:62:0x01a6, B:54:0x015b, B:46:0x0110, B:38:0x00c5, B:15:0x004c), top: B:89:0x0018, inners: #0, #1, #2, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0216 A[Catch: all -> 0x0227, TryCatch #4 {, blocks: (B:7:0x0018, B:9:0x0020, B:11:0x0033, B:13:0x0039, B:17:0x0069, B:21:0x0072, B:22:0x0076, B:24:0x007c, B:26:0x0082, B:27:0x0086, B:29:0x008c, B:30:0x0090, B:34:0x00ac, B:36:0x00b2, B:40:0x00e2, B:42:0x00f7, B:44:0x00fd, B:48:0x012d, B:50:0x0142, B:52:0x0148, B:56:0x0178, B:58:0x018d, B:60:0x0193, B:64:0x01c3, B:66:0x01d8, B:68:0x01de, B:72:0x020e, B:74:0x0216, B:75:0x021a, B:70:0x01f1, B:62:0x01a6, B:54:0x015b, B:46:0x0110, B:38:0x00c5, B:15:0x004c), top: B:89:0x0018, inners: #0, #1, #2, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317600kHb.LIZ():void");
    }

    public final String LJ(RemindEvent remindEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(remindEvent.getId());
        sb.append("- ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final String LJFF(RemindEvent remindEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ(remindEvent));
        sb.append('-');
        sb.append(remindEvent.LJIIL());
        return StringBuilderCache.release(sb);
    }

    public final String LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJ(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = LJJJJJ;
        String str = this.LIZIZ;
        Platform.LIZ.getClass();
        keva.storeLong(str, System.currentTimeMillis());
        keva.storeString(this.LJ, GsonUtil.toJson(event));
    }

    public final void LJIIJJI(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = LJJJJJ;
        String str = this.LIZJ;
        Platform.LIZ.getClass();
        keva.storeLong(str, System.currentTimeMillis());
        keva.storeString(this.LJFF, GsonUtil.toJson(event));
    }

    public final void LJIIL(RemindEvent remindEvent) {
        if (remindEvent == null) {
            LJJJJJ.erase(this.LJI);
        } else {
            LJJJJJ.storeString(this.LJI, GsonUtil.toJson(remindEvent));
        }
    }

    public final void LJIILIIL(C1314450kCW c1314450kCW) {
        if (c1314450kCW == null) {
            LJJJJJ.erase(this.LJJJ);
        } else {
            LJJJJJ.storeString(this.LJJJ, GsonUtil.toJson(c1314450kCW));
        }
    }

    public final void LJIILJJIL(C1314450kCW c1314450kCW) {
        if (c1314450kCW == null) {
            LJJJJJ.erase(this.LJJJI);
        } else {
            LJJJJJ.storeString(this.LJJJI, GsonUtil.toJson(c1314450kCW));
        }
    }

    public final void LJIILL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length();
        int i = C012V.LIZ;
        if (length <= i) {
            LJJJJJ.storeString(this.LJIIIZ, value);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previousDisplayRelieveAwemePassbacklength ");
        sb.append(value.length());
        sb.append(" over limitation ");
        sb.append(i);
        sb.append(", ignore storeString");
        ALog.i("DisplayStatePersistence", StringBuilderCache.release(sb));
    }

    public C1317600kHb(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_remind_show_time_");
        sb.append(tag);
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_remind_show_time_v2_");
        sb2.append(tag);
        this.LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_time_lock_showing_");
        sb3.append(tag);
        this.LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("key_remind_show_event_");
        sb4.append(tag);
        this.LJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("key_remind_show_event_v2_");
        sb5.append(tag);
        this.LJFF = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("key_keep_alive_event_");
        sb6.append(tag);
        this.LJI = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("key_previous_display_relieve_aweme_");
        sb7.append(tag);
        this.LJII = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("key_previous_display_relieve_aweme_time_");
        sb8.append(tag);
        this.LJIIIIZZ = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("key_previous_display_relieve_aweme_passback_");
        sb9.append(tag);
        this.LJIIIZ = StringBuilderCache.release(sb9);
        this.LJIIJ = LJIIIZ("key_previous_display_chime_info");
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("key_replace_event_");
        sb10.append(tag);
        this.LJIIJJI = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("key_sidebar_bubble_config_");
        sb11.append(tag);
        this.LJIIL = StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("key_timing_close_config_");
        sb12.append(tag);
        this.LJIILIIL = StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("has_verified_");
        sb13.append(tag);
        StringBuilderCache.release(sb13);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("key_used_relax_day_aweme_id_");
        sb14.append(tag);
        this.LJIILJJIL = StringBuilderCache.release(sb14);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("key_used_relax_night_aweme_id_");
        sb15.append(tag);
        this.LJIILL = StringBuilderCache.release(sb15);
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("key_used_sleep_aweme_id_");
        sb16.append(tag);
        this.LJIILLIIL = StringBuilderCache.release(sb16);
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("key_used_block_day_aweme_id_");
        sb17.append(tag);
        this.LJIIZILJ = StringBuilderCache.release(sb17);
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("key_used_block_night_aweme_id_");
        sb18.append(tag);
        this.LJIJ = StringBuilderCache.release(sb18);
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append("key_used_last_block_type_");
        sb19.append(tag);
        this.LJIJI = StringBuilderCache.release(sb19);
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append("key_used_activity_aweme_id_");
        sb20.append(tag);
        this.LJIJJ = StringBuilderCache.release(sb20);
        StringBuilder sb21 = StringBuilderCache.get();
        sb21.append("key_show_relax_remind_downgrade_hint_");
        sb21.append(tag);
        this.LJIJJLI = StringBuilderCache.release(sb21);
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("key_show_sleep_remind_downgrade_hint_");
        sb22.append(tag);
        this.LJIL = StringBuilderCache.release(sb22);
        this.LJJ = LJIIIZ("key_addiction_strategy");
        this.LJJI = LJIIIZ("key_addiction_ui_config");
        this.LJJIFFI = LJIIIZ("key_addiction_system_block_mask_v2");
        this.LJJII = LJIIIZ("key_recent_remind_history");
        this.LJJIII = LJIIIZ("key_recent_accurate_remind_history");
        this.LJJIIJ = LJIIIZ("key_recent_remind_click_history");
        this.LJJIIJZLJL = LJIIIZ("key_addiction_info_cache");
        this.LJJIIZ = LJIIIZ("key_on_time_video_cache");
        StringBuilder sb23 = StringBuilderCache.get();
        sb23.append("key_custom_relax_style_");
        sb23.append(tag);
        this.LJJJ = StringBuilderCache.release(sb23);
        StringBuilder sb24 = StringBuilderCache.get();
        sb24.append("key_custom_sleep_style_");
        sb24.append(tag);
        this.LJJJI = StringBuilderCache.release(sb24);
        this.LJJJIL = new AtomicBoolean(false);
    }

    public final boolean LJIIIIZZ(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Platform.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - LJJJJJ.getLong(this.LIZJ, 0L);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jConvert = unit.convert(jCurrentTimeMillis, timeUnit);
        try {
            RemindEvent remindEventLJI = LJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("V2 距上次展示 ");
            sb.append(timeUnit.toMinutes(jCurrentTimeMillis));
            sb.append(" 分钟, 阈值 ");
            sb.append(unit.toMinutes(j));
            sb.append(" 分钟, ");
            sb.append(remindEventLJI);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "isafrem2sv2", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("jsonError", "Deserialization fail.");
        }
        if (jConvert >= j) {
            return true;
        }
        return false;
    }
}
