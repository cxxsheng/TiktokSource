package X;

import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0grU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186090grU extends BaseModule {
    public C1186100grV d;

    public final void I0(C898510Z6o c898510Z6o) {
        JsonObject businessConfigJson;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        String asString;
        C1186100grV c1186100grV;
        if (c898510Z6o != null && (businessConfigJson = c898510Z6o.getBusinessConfigJson()) != null && (jsonElement = businessConfigJson.get(MiPushMessage.KEY_EXTRA)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("ai_head_tab_schema")) != null && (asString = jsonElement2.getAsString()) != null && (c1186100grV = this.d) != null) {
            c1186100grV.a = asString;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1186100grV c1186100grV;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        Object obj = null;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            c1186100grV = (C1186100grV) ViewModelProviders.of(fragmentActivity).get(Reflection.getOrCreateKotlinClass(C1186100grV.class));
        } else {
            c1186100grV = null;
        }
        this.d = c1186100grV;
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 42));
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 43));
        }
    }
}
