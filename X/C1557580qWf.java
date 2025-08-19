package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557580qWf extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openFeedDetail";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1557580qWf(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        C1557590qWg c1557590qWg;
        C0JXL c0jxl;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("aid");
        String strOptString2 = params.optString("refer");
        String strOptString3 = params.optString("ids");
        IContextProvider provider = getContextProviderFactory().getProvider(C1557590qWg.class);
        AbstractC1023460cdB<Aweme, List<Aweme>> abstractC1023460cdB = null;
        if (provider != null) {
            c1557590qWg = (C1557590qWg) provider.provideInstance();
        } else {
            c1557590qWg = null;
        }
        IContextProvider provider2 = getContextProviderFactory().getProvider(C0JXL.class);
        if (provider2 != null) {
            c0jxl = (C0JXL) provider2.provideInstance();
        } else {
            c0jxl = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", strOptString);
        if (c1557590qWg != null && c1557590qWg.LIZJ) {
            bundle.putString("video_from", "from_no_request");
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            bundle.putString("ids", strOptString3);
        }
        bundle.putString("refer", strOptString2);
        if (c1557590qWg != null) {
            str = c1557590qWg.LIZ;
        } else {
            str = null;
        }
        bundle.putString("multi_title", str);
        bundle.putBoolean("web_use_scale_anim", true);
        if (c0jxl != null) {
            Context context = getContext();
            if (c1557590qWg != null) {
                abstractC1023460cdB = c1557590qWg.LIZIZ;
            }
            c0jxl.LIZ(context, abstractC1023460cdB, bundle);
        }
    }
}
