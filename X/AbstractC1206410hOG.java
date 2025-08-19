package X;

import Y.AObserverS256S0100000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTextCardAnimatedExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.SearchAiNativeWrapLayout;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0hOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1206410hOG<T> extends AbstractC1207230hPa<T> {
    public final String k;
    public final QUIManager l;

    /* renamed from: m, reason: collision with root package name */
    public C1207240hPb<T> f3068m;
    public final AObserverS256S0100000_26 n;

    public abstract QUIModule LJJLIL();

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard
    public final View LJJLIIIJJIZ() {
        return this.l.rootView();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onViewRecycled() throws JSONException {
        InterfaceC1205450hMi interfaceC1205450hMi;
        super.onViewRecycled();
        this.l.unbind(LJJLIL().getClass());
        C1207240hPb<T> c1207240hPb = this.f3068m;
        if (c1207240hPb != null && (interfaceC1205450hMi = c1207240hPb.h) != null) {
            interfaceC1205450hMi.LIZ(c1207240hPb.LIZ(), this.n);
        }
    }

    public final void LJJLJ(AiStreamState aiStreamState) {
        boolean z;
        C1210490hUq c1210490hUq;
        if (aiStreamState != AiStreamState.TOKEN_ANALYZE && aiStreamState != AiStreamState.GENERATE_CONTENT) {
            z = false;
        } else {
            z = true;
        }
        String str = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("streamStateObserver: ");
        sb.append(aiStreamState);
        sb.append(", enableAnimation: ");
        sb.append(z);
        C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
        View view = getView();
        if ((view instanceof SearchAiNativeWrapLayout) && (c1210490hUq = (C1210490hUq) view) != null) {
            c1210490hUq.setEnableAnimation(z);
        }
    }

    @Override // X.AbstractC1207230hPa
    public void LJJLIIJ(C1207240hPb<T> model) {
        AiStreamState aiStreamStateLIZIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f3068m = model;
        Fragment fragment = null;
        if (((Boolean) AiTextCardAnimatedExperiment.LIZ.getValue()).booleanValue()) {
            InterfaceC1205450hMi interfaceC1205450hMi = model.h;
            if (interfaceC1205450hMi != null) {
                aiStreamStateLIZIZ = interfaceC1205450hMi.LIZIZ(model.LIZ());
            } else {
                aiStreamStateLIZIZ = null;
            }
            LJJLJ(aiStreamStateLIZIZ);
        }
        InterfaceC1205450hMi interfaceC1205450hMi2 = model.h;
        if (interfaceC1205450hMi2 != null) {
            C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
            if (c0zhl != null) {
                fragment = c0zhl.LIZIZ;
            }
            Intrinsics.checkNotNull(fragment);
            interfaceC1205450hMi2.LJFF(fragment, this.n, model.LIZ());
        }
        this.l.bind(LJJLIL().getClass(), model);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1206410hOG(CachalotContext context, ViewGroup parent) {
        Fragment fragment;
        super(context, parent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseAiQuickCard_");
        sb.append(getClass().getSimpleName());
        this.k = StringBuilderCache.release(sb);
        QUIManager qUIManager = new QUIManager();
        QUIModule qUIModuleLJJLIL = LJJLIL();
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0ZHL c0zhl = (C0ZHL) context.LIZLLL(C0ZHL.class);
        if (c0zhl != null) {
            fragment = c0zhl.LIZIZ;
        } else {
            fragment = null;
        }
        Intrinsics.checkNotNull(fragment);
        qUIManager.init(qUIModuleLJJLIL, context2, fragment, true);
        this.l = qUIManager;
        this.n = new AObserverS256S0100000_26(this, 55);
    }
}
