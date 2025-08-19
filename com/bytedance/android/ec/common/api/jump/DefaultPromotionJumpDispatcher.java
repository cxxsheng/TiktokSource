package com.bytedance.android.ec.common.api.jump;

import X.C0A42;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultPromotionJumpDispatcher implements IPromotionJumpDispatcher {
    public static final DefaultPromotionJumpDispatcher INSTANCE = new DefaultPromotionJumpDispatcher();

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZ(Context context, String schema, BtmModel btmModel, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZIZ(int i, int i2, int i3, Context context, BtmModel btmModel, AddCartListener addCartListener, PromotionParams promotionParams, C0A42 action, ILivePromotionCard iLivePromotionCard, InterfaceC623520OQx interfaceC623520OQx, Integer num, String clickArea) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZJ(PromotionParams promotionParams, String clickArea, boolean z, String str, BtmItemBuilder btmItemBuilder, View view, boolean z2) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZLLL(Context context, BtmModel btmModel, PromotionParams promotionParams, InterfaceC623520OQx interfaceC623520OQx, String schema, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJ(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, int i) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJFF(Context context, PromotionParams promotionParams, BtmModel btmModel, ListItemButtonModule$addCartListener$1 listItemButtonModule$addCartListener$1, View view, Pair pair) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJI(Context context, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJII(Context context, String clickArea, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, View view, Pair pair) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void askExplain(Context context, PromotionParams promotionParams, Function1<? super Long, Unit> success) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(success, "success");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void clickLongPress(Context context, String clickArea, PromotionParams promotionParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void clickStepperCart(Context context, PromotionParams promotionParams, String str, BtmModel btmModel, AddCartListener addCartListener, BtmItemBuilder btmItemBuilder, View view, StepperActionType stepperAction, int i, int i2) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(stepperAction, "stepperAction");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void open3DGoodPage(Context context, String str, BtmModel btmModel, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void openFromShopPage(Context context, String str, LiveRoomParams liveRoomParams, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void openMall(Context context, LiveRoomParams liveRoomParams, String str, String str2, BtmModel btmModel, List<String> list, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void preloadPromotionDetail(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
    }
}
