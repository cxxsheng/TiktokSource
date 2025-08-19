package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

@SettingsKey("awe_anti_addict_push_text")
/* renamed from: X.0VsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815600VsJ {
    public static final C815600VsJ LIZ = new C815600VsJ();

    @Group
    public static final C777070UTm LIZIZ;
    public static final C777070UTm LIZJ;

    public static C815610VsK LIZ() {
        String str = "";
        if (FastTimeManagerRemindHelper.LIZJ(1)) {
            C777070UTm c777070UTm = LIZJ;
            C2246471CpW c2246471CpW = (C2246471CpW) CollectionsKt___CollectionsKt.random(c777070UTm.LJFF(), Random.Default);
            List<Integer> listLIZLLL = c777070UTm.LIZLLL();
            if (listLIZLLL == null) {
                listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
            }
            String strLJ = c777070UTm.LJ();
            if (strLJ != null) {
                str = strLJ;
            }
            return new C815610VsK(c2246471CpW, listLIZLLL, str, NoticeType.Night);
        }
        C777070UTm c777070UTm2 = LIZJ;
        C2246471CpW c2246471CpW2 = (C2246471CpW) CollectionsKt___CollectionsKt.random(c777070UTm2.LIZJ(), Random.Default);
        List<Integer> listLIZ = c777070UTm2.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        String strLIZIZ = c777070UTm2.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        return new C815610VsK(c2246471CpW2, listLIZ, str, NoticeType.Day);
    }

    static {
        C777070UTm c777070UTm;
        AhaUtil.Companion.getClass();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111e1d);
        if (strLJFF == null) {
            strLJFF = "";
        }
        LIZIZ = new C777070UTm(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{60, 120, 180}), "设置休息提醒间隔", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2300, 0, 100}), "设置睡眠提醒时间", CollectionsKt__CollectionsJVMKt.listOf(new C2246471CpW("", "", "", "#FAFDFF", "#F3F9FF", "0x99FFFFFF", strLJFF, "#161823", "设置提醒", "#FE2C55", "", "")), CollectionsKt__CollectionsJVMKt.listOf(new C2246471CpW("", "", "", "#F4F9FF", "#EAECFF", "0x99FFFFFF", strLJFF, "#161823", "设置提醒", "#FE2C55", "", "")));
        try {
            Object value = SettingsManager.getInstance().getValue("awe_anti_addict_push_text", C777070UTm.class);
            Intrinsics.checkNotNull(value);
            c777070UTm = (C777070UTm) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.set1.AntiAddictionPushTextSetting", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c777070UTm = LIZIZ;
        }
        LIZJ = c777070UTm;
    }
}
