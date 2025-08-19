package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167150gMw extends AbstractC1506330pC0 {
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
    public C1167150gMw(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "addSearchHistory";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        List<Object> list;
        List<Object> list2;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String string = JSONObjectProtectorUtils.getString(params, "word");
            String string2 = JSONObjectProtectorUtils.getString(params, "type");
            String strOptString = params.optString("enterFrom");
            String strOptString2 = params.optString("uid");
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("include_type_list");
            FragmentActivity fragmentActivity = null;
            if (jSONArrayOptJSONArray != null) {
                list = JsonExtKt.toList(jSONArrayOptJSONArray);
            } else {
                list = null;
            }
            JSONArray jSONArrayOptJSONArray2 = params.optJSONArray("exclude_type_list");
            if (jSONArrayOptJSONArray2 != null) {
                list2 = JsonExtKt.toList(jSONArrayOptJSONArray2);
            } else {
                list2 = null;
            }
            Integer numValueOf = Integer.valueOf(params.optInt("max_number"));
            Integer numValueOf2 = Integer.valueOf(params.optInt("response_history_type"));
            String strOptString3 = params.optString("search_style");
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            ISearchHistoryManager iSearchHistoryManagerLJII = SearchHistoryManager.LJII(strOptString, strOptString3, C1168140gOX.LJIJJLI(fragmentActivity));
            if (iSearchHistoryManagerLJII instanceof PersonalSearchHistoryManager) {
                PersonalSearchHistoryManager personalSearchHistoryManager = (PersonalSearchHistoryManager) iSearchHistoryManagerLJII;
                if (strOptString2 == null) {
                    str = "";
                } else {
                    str = strOptString2;
                }
                personalSearchHistoryManager.LJI(new SearchHistory(string, 0, str));
                Intrinsics.checkNotNull(strOptString2);
                ((PersonalSearchHistoryManager) iSearchHistoryManagerLJII).LJII(strOptString2, false);
            } else {
                SearchHistory searchHistory = new SearchHistory(string, 0);
                searchHistory.LJIJJLI(string2);
                iSearchHistoryManagerLJII.LJI(searchHistory);
            }
            C1167210gN2 c1167210gN2 = C1167140gMv.b;
            Intrinsics.checkNotNull(iSearchHistoryManagerLJII);
            iReturn.onSuccess(C1167210gN2.LIZIZ(c1167210gN2, iSearchHistoryManagerLJII, strOptString2, numValueOf2, numValueOf, list, list2, null, null, false, 448));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.add26", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "AddSearchHistoryMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
