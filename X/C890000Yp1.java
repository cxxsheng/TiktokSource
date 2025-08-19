package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferCommunicationExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0Yp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890000Yp1 extends AbsSearchViewHolder {
    public static final /* synthetic */ int l = 0;
    public final RecyclerView h;
    public final View i;
    public final CachalotContext j;
    public SearchIntermediateBulletDelegate k;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Yys] */
    public final C896110Yys t2() {
        final C885570Yhs c885570Yhs;
        if (C010W.LIZ) {
            c885570Yhs = new C885570Yhs(this.h);
        } else {
            c885570Yhs = null;
        }
        final RecyclerView recyclerView = this.h;
        View view = this.i;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView");
        final BulletWrapperView bulletWrapperView = (BulletWrapperView) view;
        final CachalotContext cachalotContext = this.j;
        return new SearchIntermediateBulletDelegate(recyclerView, c885570Yhs, bulletWrapperView, cachalotContext) { // from class: X.0Yys
            public final String y1;

            @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate
            public final String LJLZ() {
                return this.y1;
            }

            @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC373400Edj
            public final Map<String, Object> OD() {
                Map<String, Object> mapOD = super.OD();
                if (mapOD != null) {
                    if (SearchTransferCommunicationExperiment.LIZ()) {
                        mapOD.put("isCommunicationV2", 1);
                    }
                    return mapOD;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
            public final ContextProviderFactory LJIJJ(LynxInitDataWrapper templateData) {
                Object objOpt;
                Iterator<String> itKeys;
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(templateData, "templateData");
                Object objLJFF = this.Q.LJFF("lynx_data");
                JSONObject jSONObject2 = null;
                if ((objLJFF instanceof JSONObject) && (jSONObject = (JSONObject) objLJFF) != null) {
                    objOpt = jSONObject.opt("globalProps");
                } else {
                    objOpt = null;
                }
                if (objOpt instanceof JSONObject) {
                    jSONObject2 = (JSONObject) objOpt;
                }
                templateData.put("pageSafeHeight", Integer.valueOf(LJLLLLLL()));
                templateData.put("propsReady", Boolean.TRUE);
                if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (Intrinsics.areEqual(next, "biz")) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    if (Intrinsics.areEqual(next2, "gsDataObject")) {
                                        templateData.put(this.y1, jSONObjectOptJSONObject.opt(next2));
                                    } else {
                                        Intrinsics.checkNotNull(next2);
                                        templateData.put(next2, jSONObjectOptJSONObject.opt(next2));
                                    }
                                }
                            }
                        } else if (!Intrinsics.areEqual(next, "settings")) {
                            Intrinsics.checkNotNull(next);
                            templateData.put(next, jSONObject2.opt(next));
                        }
                    }
                }
                return super.LJIJJ(templateData);
            }

            {
                Intrinsics.checkNotNullParameter(bulletWrapperView, "itemView");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                this.y1 = "suggestData";
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Yp3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0Yhs] */
    public final C890020Yp3 u2() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (C010W.LIZ) {
            objectRef.element = new C885570Yhs(this.h);
        }
        final RecyclerView recyclerView = this.h;
        final View view = this.i;
        final CachalotContext cachalotContext = this.j;
        return new SearchIntermediateBulletDelegate(objectRef, recyclerView, view, cachalotContext) { // from class: X.0Yp3
            @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                InterfaceC889500YoD interfaceC889500YoD = objectRef.element;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView");
                super(recyclerView, interfaceC889500YoD, (BulletWrapperView) view, cachalotContext);
            }
        };
    }

    public final SearchIntermediateBulletDelegate s2() {
        C885570Yhs c885570Yhs;
        C1168690gPQ c1168690gPQLJJIII;
        if (C010W.LIZ) {
            c885570Yhs = new C885570Yhs(this.h);
        } else {
            c885570Yhs = null;
        }
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            RecyclerView recyclerView = this.h;
            View view = this.i;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView");
            c1168690gPQLJJIII = eCSearchHybridServiceLIZ.LJJIII(recyclerView, c885570Yhs, (BulletWrapperView) view, this.j);
        } else {
            c1168690gPQLJJIII = null;
        }
        if (!(c1168690gPQLJJIII instanceof SearchIntermediateBulletDelegate)) {
            return null;
        }
        return c1168690gPQLJJIII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C890000Yp1(RecyclerView recyclerView, BulletWrapperView mItemView, CachalotContext cachalotContext, Boolean bool) {
        boolean zLIZJ;
        SearchIntermediateBulletDelegate searchIntermediateBulletDelegateU2;
        super(mItemView);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.h = recyclerView;
        this.i = mItemView;
        this.j = cachalotContext;
        if (SearchStartupPerfOptExperiment.LIZJ) {
            if (bool != null) {
                zLIZJ = bool.booleanValue();
            } else {
                zLIZJ = C1168140gOX.LIZJ(mItemView.getContext());
            }
            if (zLIZJ) {
                searchIntermediateBulletDelegateU2 = s2();
            } else if (C1168140gOX.LJIIJ(mItemView.getContext()) && SearchTransferCommunicationExperiment.LIZ()) {
                searchIntermediateBulletDelegateU2 = t2();
            } else {
                searchIntermediateBulletDelegateU2 = u2();
            }
            this.k = searchIntermediateBulletDelegateU2;
        }
    }
}
