package com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1649330sue;
import X.C17PT;
import X.C20936016pX;
import X.C658270Pl8;
import X.InterfaceC1485310oe6;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.ClickType;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.repo.GiftEffectRepo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS109S0110000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftEffectConfigurationViewModelForAnchor extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Boolean> d;
    public boolean e;
    public boolean f;
    public final GiftEffectRepo g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.dispose();
        super.onCleared();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GiftEffectConfigurationViewModelForAnchor() {
        Preference preference = C1649330sue.LJJLIIIJJI;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        this.b = new MutableLiveData<>(Boolean.valueOf(((Boolean) preference.getValue(null, kPropertyArr[61])).booleanValue()));
        this.c = new MutableLiveData<>(Boolean.valueOf(C1649330sue.LJIJI()));
        this.d = new MutableLiveData<>(Boolean.valueOf(((Boolean) C1649330sue.LJJLIIIJ.getValue(null, kPropertyArr[59])).booleanValue()));
        this.g = new GiftEffectRepo();
    }

    public final void Zk1() {
        IRoom room;
        String idStr;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && (idStr = room.getIdStr()) != null) {
            this.g.getClass();
            DisposableKt.bind(GiftEffectRepo.LIZ(idStr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 361), 206), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(140), 206)), this.a);
        }
    }

    public final void al1() {
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        this.g.getClass();
        DisposableKt.bind(GiftEffectRepo.LIZIZ(currentUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 362), 206), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(141), 206)), this.a);
    }

    public final void fl1() {
        String str;
        IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
        if (currentUser == null) {
            return;
        }
        String idString = currentUser.getIdString();
        String secUid = currentUser.getSecUid();
        InterfaceC1485310oe6 interfaceC1485310oe6 = (InterfaceC1485310oe6) C658270Pl8.LIZ(InterfaceC1485310oe6.class);
        if (this.f) {
            str = "start_live";
        } else {
            str = null;
        }
        Disposable disposableSubscribe = interfaceC1485310oe6.queryAnchorStickerStatus(idString, secUid, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 364), 206), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(143), 206));
        if (disposableSubscribe == null) {
            return;
        }
        this.a.add(disposableSubscribe);
    }

    public final void gl1(boolean z) {
        Disposable disposableSubscribe = ((InterfaceC1485310oe6) C658270Pl8.LIZ(InterfaceC1485310oe6.class)).uploadAnchorStickerStatus(z, this.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
        if (disposableSubscribe == null) {
            return;
        }
        this.a.add(disposableSubscribe);
    }

    public final void Yk1(C1148580fsz c1148580fsz) {
        String str;
        String userId;
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.DRAWER_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        if (this.f) {
            str = "open_live_page";
        } else {
            str = "live_now_page";
        }
        c1148680ft9.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", str)));
        if (this.f) {
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                userId = currentUser.getUserId();
            } else {
                userId = null;
            }
            c1148680ft9.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_id", String.valueOf(userId))));
        }
    }

    public final void bl1(boolean z) {
        String str;
        C1148580fsz c1148580fsz = new C1148580fsz();
        Yk1(c1148580fsz);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        c1148680ft9.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", str)));
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_face_gift_effects_close_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void dl1(boolean z) {
        IRoom room;
        String idStr;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && (idStr = room.getIdStr()) != null) {
            this.g.getClass();
            DisposableKt.bind(GiftEffectRepo.LIZJ(idStr, !z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 363), 206), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(142), 206)), this.a);
        }
    }

    public final void el1(boolean z) {
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        int i = !z ? 1 : 0;
        this.g.getClass();
        DisposableKt.bind(GiftEffectRepo.LIZLLL(i, currentUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS109S0110000_43(this, z, 2), 206), new AConsumerS130S0100000_43((Function1) new ALambdaS109S0110000_43(z, this, 3), 206)), this.a);
    }

    public final void cl1(ClickType clickType, Boolean bool) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1148580fsz c1148580fsz = new C1148580fsz();
        Yk1(c1148580fsz);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", clickType.getValue())));
        if (bool != null) {
            if (bool.booleanValue()) {
                str = "open";
            } else {
                str = "close";
            }
            c1148680ft9.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("switch_status", str)));
        }
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_gift_effects_setting_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
