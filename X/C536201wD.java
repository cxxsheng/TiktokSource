package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

@SettingsKey("profile_like_transfer_to_favorite_settings")
/* renamed from: X.01wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536201wD {
    public static final List<Long> LIZ;

    static {
        List<Long> listLIZ;
        List<Long> listLIZ2;
        C536301wE c536301wE = new C536301wE(CollectionsKt__CollectionsKt.emptyList());
        C536301wE c536301wE2 = (C536301wE) SettingsManager.getInstance().getValueSafely("profile_like_transfer_to_favorite_settings", C536301wE.class, c536301wE);
        if ((c536301wE2 == null || (listLIZ2 = c536301wE2.LIZ()) == null || (listLIZ = CollectionsKt___CollectionsKt.toList(listLIZ2)) == null) && (listLIZ = c536301wE.LIZ()) == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZ = listLIZ;
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        List<VideoTagStruct> list = aweme.videoTag;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (LIZ.contains(Long.valueOf(((VideoTagStruct) it.next()).tagId))) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
