package X;

import android.content.Context;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222917ui implements C07VH, InterfaceC21226117vE {
    public final GiftScope a;
    public final InterfaceC21225517v8 b;
    public final InterfaceC21226017vD c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC21226117vE
    public final void i60() {
        this.c.V51();
    }

    @Override // X.C07VH
    public final void onStop() {
        i60();
        KProperty<Object>[] kPropertyArr = C17GP.LIZ;
        C17GP.LIZIZ.setValue(null, C17GP.LIZ[0], "0");
    }

    public C21222917ui(GiftScope scope, Context context, InterfaceC21225517v8 giftExtraRepository, InterfaceC21226017vD giftDialogService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(giftExtraRepository, "giftExtraRepository");
        Intrinsics.checkNotNullParameter(giftDialogService, "giftDialogService");
        this.a = scope;
        this.b = giftExtraRepository;
        this.c = giftDialogService;
    }
}
