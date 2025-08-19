package X;

import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule$requestItemInfo$2;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0Gn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430130Gn2 extends C107W {
    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return false;
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(LIZLLL()), Dispatchers.getMain().plus(new C430140Gn3(CoroutineExceptionHandler.Key, this)), null, new CooperationInfoItemModule$requestItemInfo$2(this, user, null), 2, null);
    }

    public static void LJIIJJI(Map map, EventMapBuilder eventMapBuilder) {
        Set<Map.Entry> setEntrySet;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                eventMapBuilder.appendParam((String) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
        }
    }
}
