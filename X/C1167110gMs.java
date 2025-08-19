package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167110gMs extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getSearchGoldInfo";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1167110gMs(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        WeakReference<Activity> weakReferenceQ;
        Activity activity;
        FragmentActivity fragmentActivity;
        Function0<Pair<Integer, Integer>> function0Kl1;
        Pair<Integer, Integer> pairInvoke;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            C1IUN c1iun = C1IUN.LIZJ;
            C1166630gM6 searchTaskModel = c1iun.LLLLZI().getSearchTaskModel();
            JSONObject jSONObject = new JSONObject();
            if (searchTaskModel == null) {
                C1181120gjT.LIZLLL("getSearchGoldInfo", "model == null");
                iReturn.onFailed(0, "no data", jSONObject);
                return;
            }
            if (!C1166650gM8.f) {
                C1181120gjT.LIZLLL("getSearchGoldInfo", "model is not from search");
                iReturn.onFailed(0, "not from search", jSONObject);
                return;
            }
            SearchRefactorGoldHelper.LIZJ(jSONObject, searchTaskModel, null, 4);
            jSONObject.put("isShowGoldTips", searchTaskModel.LJIJJLI());
            jSONObject.put("hasSearchMiddlePage", searchTaskModel.LJI());
            jSONObject.put("clickTipsText", searchTaskModel.LJIIL());
            if (LifeChannelGoldTaskExp.enable() && (weakReferenceQ = c1iun.Q()) != null && (activity = weakReferenceQ.get()) != null && C1168140gOX.LJIILIIL(activity)) {
                SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                companion.getClass();
                SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
                if (searchIntermediateViewModelLIZIZ != null && (function0Kl1 = searchIntermediateViewModelLIZIZ.kl1()) != null && (pairInvoke = function0Kl1.invoke()) != null) {
                    jSONObject.put("search_tv_left", pairInvoke.getFirst().intValue());
                    jSONObject.put("search_tv_right", pairInvoke.getSecond().intValue());
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success : ");
            sb.append(jSONObject);
            C1181120gjT.LIZLLL("getSearchGoldInfo", StringBuilderCache.release(sb));
            iReturn.onSuccess(jSONObject, 1, "success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.sea430", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error : ");
            sb2.append(e);
            C1181120gjT.LIZJ("getSearchGoldInfo", StringBuilderCache.release(sb2), null);
        }
    }
}
