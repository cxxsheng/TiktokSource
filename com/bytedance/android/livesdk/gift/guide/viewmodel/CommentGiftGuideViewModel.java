package com.bytedance.android.livesdk.gift.guide.viewmodel;

import X.C0QEC;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1148720ftD;
import X.C1486800ogV;
import X.C1586000rGV;
import X.C15979067i;
import X.C1641980sin;
import X.C1643770slg;
import X.C1644670sn8;
import X.C1645340soD;
import X.C1649330sue;
import X.C20936016pX;
import X.C658270Pl8;
import X.C774580UJx;
import X.C781420UeH;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC20867216eR;
import X.InterfaceC20938116ps;
import X.InterfaceC21148917im;
import Y.AConsumerS112S0100000_25;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS83S1000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class CommentGiftGuideViewModel extends ViewModel {
    public final MutableLiveData<C1148720ftD> a = new MutableLiveData<>();
    public Runnable b;
    public Disposable c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1() {
        String str;
        String string;
        C1148720ftD value = this.a.getValue();
        if (value != null) {
            long j = value.LJI;
            if (j > 0) {
                C1148720ftD value2 = this.a.getValue();
                String str2 = "";
                if (value2 == null || (str = value2.LJII) == null) {
                    str = "";
                }
                long j2 = 0;
                Object[] objArr = 0 == true ? 1 : 0;
                Object[] objArr2 = 0 == true ? 1 : 0;
                Object[] objArr3 = 0 == true ? 1 : 0;
                Object[] objArr4 = 0 == true ? 1 : 0;
                Object[] objArr5 = 0 == true ? 1 : 0;
                Object[] objArr6 = 0 == true ? 1 : 0;
                Object[] objArr7 = 0 == true ? 1 : 0;
                Object[] objArr8 = 0 == true ? 1 : 0;
                Object[] objArr9 = 0 == true ? 1 : 0;
                Object[] objArr10 = 0 == true ? 1 : 0;
                Object[] objArr11 = 0 == true ? 1 : 0;
                Object[] objArr12 = 0 == true ? 1 : 0;
                Object[] objArr13 = 0 == true ? 1 : 0;
                Object[] objArr14 = 0 == true ? 1 : 0;
                Object[] objArr15 = 0 == true ? 1 : 0;
                Object[] objArr16 = 0 == true ? 1 : 0;
                Object[] objArr17 = 0 == true ? 1 : 0;
                Object[] objArr18 = 0 == true ? 1 : 0;
                Object[] objArr19 = 0 == true ? 1 : 0;
                Object[] objArr20 = 0 == true ? 1 : 0;
                Object[] objArr21 = 0 == true ? 1 : 0;
                Object[] objArr22 = 0 == true ? 1 : 0;
                Object[] objArr23 = 0 == true ? 1 : 0;
                Object[] objArr24 = 0 == true ? 1 : 0;
                Object[] objArr25 = 0 == true ? 1 : 0;
                Object[] objArr26 = 0 == true ? 1 : 0;
                Object[] objArr27 = 0 == true ? 1 : 0;
                Object[] objArr28 = 0 == true ? 1 : 0;
                this.c = C1641980sin.LJIILJJIL(new C1645340soD(j, SendGiftSource.Comment, null, objArr, 0, 0 == true ? 1 : 0, objArr2, "comment_guide", str, objArr3, 0 == true ? 1 : 0, objArr4, objArr5, 0 == true ? 1 : 0, objArr6, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr7, j2, objArr8, 0 == true ? 1 : 0, objArr9, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr10, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, 0 == true ? 1 : 0, j2, objArr17, objArr18, 0 == true ? 1 : 0, objArr19, objArr20, objArr21, objArr22, objArr23, objArr24, 0 == true ? 1 : 0, objArr25, objArr26, objArr27, objArr28, -388, 262143), 1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS83S1000000_32(str, 3), 3), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(119), 3));
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
                HashMap map = new HashMap();
                map.put("gift_id", String.valueOf(j));
                C1148720ftD value3 = this.a.getValue();
                if (value3 != null && (string = Integer.valueOf(value3.LJFF).toString()) != null) {
                    str2 = string;
                }
                map.put("gift_price", str2);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("gift_guide_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1(final String comment) {
        boolean z;
        final IGift iGiftLJIIIIZZ;
        Long l;
        long diamondCount;
        IRoom room;
        IRoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Preference preference = C1649330sue.LJFF;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        final int size = 0;
        if (System.currentTimeMillis() - ((Number) preference.getValue(null, kPropertyArr[4])).longValue() < 86400000) {
            preference.setValue(null, kPropertyArr[4], Long.valueOf(System.currentTimeMillis()));
            C1649330sue.LJI.setValue(null, kPropertyArr[5], 0);
        }
        if (C1649330sue.LIZ() < C0QEC.LIZ().LIZLLL() && C1649330sue.LIZ() < C0QEC.LIZ().LJ()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableGift()) {
            z = false;
        }
        int currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).Kb1().LIZ();
        if (currentScene == 10) {
            z = false;
        }
        GiftManagerKt.LIZ.getClass();
        C1486800ogV.LIZ(C1643770slg.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            iGiftLJIIIIZZ = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLJJLIIIJLLLLLLLZ(comment);
            if (iGiftLJIIIIZZ == null) {
                z = false;
            }
        } else {
            if (!TextUtils.isEmpty(comment)) {
                for (String str : GiftManagerKt.LJII.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                    String str2 = str;
                    if (StringsKt__StringsJVMKt.equals(comment, str2, true) && (l = GiftManagerKt.LJII.get(str2)) != null && (iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(l.longValue(), null)) != null && iGiftLJIIIIZZ.isDisplayedOnPanel() && ((iGiftLJIIIIZZ.getType() != 2 && iGiftLJIIIIZZ.getType() != 8 && iGiftLJIIIIZZ.getType() != 11) || GiftManagerKt.LJIJI().V9(iGiftLJIIIIZZ.getPrimaryEffectId()))) {
                        break;
                    }
                }
            }
            iGiftLJIIIIZZ = null;
            z = false;
        }
        InterfaceC21148917im interfaceC21148917imRechargeCenter = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter();
        if (iGiftLJIIIIZZ != null) {
            diamondCount = iGiftLJIIIIZZ.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        if (interfaceC21148917imRechargeCenter.isDiamondAvailable(diamondCount) && z) {
            if (iGiftLJIIIIZZ != null) {
                int diamondCount2 = iGiftLJIIIIZZ.getDiamondCount();
                List<Integer> listLIZJ = C0QEC.LIZ().LIZJ();
                if (listLIZJ != null) {
                    int size2 = listLIZJ.size();
                    int i = 0;
                    while (true) {
                        if (i < size2) {
                            if (diamondCount2 < listLIZJ.get(i).intValue()) {
                                if (i > 0) {
                                    size = i - 1;
                                }
                            } else {
                                i++;
                            }
                        } else if (listLIZJ.size() > 0) {
                            size = listLIZJ.size() - 1;
                        }
                    }
                }
                final C1586000rGV c1586000rGVLIZ = C0QEC.LIZ();
                Function1<C1148720ftD, Unit> function1 = new Function1<C1148720ftD, Unit>() { // from class: com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel$onCommentChanged$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1148720ftD c1148720ftD) {
                        int size3;
                        String str3;
                        List<String> listLIZ;
                        String str4;
                        List<String> listLIZIZ;
                        C1148720ftD updateModel = c1148720ftD;
                        Intrinsics.checkNotNullParameter(updateModel, "$this$updateModel");
                        updateModel.LIZ = true;
                        int i2 = size;
                        List<String> listLIZIZ2 = c1586000rGVLIZ.LIZIZ();
                        int size4 = 0;
                        if (listLIZIZ2 != null) {
                            size3 = listLIZIZ2.size();
                        } else {
                            size3 = 0;
                        }
                        String str5 = "";
                        if (i2 >= size3 || (listLIZIZ = c1586000rGVLIZ.LIZIZ()) == null || (str3 = listLIZIZ.get(size)) == null) {
                            str3 = "";
                        }
                        updateModel.LIZIZ = str3;
                        int i3 = size;
                        List<String> listLIZ2 = c1586000rGVLIZ.LIZ();
                        if (listLIZ2 != null) {
                            size4 = listLIZ2.size();
                        }
                        if (i3 < size4 && (listLIZ = c1586000rGVLIZ.LIZ()) != null && (str4 = listLIZ.get(size)) != null) {
                            str5 = str4;
                        }
                        updateModel.LIZJ = str5;
                        updateModel.LIZLLL = iGiftLJIIIIZZ.getImage();
                        C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
                        GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
                        Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
                        updateModel.LJ = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
                        updateModel.LJFF = iGiftLJIIIIZZ.getDiamondCount();
                        updateModel.LJI = iGiftLJIIIIZZ.getId();
                        String str6 = comment;
                        Intrinsics.checkNotNullParameter(str6, "<set-?>");
                        updateModel.LJII = str6;
                        return Unit.INSTANCE;
                    }
                };
                C1148720ftD value = this.a.getValue();
                if (value == null) {
                    value = new C1148720ftD();
                }
                function1.invoke(value);
                this.a.setValue(value);
                Preference preference2 = C1649330sue.LJI;
                KProperty<?>[] kPropertyArr2 = C1649330sue.LIZ;
                int iIntValue = ((Number) preference2.getValue(null, kPropertyArr2[5])).intValue();
                int iLIZ = C1649330sue.LIZ();
                preference2.setValue(null, kPropertyArr2[5], Integer.valueOf(iIntValue + 1));
                C1649330sue.LJII.setValue(null, kPropertyArr2[6], Integer.valueOf(iLIZ + 1));
                return;
            }
            return;
        }
        C1148720ftD value2 = this.a.getValue();
        if (value2 != null && value2.LIZ) {
            AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(NitaOptAB.OPEN_ALL);
            C1148720ftD value3 = this.a.getValue();
            if (value3 == null) {
                value3 = new C1148720ftD();
            }
            aFLambdaS390S0000000_32.invoke(value3);
            this.a.setValue(value3);
        }
    }
}
