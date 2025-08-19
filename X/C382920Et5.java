package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friends.friendlist.RelationType;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Et5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382920Et5 {
    public Map<Integer, ? extends Set<String>> LIZ = new LinkedHashMap();
    public Disposable LIZIZ;
    public LifecycleOwner LIZJ;
    public InterfaceC382930Et6 LIZLLL;

    public final boolean LIZJ(List<? extends User> list) {
        boolean z = false;
        if (list != null && !list.isEmpty() && !this.LIZ.isEmpty()) {
            for (User user : list) {
                for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
                    if (CollectionsKt___CollectionsKt.contains((Iterable) entry.getValue(), user.getUid())) {
                        C19302110Wq.LIZIZ(user, (Integer) entry.getKey());
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void LIZ(String str, Function1<? super User, Unit> function1) {
        User userLIZ;
        InterfaceC382930Et6 interfaceC382930Et6 = this.LIZLLL;
        if (interfaceC382930Et6 != null && (userLIZ = interfaceC382930Et6.LIZ(str)) != null) {
            function1.invoke(userLIZ);
            InterfaceC382930Et6 interfaceC382930Et62 = this.LIZLLL;
            if (interfaceC382930Et62 != null) {
                interfaceC382930Et62.LIZIZ(userLIZ);
            }
        }
    }

    public final void LIZIZ(RelationType relationType, String str, boolean z) {
        if (str == null) {
            return;
        }
        Set set = (Set) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(relationType.getValue()));
        if (set != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPrivacyRelationChange ");
            sb.append(relationType);
            sb.append(", ");
            sb.append(z);
            sb.append(", ");
            sb.append(str);
            MateListUtils.LJI("mate_list_repo", StringBuilderCache.release(sb));
            if (z) {
                set.add(str);
            } else {
                set.remove(str);
            }
        }
    }
}
