package X;

import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.cta.entrance.TopLeftPlaceHolderExp;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.1BSC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BSC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    public static List LIZ() {
        String str;
        if (((Boolean) TopLeftPlaceHolderExp.LIZ.getValue()).booleanValue()) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            String strLJI = C2208461BOv.LIZIZ().LJI();
            if (strLJI != null) {
                return CollectionsKt__CollectionsJVMKt.listOf(new C966080b8d(strLJI, null));
            }
        }
        if (C1226270huI.LIZIZ.LIZIZ()) {
            str = "homepage_left_login";
        } else if (HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "homepage_left_sidebar";
            }
            str = (String) callScope.getCallResult().value;
        } else {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Boolean.valueOf(FamiliarTabService.INSTANCE.cornerExtensionsService().LIZ());
            }
            if (((Boolean) callScope2.getCallResult().value).booleanValue()) {
                str = "homepage_left_extension_component";
            } else {
                str = "homepage_left_scan";
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C966080b8d(str, null));
    }
}
