package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("topic_detail_tabs_config")
/* renamed from: X.0kbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329860kbN {
    public static final List<C1329870kbO> LIZ;
    public static final List<C1329870kbO> LIZIZ;

    static {
        List<C1329870kbO> list;
        List<C1329870kbO> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1329870kbO("general", "综合"), new C1329870kbO("new", "最新"), new C1329870kbO("hot", "最热"), new C1329870kbO("similar", "相似话题"));
        LIZ = listMutableListOf;
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("topic_detail_tabs_config", C1329870kbO[].class, null);
        if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
            listMutableListOf = list;
        }
        LIZIZ = listMutableListOf;
    }
}
