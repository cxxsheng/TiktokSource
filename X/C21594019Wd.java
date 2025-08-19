package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21594019Wd extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "setLayoutParams";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21594019Wd(ContextProviderFactory cpf) {
        super(cpf);
        Intrinsics.checkNotNullParameter(cpf, "cpf");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        View view = (View) getContextProviderFactory().provideInstance(BulletContainerView.class);
        if (params.has("width") && view != null && (layoutParams3 = view.getLayoutParams()) != null) {
            layoutParams3.width = (int) FunctoolsKt.LIZJ(params.optInt("width"));
        }
        if (params.has("height") && view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.height = (int) FunctoolsKt.LIZJ(params.optInt("height"));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (params.has("topMargin") && marginLayoutParams != null) {
            marginLayoutParams.topMargin = (int) FunctoolsKt.LIZJ(params.optInt("topMargin"));
        }
        if (params.has("bottomMargin") && marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = (int) FunctoolsKt.LIZJ(params.optInt("bottomMargin"));
        }
        if (params.has("startMargin") && marginLayoutParams != null) {
            MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, (int) FunctoolsKt.LIZJ(params.optInt("startMargin")));
        }
        if (params.has("endMargin") && marginLayoutParams != null) {
            MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, (int) FunctoolsKt.LIZJ(params.optInt("endMargin")));
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
        }
        iReturn.onSuccess("");
    }
}
