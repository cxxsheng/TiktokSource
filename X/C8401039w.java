package X;

import android.text.format.DateUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFrequencyControlStrategy;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8401039w extends AbstractC1674240tYp {
    public final String l;

    public C8401039w(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.l = scene;
    }

    @Override // X.AbstractC1674240tYp
    public final void LJIJI(boolean z) {
        float fFloatValue;
        Float fLIZIZ;
        if (Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE)) {
            String scene = this.l;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Keva kevaLIZ = C429701f2.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("next_creation_card_insert_time_");
            sb.append(scene);
            if (System.currentTimeMillis() >= kevaLIZ.getLong(StringBuilderCache.release(sb), 0L)) {
                Keva kevaLIZ2 = C429701f2.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("display_date_");
                sb2.append(scene);
                boolean zIsToday = DateUtils.isToday(kevaLIZ2.getLong(StringBuilderCache.release(sb2), 0L));
                int i = 1;
                if (zIsToday) {
                    Keva kevaLIZ3 = C429701f2.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("display_count_");
                    sb3.append(scene);
                    i = 1 + kevaLIZ3.getInt(StringBuilderCache.release(sb3), 0);
                }
                Keva kevaLIZ4 = C429701f2.LIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("display_count_");
                sb4.append(scene);
                kevaLIZ4.storeInt(StringBuilderCache.release(sb4), i);
                Keva kevaLIZ5 = C429701f2.LIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("display_date_");
                sb5.append(scene);
                kevaLIZ5.storeLong(StringBuilderCache.release(sb5), System.currentTimeMillis());
                DisableFrequencyControlStrategy.LIZ();
                C8402039x c8402039xLIZ = CreationFeedCardMigrate.LIZ(scene);
                if (c8402039xLIZ != null && (fLIZIZ = c8402039xLIZ.LIZIZ()) != null) {
                    fFloatValue = fLIZIZ.floatValue();
                } else {
                    fFloatValue = 240.0f;
                }
                long jCurrentTimeMillis = ((long) (fFloatValue * 60 * 1000)) + System.currentTimeMillis();
                Keva kevaLIZ6 = C429701f2.LIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("next_creation_card_insert_time_");
                sb6.append(scene);
                kevaLIZ6.storeLong(StringBuilderCache.release(sb6), jCurrentTimeMillis);
            }
        }
    }
}
