package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;

@SettingsKey("im_video_encode_opt")
/* renamed from: X.015D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015D {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Integer num) {
        List<Integer> list;
        if (SettingsManager.getInstance().getBooleanValue("im_video_encode_opt", true) && (list = AnonymousClass0159.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (num != null && iIntValue == num.intValue()) {
                    return true;
                }
                arrayList.add(Unit.INSTANCE);
            }
            return false;
        }
        return false;
    }
}
