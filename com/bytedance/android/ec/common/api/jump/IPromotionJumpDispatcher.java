package com.bytedance.android.ec.common.api.jump;

import X.C0A42;
import X.C0OOF;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.response.StepperActionType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule$addCartListener$1;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IPromotionJumpDispatcher {
    public static final C0OOF LIZ = C0OOF.LIZ;

    public static final class DefaultImpls {
    }

    void LIZ(Context context, String str, BtmModel btmModel, String str2);

    void LIZIZ(int i, int i2, int i3, Context context, BtmModel btmModel, AddCartListener addCartListener, PromotionParams promotionParams, C0A42 c0a42, ILivePromotionCard iLivePromotionCard, InterfaceC623520OQx interfaceC623520OQx, Integer num, String str);

    void LIZJ(PromotionParams promotionParams, String str, boolean z, String str2, BtmItemBuilder btmItemBuilder, View view, boolean z2);

    void LIZLLL(Context context, BtmModel btmModel, PromotionParams promotionParams, InterfaceC623520OQx interfaceC623520OQx, String str, String str2);

    void LJ(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, int i);

    void LJFF(Context context, PromotionParams promotionParams, BtmModel btmModel, ListItemButtonModule$addCartListener$1 listItemButtonModule$addCartListener$1, View view, Pair pair);

    void LJI(Context context, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx);

    void LJII(Context context, String str, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, View view, Pair pair);

    void askExplain(Context context, PromotionParams promotionParams, Function1<? super Long, Unit> function1);

    void clickLongPress(Context context, String str, PromotionParams promotionParams);

    void clickStepperCart(Context context, PromotionParams promotionParams, String str, BtmModel btmModel, AddCartListener addCartListener, BtmItemBuilder btmItemBuilder, View view, StepperActionType stepperActionType, int i, int i2);

    void open3DGoodPage(Context context, String str, BtmModel btmModel, boolean z);

    void openFromShopPage(Context context, String str, LiveRoomParams liveRoomParams, BtmModel btmModel);

    void openMall(Context context, LiveRoomParams liveRoomParams, String str, String str2, BtmModel btmModel, List<String> list, String str3);

    void preloadPromotionDetail(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel);
}
