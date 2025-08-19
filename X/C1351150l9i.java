package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

@SettingsKey("aweme_listen_reverse_play_allow_list")
/* renamed from: X.0l9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1351150l9i {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static boolean LIZ(EntranceParam entranceParam) {
        String str;
        ArrayList arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("aweme_listen_reverse_play_allow_list", ArrayList.class, LIZ);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_homepage", "douyinselect_homepage_my_tab"});
        String str2 = null;
        if (entranceParam != null) {
            str = entranceParam.a;
        } else {
            str = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, str)) {
            if (entranceParam != null) {
                str2 = entranceParam.p;
            }
            return CollectionsKt___CollectionsKt.contains(arrayList, str2);
        }
        if (entranceParam != null) {
            str2 = entranceParam.a;
        }
        return CollectionsKt___CollectionsKt.contains(arrayList, str2);
    }
}
