package X;

import android.content.Context;
import com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17MF, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MF implements C07VH {
    public final GiftScope a;
    public final Context b;
    public final List<IGiftEffectInfoListener> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((ArrayList) this.c).clear();
    }

    public C17MF(GiftScope scope, Context context) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = scope;
        this.b = context;
        this.c = new ArrayList();
    }
}
