package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018807ol extends ViewModel {
    public final MutableLiveData<Map<Long, ActionsOnFavoritesVideos>> a;

    public C2018807ol() {
        new MutableLiveData();
        new MutableLiveData();
        this.a = new MutableLiveData<>();
    }

    public final void Yk1(Long l, ActionsOnFavoritesVideos action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (l != null) {
            l.longValue();
            Map<Long, ActionsOnFavoritesVideos> value = this.a.getValue();
            if (value == null) {
                value = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(l, action));
            } else {
                value.put(l, action);
            }
            this.a.setValue(value);
        }
    }
}
