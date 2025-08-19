package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkColorFilter$1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.08y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331708y8 {
    public final Map<String, Boolean> LIZ = new LinkedHashMap();
    public final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(new CoroutineName("BottomTabBadgeAntiBurnCheck")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C2331808y9(CoroutineExceptionHandler.Key)));

    public final void LIZ(View view, String uiType) {
        Intrinsics.checkNotNullParameter(uiType, "uiType");
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = ((LinkedHashMap) this.LIZ).get(uiType);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.LIZ.put(uiType, bool);
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new BottomTabAntiBurnCheck$checkColorFilter$1(view, uiType, this, null), 3, null).invokeOnCompletion(new ALambdaS130S1100000_4(this, uiType, 6));
    }
}
