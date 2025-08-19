package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0srq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647590srq implements C07VH {
    public final GiftPanelScope a;
    public final DataCenter b;
    public final ToolbarGiftBehavior c;
    public final C1647460srd d;
    public final C1642720sjz e;
    public final C1647430sra f;
    public final GiftExtraRepo g;
    public final C1649250suW h;
    public final InterfaceC1647930ssO i;
    public final CompositeDisposable j;

    @Override // X.C07VH
    public final void onStop() throws JSONException {
        Observable<Unit> observable;
        InterfaceC1616790s4A interfaceC1616790s4A;
        Iterator it = ((ArrayList) this.d.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC1648860stt) it.next()).LJIILJJIL();
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.Z.LIZ(giftContextLIZIZ, GiftContext.p2[59])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
        Object objLJFF = null;
        this.b.lambda$put$1("data_gift_send_extra", null);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1643770slg.class);
        }
        C1643770slg c1643770slg = (C1643770slg) objLJFF;
        if (c1643770slg != null && (observable = c1643770slg.c) != null) {
            observable.subscribe();
        }
        this.j.clear();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "didCloseGiftPanel");
        ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    @Override // X.C07VH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1647590srq.onStart():void");
    }

    public final void LIZ(int i, String str) {
        boolean zBooleanValue;
        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
        C1642320sjL value;
        Boolean bool = (Boolean) this.b.get("data_is_anchor", (String) Boolean.FALSE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ == null) {
            return;
        }
        int iLIZLLL = GiftUtilsKt.LIZLLL(this.h.i);
        long targetGiftId = this.a.getLocateGiftInfo().getTargetGiftId();
        long j = -1;
        if (targetGiftId == -1) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
                targetGiftId = value.LIZ;
                j = targetGiftId;
            }
        } else {
            j = targetGiftId;
        }
        C1641010shE.LIZ(i, iRoomLJIIIIZZ, zBooleanValue, iLIZLLL, j, this.h.h, str);
    }

    public C1647590srq(GiftPanelScope scope, DataCenter mDataCenter, ToolbarGiftBehavior toolbarGiftBehavior, C1647460srd internalScopeService, C1645770sou giftPanelLogService, C1642720sjz giftMVIFacade, C1647430sra receiverModeService, GiftExtraRepo giftExtraRepo, C1649250suW receiverService, InterfaceC1647930ssO giftExtraInterfaceMonitor) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(toolbarGiftBehavior, "toolbarGiftBehavior");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftMVIFacade, "giftMVIFacade");
        Intrinsics.checkNotNullParameter(receiverModeService, "receiverModeService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftExtraInterfaceMonitor, "giftExtraInterfaceMonitor");
        this.a = scope;
        this.b = mDataCenter;
        this.c = toolbarGiftBehavior;
        this.d = internalScopeService;
        this.e = giftMVIFacade;
        this.f = receiverModeService;
        this.g = giftExtraRepo;
        this.h = receiverService;
        this.i = giftExtraInterfaceMonitor;
        this.j = new CompositeDisposable();
    }
}
