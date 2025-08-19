package X;

import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2324371Frs<T> extends AbstractC2324261Frh<T> {
    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public void onBind(T t2) {
        super.onBind(t2);
        OneShotPreDrawListener.add(this.itemView, new RunnableC2324381Frt(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2324371Frs(View itemView, ShoppingGuideViewModel shoppingGuideViewModel) {
        super(itemView, shoppingGuideViewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void h2(T t2, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.h2(t2, payloads);
        OneShotPreDrawListener.add(this.itemView, new RunnableC2324381Frt(this));
    }
}
