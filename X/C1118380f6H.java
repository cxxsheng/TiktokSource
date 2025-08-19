package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.IaCSearchKt;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithHotspotProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0f6H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118380f6H extends AbsSearchWidgetHelper {
    public static final C1118380f6H LJFF = new C1118380f6H();
    public static final String LJI = "SearchWidgetHelper";
    public static final String LJII = IaCSearchKt.getSearch(IaC.INSTANCE).LIZ();
    public static final Class<?>[] LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Class[]] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new Class[]{SearchWidgetWordWithHotspotProvider.class, SearchWidgetWordWithToolsProvider.class, SearchWidgetWordWithToolsProvider2.class};
        }
        LJIIIIZZ = (Class[]) callScope.getCallResult().value;
    }
}
