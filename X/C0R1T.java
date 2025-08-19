package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.EnableQuickShootOptimizationNeed24;
import com.ss.android.ugc.aweme.experiment.EnableRememberSplitShootMode;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1T, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1T {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("repo_quick_shoot");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static void LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!((Boolean) EnableRememberSplitShootMode.LIZ.getValue()).booleanValue()) {
            return;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_split_shoot_mode-");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        keva.storeString(StringBuilderCache.release(sb), tag);
    }

    public static String LIZ(boolean z) {
        if (z && (!((Boolean) EnableQuickShootOptimizationNeed24.LIZ.getValue()).booleanValue() || C2268221DjV.LIZ().getAccountService().getCurUser().recommendAgeStage <= 2)) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            return FamiliarRecordPageUtil.LIZLLL;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_quick_shoot_mode-");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        String strRelease = StringBuilderCache.release(sb);
        FamiliarRecordPageUtil.LIZJ.getClass();
        String string = keva.getString(strRelease, FamiliarRecordPageUtil.LJFF);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LIZIZ(int i, String str) {
        if (!Intrinsics.areEqual(str, "single_song") && !Intrinsics.areEqual(str, "prop_page") && !Intrinsics.areEqual(str, "flash_mob_detail") && !Intrinsics.areEqual(str, "flash_mob_page") && !Intrinsics.areEqual(str, "flash_mob_sticker")) {
            return;
        }
        LIZ.storeInt("key_music_detail_record_landing_strategy", i);
    }
}
