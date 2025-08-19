package X;

import X.InterfaceC893640Yut;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C893470Yuc extends DocumentStatusManager implements Observer<C09BC> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C893470Yuc(DynamicDocument document) {
        FragmentActivity fragmentActivity;
        MutableLiveData<Integer> mutableLiveData;
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        Context context = document.a;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(fragmentActivity);
        C893510Yug c893510YugLIZ = C893480Yud.LIZ(fragmentActivity);
        LifecycleOwner lifecycleOwnerLIZ = C893080Ytz.LIZ(fragmentActivity);
        if (lifecycleOwnerLIZ != null) {
            if (c893510YugLIZ != null) {
                c893510YugLIZ.el1(lifecycleOwnerLIZ, this);
            }
            if (searchStateViewModelYk1 != null && (mutableLiveData = searchStateViewModelYk1.searchState) != null) {
                SearchObserver searchObserver = new SearchObserver();
                searchObserver.LIZ(new SearchStateListener() { // from class: X.0Yuf
                    @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                    public final /* synthetic */ void LIZIZ() {
                        SearchStateListener.CC.$default$onPageHidden(this);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                    public final /* synthetic */ void onPageResume() {
                        SearchStateListener.CC.$default$onPageResume(this);
                    }

                    @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                    public final void LIZ(boolean z) {
                        this.LIZ.LIZLLL(!z ? 1 : 0);
                    }
                });
                mutableLiveData.observe(lifecycleOwnerLIZ, searchObserver);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "search_fragment_status")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            C893000Ytr c893000Ytr = (C893000Ytr) obj2;
            if (TextUtils.equals(c893000Ytr.LIZ, this.a.c.LIZIZ) || TextUtils.equals(c893000Ytr.LIZ, this.a.c.LIZ)) {
                LIZLLL(!c893000Ytr.LIZIZ ? 1 : 0);
                final String str = c893000Ytr.LIZ;
                final boolean z = c893000Ytr.LIZIZ;
                LIZ(new Function1<InterfaceC893640Yut, Unit>() { // from class: com.ss.android.ugc.aweme.search.dynamic.business.GenericDocumentStatusManager$sendTabChangeToFe$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC893640Yut interfaceC893640Yut) throws JSONException {
                        String str2;
                        InterfaceC893640Yut interfaceC893640Yut2 = interfaceC893640Yut;
                        Intrinsics.checkNotNull(interfaceC893640Yut2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine");
                        DynamicCardEngine dynamicCardEngine = (DynamicCardEngine) interfaceC893640Yut2;
                        JSONObject jSONObject = new JSONObject();
                        String str3 = str;
                        boolean z2 = z;
                        jSONObject.put("tabType", str3);
                        if (z2) {
                            str2 = "show";
                        } else {
                            str2 = "hide";
                        }
                        jSONObject.put("type", str2);
                        dynamicCardEngine.sendEvent("tabChange", jSONObject);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager
    public final void LIZJ(DynamicCardEngine engine, View view, final Function0<Unit> runnable) {
        String fp;
        DynamicCardData dynamicCardDataLIZ;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C893960YvP c893960YvP = engine.c;
        if (c893960YvP == null || (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) == null || (fp = dynamicCardDataLIZ.getFp()) == null) {
            fp = "";
        }
        C1192970h2a.LIZIZ(view, new Runnable() { // from class: X.0Yue
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                SearchDynamicTools.LJIIJJI("DocumentStatusManager.executeViewAttachedRunnable");
                runnable.invoke();
                SearchDynamicTools.LJIIL("DocumentStatusManager.executeViewAttachedRunnable");
            }
        }, fp, Boolean.TRUE);
    }
}
