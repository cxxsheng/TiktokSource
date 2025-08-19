package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("awe_feed_sticker_card_config")
/* renamed from: X.0ks8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340250ks8 {
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tt-obj/002c30462373f6c8f5c7fd1177575951.m4a", "https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tos-ag-v-0000/6cd4a144b87f47d2a0b7e4cb9fa34418", "https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tos-ag-v-0000/fcb39f8f158046db9777a8c97f50ca06", "https://sf3-cdn-tos.douyinstatic.com/obj/iesmusic-cn-local/v1/tt-obj/8065e0bed0204dfbbc7bdc7fe691729b.m4a");
    public static final C1340270ksA LIZIZ;

    static {
        C1340270ksA c1340270ksA = new C1340270ksA("试用特效", "https://p3.douyinpic.com/aweme-client-static-resource/feed-multi-sticker-card-bg.webp~tplv-obj.image", LIZ, 2, 10, 1, 2, 3, 30, 15);
        C1340270ksA c1340270ksA2 = (C1340270ksA) SettingsManager.getInstance().getValueSafely("awe_feed_sticker_card_config", C1340270ksA.class, c1340270ksA);
        if (c1340270ksA2 != null) {
            c1340270ksA = c1340270ksA2;
        }
        LIZIZ = c1340270ksA;
    }
}
