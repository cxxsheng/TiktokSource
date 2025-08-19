package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212860hYf implements InterfaceC1213200hZD {
    public final C0ZHL a;
    public final String b;
    public final C0Z7N c;
    public final C0Z7S d;
    public final Lazy e;

    @Override // X.InterfaceC1213200hZD
    public final void LIZ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213020hYv LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final void onSuccess() {
    }

    public final IFeatureCenter LJII() {
        return (IFeatureCenter) this.e.getValue();
    }

    @Override // X.InterfaceC1213200hZD
    public final LifecycleOwner getLifeCycleOwner() {
        return this.a.LIZIZ.getViewLifecycleOwner();
    }

    @Override // X.InterfaceC1213200hZD
    public final CheckStatus LJFF(C1213000hYt searchSmartContext) {
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        return CheckStatus.INTERMEDIATE_ALLOW;
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213000hYt LIZIZ(String triggerSource) {
        String str;
        IFeaturePool commonFeaturePool;
        IFeaturePool commonFeaturePool2;
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        String str2 = this.b;
        if (str2 == null) {
            str2 = "";
        }
        IFeatureCenter iFeatureCenterLJII = LJII();
        String str3 = null;
        if (iFeatureCenterLJII != null && (commonFeaturePool2 = iFeatureCenterLJII.getCommonFeaturePool()) != null) {
            str = (String) commonFeaturePool2.getFeatureAsClass("search_source");
        } else {
            str = null;
        }
        String strLJFF = C897930Z4i.LJFF(this.a);
        IFeatureCenter iFeatureCenterLJII2 = LJII();
        if (iFeatureCenterLJII2 != null && (commonFeaturePool = iFeatureCenterLJII2.getCommonFeaturePool()) != null) {
            str3 = (String) commonFeaturePool.getFeatureAsClass("search_id");
        }
        C1212880hYh c1212880hYh = new C1212880hYh(str2, str, strLJFF, str3);
        String str4 = c1212880hYh.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1213000hYt c1213000hYt = new C1213000hYt(str4, triggerSource, jCurrentTimeMillis, c1212880hYh, string);
        String str5 = c1212880hYh.LIZJ;
        if (str5 == null) {
            str5 = "default";
        }
        c1213000hYt.LJI = str5;
        c1213000hYt.LJFF = "loadmore";
        c1213000hYt.LJII = getLifeCycleOwner();
        return c1213000hYt;
    }

    @Override // X.InterfaceC1213200hZD
    public final JSONObject LJI(C1213000hYt searchSmartContext) {
        String strOptString;
        String strOptString2;
        IFeaturePool commonFeaturePool;
        JSONObject feature;
        String strOptString3;
        IFeaturePool commonFeaturePool2;
        JSONObject feature2;
        String strOptString4;
        IFeaturePool commonFeaturePool3;
        JSONObject feature3;
        IFeaturePool commonFeaturePool4;
        JSONObject feature4;
        IFeaturePool commonFeaturePool5;
        JSONObject feature5;
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        JSONObject jSONObject = new JSONObject();
        try {
            IFeatureCenter iFeatureCenterLJII = LJII();
            String strOptString5 = null;
            if (iFeatureCenterLJII != null && (commonFeaturePool5 = iFeatureCenterLJII.getCommonFeaturePool()) != null && (feature5 = commonFeaturePool5.getFeature("search_id")) != null) {
                strOptString = feature5.optString("search_id");
            } else {
                strOptString = null;
            }
            jSONObject.putOpt("curr_search_id", strOptString);
            jSONObject.putOpt("pitaya_trace_id", searchSmartContext.LJ);
            IFeatureCenter iFeatureCenterLJII2 = LJII();
            if (iFeatureCenterLJII2 != null && (commonFeaturePool4 = iFeatureCenterLJII2.getCommonFeaturePool()) != null && (feature4 = commonFeaturePool4.getFeature("keyword")) != null) {
                strOptString2 = feature4.optString("keyword");
            } else {
                strOptString2 = null;
            }
            jSONObject.putOpt("query", strOptString2);
            IFeatureCenter iFeatureCenterLJII3 = LJII();
            if (iFeatureCenterLJII3 == null || (commonFeaturePool = iFeatureCenterLJII3.getCommonFeaturePool()) == null || (feature = commonFeaturePool.getFeature("enter_from")) == null) {
                strOptString3 = null;
            } else {
                strOptString3 = feature.optString("enter_from");
            }
            jSONObject.putOpt("enter_from", strOptString3);
            IFeatureCenter iFeatureCenterLJII4 = LJII();
            if (iFeatureCenterLJII4 == null || (commonFeaturePool2 = iFeatureCenterLJII4.getCommonFeaturePool()) == null || (feature2 = commonFeaturePool2.getFeature("search_source")) == null) {
                strOptString4 = null;
            } else {
                strOptString4 = feature2.optString("search_source");
            }
            jSONObject.putOpt("search_source", strOptString4);
            IFeatureCenter iFeatureCenterLJII5 = LJII();
            if (iFeatureCenterLJII5 != null && (commonFeaturePool3 = iFeatureCenterLJII5.getCommonFeaturePool()) != null && (feature3 = commonFeaturePool3.getFeature("loadmore_cnt")) != null) {
                strOptString5 = feature3.optString("loadmore_cnt");
            }
            jSONObject.putOpt("already_loadmore_cnt", strOptString5);
            jSONObject.putOpt("curr_rank", Integer.valueOf(this.c.LIZ));
            jSONObject.putOpt("max_impression_rank", Integer.valueOf(this.c.LIZIZ));
            Result.m1866constructorimpl(jSONObject.putOpt("last_pull_doc_cnt", Integer.valueOf(this.c.LIZJ)));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.loa19.sea242", "gald", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void onError(int i, String str) {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("智能预loadmore出错：errorCode=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(str);
            SearchSmartTools.LIZIZ(StringBuilderCache.release(sb), true, false);
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void LJ(final JSONObject result, C1213000hYt searchSmartContext, final C1213180hZB callback) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Z7P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0Z7B c0z7b;
                C0Z7C c0z7c;
                int iOptInt = result.optInt("loadmore_remain_rank", -1);
                if (iOptInt > 0) {
                    C0Z7Q c0z7q = (C0Z7Q) this.d;
                    C0Z75 c0z75 = c0z7q.LIZJ;
                    int i = c0z7q.LIZ;
                    int i2 = c0z7q.LIZIZ;
                    if (c0z75.LIZ() && c0z75.LIZIZ.a != 0 && (c0z7b = c0z75.LJIIL) != null && (c0z7c = c0z7b.LIZIZ) != null && c0z7c.LIZIZ(i, i2, iOptInt) && c0z7q.LIZJ.LJ.d0()) {
                        C0Z75 c0z752 = c0z7q.LIZJ;
                        c0z752.LJIIJJI = c0z7q.LIZIZ;
                        c0z752.LJI = c0z7q.LIZ;
                        c0z752.LJ.loadMore();
                    }
                    c0z7q.LIZJ.LIZLLL = iOptInt;
                    callback.onSuccess();
                    Lazy lazy = SearchSmartTools.LIZ;
                    if (SearchSmartTools.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("触发智能预loadmore：预计提前loadmore的位置为倒数第");
                        sb.append(iOptInt);
                        sb.append((char) 24352);
                        SearchSmartTools.LIZIZ(StringBuilderCache.release(sb), true, false);
                        return;
                    }
                    return;
                }
                this.d.getClass();
                callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_DATA_EMPTY.getErrorId(), "loadmore_rerank_error");
            }
        });
    }

    public C1212860hYf(C0ZHL moduleContext, String str, C0Z7N smartLoadmoreFeature, C0Z7Q smartLoadmoreCallback) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Intrinsics.checkNotNullParameter(smartLoadmoreFeature, "smartLoadmoreFeature");
        Intrinsics.checkNotNullParameter(smartLoadmoreCallback, "smartLoadmoreCallback");
        this.a = moduleContext;
        this.b = str;
        this.c = smartLoadmoreFeature;
        this.d = smartLoadmoreCallback;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 677));
    }
}
