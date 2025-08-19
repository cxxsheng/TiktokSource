package X;

import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193010h2e {
    public static final List<AbstractC1559250qZM> LIZ;

    static {
        new C1193010h2e();
        LIZ = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final List<AbstractC1559250qZM> LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC1559250qZM() { // from class: X.19PH
            @Override // X.AbstractC1559250qZM
            public final LynxUIWrapper<? extends View> LIZ(C1572290quO context) {
                Intrinsics.checkNotNullParameter(context, "context");
                IHotSpotFeedService.Companion.getClass();
                return C1331610keC.LIZIZ.createLynxStrokeView(context);
            }
        });
        try {
            arrayListArrayListOf.addAll(ISearchService.Companion.LIZ(ISearchService.LIZ).LLFF().getBehaviorWrappers(providerFactory));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.lyn50", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
        }
        ArrayList arrayList = new ArrayList();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            try {
                new Object() { // from class: X.19Pd
                    static {
                        new Object() { // from class: X.19Pe
                        };
                    }

                    public static List LIZ() {
                        BdpLogger.d("OneCardProvider", "getBehaviorWrappers: begin");
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1559250qZM[]{new AbstractC1559250qZM() { // from class: X.19Pb
                            @Override // X.AbstractC1559250qZM
                            public final LynxUIWrapper<? extends C05X7> LIZ(C1572290quO c1572290quO) {
                                return new C21576119Pg(c1572290quO);
                            }
                        }, new AbstractC1559250qZM() { // from class: X.19Pc
                            @Override // X.AbstractC1559250qZM
                            public final LynxUIWrapper<? extends C05X7> LIZ(C1572290quO c1572290quO) {
                                return new C21576119Pg(c1572290quO);
                            }
                        }});
                    }
                };
                arrayList.addAll(C21575819Pd.LIZ());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.ini1.ext39", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        arrayListArrayListOf.addAll(arrayList);
        try {
            IHotSpotFeedService.Companion.getClass();
            arrayListArrayListOf.addAll(C1331610keC.LIZIZ.getHotSpotLynxBehaviour(providerFactory));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.ini1.lyn50", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
        }
        arrayListArrayListOf.addAll(LIZ);
        return arrayListArrayListOf;
    }
}
