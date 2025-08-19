package X;

import android.content.Context;
import android.os.Bundle;
import android.webkit.WebViewClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1535160pwV {
    public Context LIZ;
    public String LIZIZ = "default_bid";
    public final Bundle LIZJ = new Bundle();
    public final ContextProviderFactory LIZLLL = new ContextProviderFactory();
    public final Map<String, Object> LJ = new LinkedHashMap();
    public AbstractC1535220pwb LJFF;
    public WebViewClient LJI;
    public LynxViewClient LJII;
    public TemplateData LJIIIIZZ;
    public boolean LJIIIZ;

    public final Context LIZJ() {
        Context context = this.LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("systemContext");
        return null;
    }

    public final void LIZIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZJ.putAll(bundle);
    }

    public final void LIZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZIZ = bid;
        if (IConditionCallKt.enableAnnieXBidCache()) {
            this.LIZJ.putString("bundle_annie_x_bid", bid);
        }
    }

    public final <T> void LIZLLL(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZLLL.registerWeakHolder(clazz, t2);
    }
}
