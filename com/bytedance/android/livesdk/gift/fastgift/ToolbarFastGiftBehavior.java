package com.bytedance.android.livesdk.gift.fastgift;

import X.AbstractC1934607bB;
import X.AbstractC1934707bC;
import X.AnonymousClass0785;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1640490sgO;
import X.C1641000shD;
import X.C1643510slG;
import X.C1644020sm5;
import X.C1644030sm6;
import X.C1644050sm8;
import X.C1644060sm9;
import X.C1644200smN;
import X.C1644670sn8;
import X.C17W3;
import X.C1933507b0;
import X.C1933707b2;
import X.C1933907b4;
import X.C20936016pX;
import X.C658270Pl8;
import X.InterfaceC1162304Zu;
import X.InterfaceC1486810ogW;
import X.InterfaceC1605870rmY;
import X.InterfaceC1640520sgR;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643890sls;
import X.InterfaceC1644040sm7;
import X.InterfaceC1644080smB;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ToolbarFastGiftBehavior extends AbstractC1934707bC implements C17W3, C07VH {
    public final InterfaceC1642330sjM b;
    public final InterfaceC1643890sls c;
    public final InterfaceC1644080smB d;
    public View e;
    public DataCenter f;
    public boolean g;
    public Disposable h;
    public final Lazy i;

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    public final Context getContext() {
        return this.b.getContext();
    }

    public final IRoom getRoom() {
        return this.b.k6();
    }

    @Override // X.C17W3
    public final void LJIILL() {
        if (C1644030sm6.LIZIZ()) {
            this.c.I80(RevToolbarConstants.FastGift, this, AFLambdaS390S0000000_32.get$arr$(124));
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = true;
        this.c.P60(RevToolbarConstants.FastGift, this);
    }

    @Override // X.C17W3
    public final void LIZ() {
        if (!C1644030sm6.LIZIZ()) {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LIZ(RevToolbarButton.FastGift, this);
        } else {
            if (!C1641000shD.LIZIZ() || !((Boolean) C1644020sm5.LJIIIIZZ.getValue(null, C1644020sm5.LIZ[7])).booleanValue()) {
                return;
            }
            Lazy lazy = ToolbarComponentCheckManager.LIZ;
            ToolbarComponentCheckManager.LJ(this.b.getDataCenter(), AnonymousClass0785.LJ, new ToolbarComponentCheckInterface() { // from class: com.bytedance.android.livesdk.gift.fastgift.ToolbarFastGiftBehavior$registerDoubleCheck$1
                @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                    Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                    ALogger.i("NewToolbarLog", "[fastGift] checkThenLoad() method called");
                    Context context = this.LIZ.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FastGiftViewModel fastGiftViewModel = (FastGiftViewModel) ViewModelProviders.of((FragmentActivity) context).get(FastGiftViewModel.class);
                    fastGiftViewModel.Yk1(this.LIZ.b.k6(), this.LIZ.b.getDataCenter());
                    this.LIZ.h = fastGiftViewModel.o.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this.LIZ, (ToolbarFastGiftBehavior) loadButton, (Function0<Unit>) 92), 182), new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(loadButton, (Function0<Unit>) 766), 182));
                    return true;
                }
            });
        }
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LJIIJJI(C1644060sm9 button) {
        IRoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(button, "button");
        if (!this.g && C1644030sm6.LIZIZ()) {
            DataCenter dataCenter = this.f;
            IRoom iRoom = null;
            if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
                roomAuthStatus.setEnableGift(true);
            }
            DataCenter dataCenter2 = this.f;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_room", iRoom);
            }
            getContext();
            try {
                if (button.LIZJ) {
                    LJIJ(button.LIZ, button.LIZIZ);
                } else {
                    LJIJI(button.LIZ, button.LIZIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.fas2.too23", "os", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LIZIZ(AbstractC1934607bB command) {
        FastGiftViewV3 fastGiftViewV3;
        Map<String, String> anchorAbMap;
        Map<String, String> anchorAbMap2;
        boolean z;
        Intrinsics.checkNotNullParameter(command, "command");
        if (this.g) {
            return;
        }
        String str = null;
        boolean z2 = false;
        if (command instanceof C1933907b4) {
            if (C1644030sm6.LIZ()) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                MutableLiveData<Boolean> mutableLiveData = ((FastGiftViewModel) ViewModelProviders.of((FragmentActivity) context).get(FastGiftViewModel.class)).j;
                if (((C1933907b4) command).LIZ == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData.postValue(Boolean.valueOf(z));
            }
            if (((C1933907b4) command).LIZ != 0 || C1644030sm6.LIZIZ()) {
                return;
            }
            InterfaceC1644040sm7 interfaceC1644040sm7Zt0 = ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0();
            RevToolbarButton revToolbarButton = RevToolbarButton.FastGift;
            if (interfaceC1644040sm7Zt0.LJI(revToolbarButton)) {
                IRoomAuthStatus roomAuthStatus = getRoom().getRoomAuthStatus();
                if (roomAuthStatus != null && roomAuthStatus.isEnableGift()) {
                    z2 = true;
                }
                if (getRoom().isMediaRoom() && !z2) {
                    ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(revToolbarButton);
                }
                if (C1643510slG.LIZJ() == 1 && !z2) {
                    ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(revToolbarButton);
                }
                IMainRoom iMainRoom = (IMainRoom) getRoom().castToOrNull(IMainRoom.class);
                if (iMainRoom != null && (anchorAbMap2 = iMainRoom.getAnchorAbMap()) != null) {
                    str = anchorAbMap2.get("gift_hide_tip");
                }
                if (Intrinsics.areEqual(str, "2") && !z2) {
                    ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(revToolbarButton);
                    return;
                }
                return;
            }
            return;
        }
        if (command instanceof C1933507b0) {
            IRoomAuthStatus roomAuthStatus2 = getRoom().getRoomAuthStatus();
            if (roomAuthStatus2 != null && roomAuthStatus2.isEnableGift()) {
                z2 = true;
            }
            if (C1643510slG.LIZJ() == 1 && !z2) {
                return;
            }
            IMainRoom iMainRoom2 = (IMainRoom) getRoom().castToOrNull(IMainRoom.class);
            if (iMainRoom2 != null && (anchorAbMap = iMainRoom2.getAnchorAbMap()) != null) {
                str = anchorAbMap.get("gift_hide_tip");
            }
            if (Intrinsics.areEqual(str, "2") && !z2) {
                return;
            }
            View view = this.e;
            if (view != null) {
                C1933507b0 c1933507b0 = (C1933507b0) command;
                this.d.f51(c1933507b0, c1933507b0.LJIIIZ, getContext(), view, new ALambdaS863S0100000_32(this, 133));
            }
            Map<String, String> map = ((C1933507b0) command).LJIIIIZZ;
            HashMap map2 = new HashMap();
            if (map != null) {
                String str2 = map.get(PushMessageHelper.MESSAGE_TYPE);
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                map2.put(PushMessageHelper.MESSAGE_TYPE, str2);
                String str4 = map.get("ploy_id");
                if (str4 != null) {
                    str3 = str4;
                }
                map2.put("ploy_id", str3);
            }
            map2.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("commonguide_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        if (command instanceof C1933707b2) {
            View view2 = this.e;
            if ((view2 instanceof FastGiftViewV3) && (fastGiftViewV3 = (FastGiftViewV3) view2) != null) {
                fastGiftViewV3.LJIIJJI(fastGiftViewV3.w.al1());
            }
        }
    }

    public final void LJIJI(IImageModel iImageModel, String str) {
        FastGiftViewV3 fastGiftViewV3;
        IGift iGift = (IGift) GsonProtectorUtils.fromJson(GsonHelper.get(), str, IGift.class);
        if (iGift != null) {
            iGift.enableImageFormatOpt(((Boolean) this.i.getValue()).booleanValue());
            GiftManagerKt.LIZ.getClass();
            GiftManagerKt.LJJIIZI(iGift);
            View view = this.e;
            if ((view instanceof FastGiftViewV3) && (fastGiftViewV3 = (FastGiftViewV3) view) != null) {
                fastGiftViewV3.y = iImageModel;
                fastGiftViewV3.LJIIJJI(fastGiftViewV3.w.al1());
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
    }

    public final void LJIJ(IImageModel iImageModel, String str) {
        Object objCreateFailure;
        FastGiftViewV3 fastGiftViewV3;
        try {
            C1644050sm8 c1644050sm8 = (C1644050sm8) GsonHelper.get().fromJson(str, C1644050sm8.class);
            if (c1644050sm8 != null) {
                boolean z = true;
                if (!TextUtils.isEmpty(c1644050sm8.LIZ)) {
                    C1644200smN c1644200smN = (C1644200smN) GsonHelper.get().fromJson(c1644050sm8.LIZJ, C1644200smN.class);
                    IGift iGift = (IGift) GsonHelper.get().fromJson(c1644050sm8.LIZ, IGift.class);
                    if (iGift != null) {
                        iGift.enableImageFormatOpt(((Boolean) this.i.getValue()).booleanValue());
                    }
                    GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
                    if (c1644200smN == null) {
                        z = false;
                    }
                    Intrinsics.checkNotNull(iGift);
                    giftManagerKt.getClass();
                    GiftManagerKt.LJJIJ(z, iGift);
                    View view = this.e;
                    if ((view instanceof FastGiftViewV3) && (fastGiftViewV3 = (FastGiftViewV3) view) != null) {
                        fastGiftViewV3.y = iGift.getImage();
                        fastGiftViewV3.LJIIJJI(fastGiftViewV3.w.al1());
                        return;
                    }
                    return;
                }
            }
            LJIJI(iImageModel, str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.fas2.too23", "prfas1tagimod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LJIJI(iImageModel, str);
        }
    }

    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zIsAnchor;
        boolean z;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1644050sm8 c1644050sm8;
        FastGiftViewV3 fastGiftViewV3;
        FastGiftViewV3 fastGiftViewV32;
        FastGiftViewV3 fastGiftViewV33;
        InterfaceC1642330sjM interfaceC1642330sjM;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (this.g) {
            return;
        }
        this.e = view;
        InterfaceC1643890sls interfaceC1643890sls = this.c;
        InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
        boolean z2 = false;
        if (interfaceC1605870rmYLIZ != null && (interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1642330sjM.class)) != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = false;
        }
        interfaceC1643890sls.Kb(this.e, zIsAnchor);
        this.f = dataCenter;
        IImageModel image = null;
        if (C1644030sm6.LIZIZ()) {
            getContext();
            boolean z3 = view instanceof FastGiftViewV3;
            if (z3) {
                FastGiftViewV3 fastGiftViewV34 = (FastGiftViewV3) view;
                if (fastGiftViewV34 != null) {
                    fastGiftViewV34.LIZLLL(dataCenter);
                }
                if (z3 && (fastGiftViewV33 = (FastGiftViewV3) view) != null) {
                    fastGiftViewV33.LJIIJJI(fastGiftViewV33.w.al1());
                    return;
                }
                return;
            }
            return;
        }
        IRoomAuthStatus roomAuthStatus = getRoom().getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.isEnableGift()) {
            z = true;
        } else {
            z = false;
        }
        if (getRoom().isMediaRoom()) {
            if (z && GiftManagerKt.LJIIL() != null) {
                ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJ(RevToolbarButton.FastGift);
            } else {
                ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
            }
        }
        getContext();
        boolean z4 = view instanceof FastGiftViewV3;
        if (z4) {
            FastGiftViewV3 fastGiftViewV35 = (FastGiftViewV3) view;
            if (fastGiftViewV35 != null) {
                fastGiftViewV35.LIZLLL(dataCenter);
            }
            if (z4 && (fastGiftViewV32 = (FastGiftViewV3) view) != null) {
                fastGiftViewV32.LJIIJJI(fastGiftViewV32.w.al1());
            }
        }
        if (GiftManagerKt.LJIIL() != null) {
            return;
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.g1.LIZ(giftContextLIZIZ, GiftContext.p2[65])) != null && (c1644050sm8 = (C1644050sm8) interfaceC1162304Zu.getValue()) != null && c1644050sm8.LJ != null) {
            GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
            if (c1644050sm8.LIZLLL != null) {
                z2 = true;
            }
            IGift iGift = c1644050sm8.LJ;
            Intrinsics.checkNotNull(iGift);
            giftManagerKt.getClass();
            GiftManagerKt.LJJIJ(z2, iGift);
            View view2 = this.e;
            if ((view2 instanceof FastGiftViewV3) && (fastGiftViewV3 = (FastGiftViewV3) view2) != null) {
                IGift iGift2 = c1644050sm8.LJ;
                if (iGift2 != null) {
                    image = iGift2.getImage();
                }
                fastGiftViewV3.y = image;
                fastGiftViewV3.LJIIJJI(fastGiftViewV3.w.al1());
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
    }

    public ToolbarFastGiftBehavior(InterfaceC1642330sjM roomDataService, InterfaceC1643890sls toolbarService, InterfaceC1644080smB bubbleManager) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(toolbarService, "toolbarService");
        Intrinsics.checkNotNullParameter(bubbleManager, "bubbleManager");
        this.b = roomDataService;
        this.c = toolbarService;
        this.d = bubbleManager;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(122));
    }
}
