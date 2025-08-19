package X;

import android.text.format.DateUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardLocalDebugTool;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8400039v {
    public static boolean LIZ(String scene) {
        int iIntValue;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        CreationFeedCardLocalDebugTool.LIZ();
        Keva kevaLIZ = C429701f2.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next_creation_card_insert_time_");
        sb.append(scene);
        if (System.currentTimeMillis() >= kevaLIZ.getLong(StringBuilderCache.release(sb), 0L)) {
            CreationFeedCardLocalDebugTool.LIZ();
            C8402039x c8402039xLIZ = CreationFeedCardMigrate.LIZ(scene);
            if (c8402039xLIZ != null && (numLIZ = c8402039xLIZ.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 1;
            }
            Keva kevaLIZ2 = C429701f2.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("display_count_");
            sb2.append(scene);
            int i = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
            Keva kevaLIZ3 = C429701f2.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("display_date_");
            sb3.append(scene);
            if (!DateUtils.isToday(kevaLIZ3.getLong(StringBuilderCache.release(sb3), 0L)) || iIntValue > i) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(FeedParam feedParam, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "<this>");
        AlienCardTemplateManager.LIZ.getClass();
        return AlienCardTemplateManager.LJIL(feedParam);
    }

    public static void LIZJ(FeedParam feedParam, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
    }
}
