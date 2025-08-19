package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService;
import java.util.Arrays;
import java.util.Date;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535250KsC implements IMemoriesRepoService.ITopOnlineFlashback {
    public static final C535250KsC LIZ = new C535250KsC();

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append("_hidden_versions");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_top_online_flashback_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentSecUserID());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService.ITopOnlineFlashback
    public final String getPreIconTypeShow() {
        String str = C535270KsE.LIZ.format(new Date());
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append("_icon_type_%s");
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return keva.getString(str2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService.ITopOnlineFlashback
    public final void storeIconTypeShow(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String str = C535270KsE.LIZ.format(new Date());
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append("_icon_type_%s");
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        keva.storeString(str2, version);
    }

    public static Integer LIZ(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append("_first_authority_past_type");
        sb.append(StringBuilderCache.release(sb2));
        sb.append('_');
        sb.append(albumKey);
        int i = C535270KsE.LIZIZ.getInt(StringBuilderCache.release(sb), -1);
        if (CollectionsKt__CollectionsKt.arrayListOf(0, 1, 2).contains(Integer.valueOf(i))) {
            return Integer.valueOf(i);
        }
        return null;
    }
}
