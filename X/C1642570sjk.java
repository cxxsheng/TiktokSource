package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.bytedance.android.live.gift.tray.RelativeEnterAnimPos;
import com.bytedance.android.live.gift.tray.TrayMode;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.GiftTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642570sjk extends BaseMVIViewModel<C1642650sjs, Object> implements C07VH {
    public final GiftTrayDataStore q;
    public final InterfaceC1642330sjM r;
    public final Set<BaseMVIDataStore<?>> s;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.s;
    }

    @Override // X.C07VH
    public final void onStart() {
        LJIJI();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C1642650sjs();
    }

    public static void LJJIJIL(int i) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current position is ");
        sb.append(i);
        C21223317um.LIZJ(4, "GiftTrayPosition", StringBuilderCache.release(sb), null);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.V0.LIZ(giftContextLIZIZ, GiftContext.p2[63])) != null) {
            interfaceC1162304Zu.setValue(Integer.valueOf(i));
        }
    }

    public C1642570sjk(GiftTrayDataStore store, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.q = store;
        this.r = roomDataService;
        this.s = SetsKt__SetsJVMKt.setOf(store);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        final C1642650sjs state = (C1642650sjs) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118217dp<GiftTrayDataStore, Map<TrayMode, Pair<Integer, RelativeEnterAnimPos>>> interfaceC21118217dpLJIIIIZZ = this.q.LJIIIIZZ();
        GiftTrayDataStore giftTrayDataStore = this.q;
        ReadOnlyProperty readOnlyProperty = giftTrayDataStore.h;
        KProperty<?>[] kPropertyArr = GiftTrayDataStore.k;
        InterfaceC21118217dp interfaceC21118217dp = (InterfaceC21118217dp) readOnlyProperty.getValue(giftTrayDataStore, kPropertyArr[1]);
        GiftTrayDataStore giftTrayDataStore2 = this.q;
        c21109317cO.LIZJ(interfaceC21118217dpLJIIIIZZ, interfaceC21118217dp, (InterfaceC21118217dp) giftTrayDataStore2.i.getValue(giftTrayDataStore2, kPropertyArr[2]), new Function4<C1651970syu<C1642650sjs>, C21109417cP<Map<TrayMode, ? extends Pair<? extends Integer, ? extends RelativeEnterAnimPos>>>, C21109417cP<Pair<? extends DialogStatus, ? extends Integer>>, C21109417cP<Integer>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.tray2.viewModel.GiftTrayContainerViewModel$reduce$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
            
                if (r4 == com.bytedance.android.live.gift.tray.RelativeEnterAnimPos.DOWN) goto L36;
             */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1651970syu<X.C1642650sjs> r10, X.C21109417cP<java.util.Map<com.bytedance.android.live.gift.tray.TrayMode, ? extends kotlin.Pair<? extends java.lang.Integer, ? extends com.bytedance.android.live.gift.tray.RelativeEnterAnimPos>>> r11, X.C21109417cP<kotlin.Pair<? extends com.bytedance.android.live.gift.tray.DialogStatus, ? extends java.lang.Integer>> r12, X.C21109417cP<java.lang.Integer> r13) {
                /*
                    Method dump skipped, instructions count: 416
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.viewModel.GiftTrayContainerViewModel$reduce$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }
}
