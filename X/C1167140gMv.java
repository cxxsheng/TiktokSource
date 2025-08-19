package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167140gMv extends AbstractC1506330pC0 {
    public static final C1167210gN2 b = new C1167210gN2();
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1167140gMv(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getSearchHistory";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        FragmentActivity fragmentActivity;
        ISearchHistoryManager iSearchHistoryManagerLJII;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("enterFrom");
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
            String strOptString2 = params.optString("search_style");
            String strOptString3 = params.optString(Scene.SCENE_SERVICE, "general");
            Map<String, C0ZDI> map = C1163810gHY.LIZ;
            if (C1162890gG4.LIZJ(getContext())) {
                iSearchHistoryManagerLJII = SearchHistoryManager.LJFF(searchEnterParamLJIJJLI, strOptString3);
                Intrinsics.checkNotNull(iSearchHistoryManagerLJII);
            } else {
                iSearchHistoryManagerLJII = SearchHistoryManager.LJII(strOptString, strOptString2, searchEnterParamLJIJJLI);
                Intrinsics.checkNotNull(iSearchHistoryManagerLJII);
            }
            iReturn.onSuccess(b.LJFF(searchEnterParamLJIJJLI, params, iSearchHistoryManagerLJII));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.get62", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "GetSearchHistoryMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
