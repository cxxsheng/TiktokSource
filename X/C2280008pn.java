package X;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import java.util.Comparator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.08pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2280008pn<T> implements Comparator {
    public static final C2280008pn<T> a = new C2280008pn<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Set<IResolution> setKeySet = C20186113rs.LIZJ.keySet();
        return CollectionsKt___CollectionsKt.indexOf(setKeySet, obj) - CollectionsKt___CollectionsKt.indexOf(setKeySet, obj2);
    }
}
