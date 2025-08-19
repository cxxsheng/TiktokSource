package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1641930sii implements C17RU {
    public final C17MI LIZ;
    public final Context LIZIZ;

    @Override // X.C17RU
    public final boolean isValid() {
        return !this.LIZ.isDisposed();
    }

    @Override // X.C17RU
    public void release() {
        UtilityKotlinExtentionsKt.removeFromParent(this.LIZ.Md());
        this.LIZ.dispose();
    }

    @Override // X.C17RU
    public final void LIZIZ() {
        if (this.LIZ.Md().getParent() != null) {
            return;
        }
        Context context = this.LIZIZ;
        if (context instanceof Activity) {
            C21223317um.LIZLLL("HybridCardSharer", "attach sharer to decorView");
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(this.LIZ.Md(), new ViewGroup.LayoutParams(0, 0));
            this.LIZ.Md().setAlpha(0.0f);
            return;
        }
        throw new Error("context is not Activity");
    }

    public C1641930sii(C17MI card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = card;
        Context context = card.Md().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
    }

    @Override // X.C17RU
    public final void LIZ(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.qv().sendJsEvent(eventName, params);
    }
}
