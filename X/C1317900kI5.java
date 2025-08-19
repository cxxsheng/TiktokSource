package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.FeedCancellableUXStyle;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.FeedUserRestUXStyle;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.FeedUserSleepUXStyle;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0kI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317900kI5<MaskStyleConfig> implements InterfaceC1317890kI4 {
    public static final /* synthetic */ int LJ = 0;
    public final C1317600kHb LIZ;
    public final InterfaceC1317960kIB<MaskStyleConfig> LIZIZ;
    public final InterfaceC1317970kIC<MaskStyleConfig> LIZJ;
    public final Lazy LIZLLL;

    public final Map<String, String> LIZLLL() {
        return (Map) this.LIZLLL.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1317890kI4
    public final void LIZ(C1316710kGA c1316710kGA) {
        C1318010kIG c1318010kIG;
        if (c1316710kGA != null && (c1318010kIG = c1316710kGA.LJFF) != null) {
            Map<String, String> mapLIZLLL = LIZLLL();
            String str = c1318010kIG.LJ;
            String aid = c1318010kIG.LIZ.getAid();
            String str2 = "";
            if (aid == null) {
                aid = "";
            }
            mapLIZLLL.put(str, aid);
            String str3 = c1318010kIG.LJ;
            switch (str3.hashCode()) {
                case -1655966961:
                    if (str3.equals("activity")) {
                        C1317600kHb c1317600kHb = this.LIZ;
                        String aid2 = c1318010kIG.LIZ.getAid();
                        if (aid2 != null) {
                            str2 = aid2;
                        }
                        c1317600kHb.getClass();
                        C1317600kHb.LJJJJJ.storeString(c1317600kHb.LJIJJ, str2);
                        break;
                    }
                    break;
                case -4264595:
                    if (str3.equals("relax_day")) {
                        C1317600kHb c1317600kHb2 = this.LIZ;
                        String aid3 = c1318010kIG.LIZ.getAid();
                        if (aid3 != null) {
                            str2 = aid3;
                        }
                        c1317600kHb2.getClass();
                        C1317600kHb.LJJJJJ.storeString(c1317600kHb2.LJIILJJIL, str2);
                        break;
                    }
                    break;
                case 109522647:
                    if (str3.equals("sleep")) {
                        C1317600kHb c1317600kHb3 = this.LIZ;
                        String aid4 = c1318010kIG.LIZ.getAid();
                        if (aid4 != null) {
                            str2 = aid4;
                        }
                        c1317600kHb3.getClass();
                        C1317600kHb.LJJJJJ.storeString(c1317600kHb3.LJIILLIIL, str2);
                        break;
                    }
                    break;
                case 206151081:
                    if (str3.equals("relax_night")) {
                        C1317600kHb c1317600kHb4 = this.LIZ;
                        String aid5 = c1318010kIG.LIZ.getAid();
                        if (aid5 != null) {
                            str2 = aid5;
                        }
                        c1317600kHb4.getClass();
                        C1317600kHb.LJJJJJ.storeString(c1317600kHb4.LJIILL, str2);
                        break;
                    }
                    break;
                case 872769770:
                    if (str3.equals("block_day")) {
                        String aid6 = c1318010kIG.LIZ.getAid();
                        if (aid6 != null) {
                            str2 = aid6;
                        }
                        C1317600kHb c1317600kHb5 = this.LIZ;
                        c1317600kHb5.getClass();
                        Keva keva = C1317600kHb.LJJJJJ;
                        keva.storeString(c1317600kHb5.LJIIZILJ, str2);
                        C1317600kHb c1317600kHb6 = this.LIZ;
                        c1317600kHb6.getClass();
                        keva.storeString(c1317600kHb6.LJIJI, "block_day");
                        break;
                    }
                    break;
                case 1222585830:
                    if (str3.equals("block_night")) {
                        String aid7 = c1318010kIG.LIZ.getAid();
                        if (aid7 != null) {
                            str2 = aid7;
                        }
                        C1317600kHb c1317600kHb7 = this.LIZ;
                        c1317600kHb7.getClass();
                        Keva keva2 = C1317600kHb.LJJJJJ;
                        keva2.storeString(c1317600kHb7.LJIJ, str2);
                        C1317600kHb c1317600kHb8 = this.LIZ;
                        c1317600kHb8.getClass();
                        keva2.storeString(c1317600kHb8.LJIJI, "block_night");
                        break;
                    }
                    break;
            }
        }
    }

    public C1317900kI5(C1317600kHb persistence, C1317930kI8 configSource) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        Intrinsics.checkNotNullParameter(configSource, "configSource");
        this.LIZ = persistence;
        this.LIZIZ = configSource;
        this.LIZJ = configSource.LIZ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, (C1317900kI5<Object>) 157));
    }

    public final C1316840kGN LJFF(Context context, RemindEvent remindEvent) {
        MaskStyleConfig maskstyleconfigPrevious;
        Aweme awemeLJFF;
        int iIntValue;
        int iIntValue2;
        String string = C1317600kHb.LJJJJJ.getString(this.LIZ.LJIJI, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(string, "block_day")) {
            String str = LIZLLL().get("block_day");
            List<MaskStyleConfig> listLIZJ = this.LIZIZ.LIZJ();
            ListIterator<MaskStyleConfig> listIterator = listLIZJ.listIterator(listLIZJ.size());
            while (listIterator.hasPrevious()) {
                maskstyleconfigPrevious = listIterator.previous();
                if (Intrinsics.areEqual(this.LIZJ.LIZ(maskstyleconfigPrevious), str)) {
                    if (maskstyleconfigPrevious != null || (awemeLJFF = this.LIZIZ.LJFF(maskstyleconfigPrevious)) == null) {
                        return null;
                    }
                    Integer numLIZJ = this.LIZJ.LIZJ(maskstyleconfigPrevious);
                    if (numLIZJ != null) {
                        iIntValue = numLIZJ.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    Integer numLJ = this.LIZJ.LJ(maskstyleconfigPrevious);
                    if (numLJ != null) {
                        iIntValue2 = numLJ.intValue();
                    } else {
                        iIntValue2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                    }
                    C1318010kIG c1318010kIG = new C1318010kIG("official", awemeLJFF, string, iIntValue, iIntValue2);
                    AntiAddictionNoticeComponent.a.getClass();
                    return new C1316840kGN(context, remindEvent, c1318010kIG, AntiAddictionNoticeComponent.LJFF());
                }
            }
        } else {
            if (!Intrinsics.areEqual(string, "block_night")) {
                return null;
            }
            String str2 = LIZLLL().get("block_night");
            List<MaskStyleConfig> listLIZIZ = this.LIZIZ.LIZIZ();
            ListIterator<MaskStyleConfig> listIterator2 = listLIZIZ.listIterator(listLIZIZ.size());
            while (listIterator2.hasPrevious()) {
                maskstyleconfigPrevious = listIterator2.previous();
                if (Intrinsics.areEqual(this.LIZJ.LIZ(maskstyleconfigPrevious), str2)) {
                    if (maskstyleconfigPrevious != null) {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0168  */
    @Override // X.InterfaceC1317890kI4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1316710kGA LIZIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317900kI5.LIZIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent, java.lang.String):X.0kGA");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1316710kGA LIZJ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317900kI5.LIZJ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent, java.lang.String):X.0kGA");
    }

    public static C1316710kGA LJ(Context context, RemindEvent remindEvent, C1316730kGC c1316730kGC, C1318010kIG c1318010kIG, String str) {
        C1317500kHR c1317500kHRLJFF;
        if (remindEvent.LJIIIZ() == 2) {
            return new FeedCancellableUXStyle(context, remindEvent, c1316730kGC, c1318010kIG, str);
        }
        if (remindEvent.LJIIIZ() == 4) {
            return new FeedUserRestUXStyle(context, remindEvent, c1316730kGC, c1318010kIG, str);
        }
        if (remindEvent.LJIIIZ() != 5 && remindEvent.LJIIIZ() != 16) {
            if (remindEvent.LJIIIZ() == 3) {
                if (remindEvent.LIZIZ() > 0) {
                    AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
                    Platform platform = Platform.LIZ;
                    long jLIZIZ = remindEvent.LIZIZ();
                    platform.getClass();
                    LongRange periodRange = Platform.LIZLLL(5, jLIZIZ);
                    antiAddictionNoticeComponent.getClass();
                    Intrinsics.checkNotNullParameter(periodRange, "periodRange");
                    c1317500kHRLJFF = AntiAddictionNoticeComponent.h.LIZLLL(periodRange);
                } else {
                    AntiAddictionNoticeComponent.a.getClass();
                    c1317500kHRLJFF = AntiAddictionNoticeComponent.LJFF();
                }
                return new C1316840kGN(context, remindEvent, c1318010kIG, c1317500kHRLJFF);
            }
            return null;
        }
        return new FeedUserSleepUXStyle(context, remindEvent, c1316730kGC, c1318010kIG, str);
    }
}
