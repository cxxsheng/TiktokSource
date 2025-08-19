package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateLynxEventAbility;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1169390gQY implements ViewTreeObserver.OnGlobalLayoutListener {
    public final ViewTreeObserver a;
    public final Configuration b;
    public final /* synthetic */ SearchIntermediateLynxEventAbility c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws JSONException {
        int height;
        int i;
        Context context;
        InterfaceC889010YnQ interfaceC889010YnQ;
        C890430Ypi c890430YpiLIZ;
        SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.c;
        ViewGroup viewGroup = searchIntermediateLynxEventAbility.k;
        if (viewGroup == null || searchIntermediateLynxEventAbility.j == (height = viewGroup.getHeight())) {
            return;
        }
        searchIntermediateLynxEventAbility.j = height;
        DynamicCardContext dynamicCardContextLJIIJJI = searchIntermediateLynxEventAbility.LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (c890430YpiLIZ = interfaceC889010YnQ.LIZ()) != null) {
            ViewGroup.LayoutParams layoutParams = c890430YpiLIZ.getLayoutParams();
            layoutParams.height = height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c890430YpiLIZ, layoutParams);
        }
        JSONObject jSONObject = new JSONObject();
        if (this.b.orientation == 2) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("isLandscape", i);
        DynamicCardContext dynamicCardContextLJIIJJI2 = searchIntermediateLynxEventAbility.LJIIJJI();
        if (dynamicCardContextLJIIJJI2 != null) {
            context = dynamicCardContextLJIIJJI2.a;
        } else {
            context = null;
        }
        jSONObject.put("pageSafeHeight", UIUtils.px2dip(context, height));
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = searchIntermediateLynxEventAbility.LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            interfaceC889820YojLJIIJ.sendEvent("onOrientationChanged", jSONObject);
        }
        ViewTreeObserver viewTreeObserver = this.a;
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
        searchIntermediateLynxEventAbility.i = null;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1169390gQY(SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility, ViewTreeObserver viewTreeObserver, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.c = searchIntermediateLynxEventAbility;
        this.a = viewTreeObserver;
        this.b = newConfig;
    }
}
