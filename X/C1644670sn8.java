package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644670sn8 {
    public static final C781420UeH LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C781420UeH c781420UeH;
        GiftContext giftContextLIZIZ = LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1702506eq = (InterfaceC1702506eq) giftContextLIZIZ.f.LIZ(giftContextLIZIZ, GiftContext.p2[4])) == null || (c781420UeH = (C781420UeH) interfaceC1702506eq.getValue()) == null) {
            return new C0UH5().create();
        }
        return c781420UeH;
    }

    public static final GiftContext LIZIZ() {
        Object objLJFF;
        Object objLJFF2;
        Pair<GiftContext, ? extends Disposable> pair;
        Pair<GiftContext, ? extends Disposable> pair2;
        GiftContext first;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftInRoomService.class);
        } else {
            objLJFF = null;
        }
        GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF;
        if (giftInRoomService == null || (pair2 = giftInRoomService.e) == null || (first = pair2.getFirst()) == null) {
            GiftScope giftScopeLIZ = C1650630swk.LIZ();
            if (giftScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF2 = ScopeManager.LJFF(giftScopeLIZ, GiftInRoomService.class);
            } else {
                objLJFF2 = null;
            }
            GiftInRoomService giftInRoomService2 = (GiftInRoomService) objLJFF2;
            if (giftInRoomService2 == null || (pair = giftInRoomService2.e) == null) {
                return null;
            }
            return pair.getFirst();
        }
        return first;
    }

    public static final InterfaceC1641350shm LIZJ(boolean z) {
        Object objLJFF = null;
        if (z) {
            GiftScope giftScopeLIZ = C1650630swk.LIZ();
            if (giftScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZ, C1647460srd.class);
            }
            return (InterfaceC1641350shm) objLJFF;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647460srd.class);
        }
        return (InterfaceC1641350shm) objLJFF;
    }

    public static final void LJ(LifecycleOwner owner) {
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        Intrinsics.checkNotNullParameter(owner, "owner");
        GiftContext giftContextLIZIZ = LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null) {
            Iterator<Map.Entry<String, AbsGiftStateMachineViewModel>> it = value.entrySet().iterator();
            while (it.hasNext()) {
                AbsGiftStateMachineViewModel value2 = it.next().getValue();
                value2.getClass();
                value2.b.removeObservers(owner);
            }
        }
    }

    public static final void LJFF(GiftStateMachineConfig.Event event) {
        InterfaceC1616790s4A<GiftStateMachineConfig.Event> interfaceC1616790s4AJl1;
        Object objLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C1644680sn9) && !GiftUtilsKt.LJIJJLI()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647600srr.class);
            } else {
                objLJFF = null;
            }
            C1647600srr c1647600srr = (C1647600srr) objLJFF;
            if (c1647600srr != null) {
                C1647600srr.LIZJ(c1647600srr, ((C1644680sn9) event).LIZIZ, null, 2);
            }
        }
        if (event.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GiftViewModelNew: ");
            sb.append(event.LIZ());
            C21223317um.LIZLLL("GiftStateEvent", StringBuilderCache.release(sb));
        }
        GiftContext giftContextLIZIZ = LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4AJl1 = giftContextLIZIZ.jl1()) != null) {
            interfaceC1616790s4AJl1.LIZ(event);
        }
    }

    public static final void LIZLLL(String tag, LifecycleOwner lifecycleOwner, Observer<InterfaceC1648120ssh> observer, boolean z) {
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ;
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(observer, "observer");
        GiftContext giftContextLIZIZ = LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null && (absGiftStateMachineViewModel = value.get(tag)) != null) {
            interfaceC1648120sshLIZIZ = absGiftStateMachineViewModel.LIZIZ(lifecycleOwner, observer);
        } else {
            interfaceC1648120sshLIZIZ = null;
        }
        if (z && interfaceC1648120sshLIZIZ != null) {
            observer.onChanged(interfaceC1648120sshLIZIZ);
        }
    }
}
