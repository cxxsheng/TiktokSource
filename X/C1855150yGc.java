package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.datasource.NetCircleGroupDataDataSource;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0yGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855150yGc<T> implements Observer {
    public static final C1855150yGc<T> a = new C1855150yGc<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Set<String> stringSet = C1855160yGd.LIZ().LIZ.getStringSet("net_group_list", new HashSet());
            if (stringSet != null) {
                NetCircleGroupDataDataSource.LIZ.getClass();
                NetCircleGroupDataDataSource.LIZJ(0, stringSet);
            }
            Collection<ChatRelation> collectionValues = C1855400yH1.LIZ.LJIJ(ActivityType.Group, 2).values();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(((ChatRelation) it.next()).getConversationId());
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next != null) {
                    linkedHashSet.add(next);
                }
            }
            if (!linkedHashSet.isEmpty()) {
                NetCircleGroupDataDataSource.LIZ.getClass();
                NetCircleGroupDataDataSource.LIZJ(1, linkedHashSet);
            }
        }
    }
}
