package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.groupon.session.SessionParamsType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C518401tL extends ViewModel {
    public static final /* synthetic */ int a = 0;

    public static void Yk1(String sessionId, String key, Object value, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public static void Zk1(String sessionId, HashMap params, SessionParamsType type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Map<NearbyPageType, String> map = C0GCK.LIZ;
        C518301tK.LIZ.remove("nearby_error");
    }
}
