package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1646760sqV;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21107317c4;
import X.InterfaceC21118217dp;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickActivityBtn;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DialogResume;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMVICarnivalViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftExtra;
import com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVICarnivalTopViewModel extends AbstractC21113517d4<GiftTopViewState, GiftMVICarnivalViewState, GiftAction> implements InterfaceC21107317c4<GiftMVICarnivalViewState, GiftAction> {
    public final GiftMVICarnivalDataStore u;
    public final GiftDialogStateDataStore v;
    public final GiftExtraRepo w;
    public final Set<BaseMVIDataStore<?>> x;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.x;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftMVICarnivalViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(98);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftMVICarnivalViewState state = (GiftMVICarnivalViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.w.LJIJ(), new ALambdaS969S0100000_32(this, 41));
        GiftMVICarnivalDataStore giftMVICarnivalDataStore = this.u;
        c21109317cO.LJ((InterfaceC21118217dp) giftMVICarnivalDataStore.g.getValue(giftMVICarnivalDataStore, GiftMVICarnivalDataStore.l[0]), new ALambdaS608S0200000_32(state, this, 31));
        c21109317cO.LIZLLL(this.v.LJIIJJI(), this.v.LJIILJJIL(), new ALambdaS642S0200000_32(state, this, 13));
        GiftDialogStateDataStore giftDialogStateDataStore = this.v;
        c21109317cO.LJ((InterfaceC21118217dp) giftDialogStateDataStore.f6479t.getValue(giftDialogStateDataStore, GiftDialogStateDataStore.G[2]), new ALambdaS608S0200000_32(state, this, 32));
    }

    public final Map<String, Object> LJJIJIL(String str, String str2) {
        IBaseUser currentAnchor;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("time_stamp", Long.valueOf(System.currentTimeMillis()));
        if (str != null) {
            linkedHashMap.put("progress_data", str);
        }
        if (str2 != null) {
            linkedHashMap.put("activity_value", str2);
        }
        linkedHashMap.put("panel_new_architecture", Integer.valueOf(C1646760sqV.LIZLLL() ? 1 : 0));
        Gson gson = GsonHelper.get();
        ICarnivalTouchMessage iCarnivalTouchMessageIG0 = this.u.e.IG0();
        JsonElement jsonElement = null;
        if (iCarnivalTouchMessageIG0 != null) {
            currentAnchor = iCarnivalTouchMessageIG0.getCurrentAnchor();
        } else {
            currentAnchor = null;
        }
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(gson, currentAnchor);
        if (jsonTree instanceof JsonObject) {
            jsonElement = jsonTree;
        }
        linkedHashMap.put("to_user", jsonElement);
        return linkedHashMap;
    }

    public GiftMVICarnivalTopViewModel(GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.u = giftMVICarnivalDataStore;
        this.v = giftDialogStateDataStore;
        this.w = giftExtraRepo;
        this.x = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftMVICarnivalDataStore, giftDialogStateDataStore, giftExtraRepo});
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState state, InterfaceC289520BGh interfaceC289520BGh) {
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ClickActivityBtn) {
            if (Intrinsics.areEqual(((ClickActivityBtn) action).getCurrentTabName(), this.u.h)) {
                this.u.e.xv().onNext(Unit.INSTANCE);
            }
        } else if (action instanceof RefreshGiftExtra) {
            this.v.LJIILL(((RefreshGiftExtra) action).getGiftIds());
        } else {
            if (!(action instanceof DialogResume)) {
                return;
            }
            this.u.LJIIIZ();
        }
    }
}
