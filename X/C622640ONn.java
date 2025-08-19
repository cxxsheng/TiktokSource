package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ONn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622640ONn implements InterfaceC622650ONo {
    public final /* synthetic */ LivePromotionCardV2 LIZ;
    public final /* synthetic */ ViewGroup LIZIZ;
    public final /* synthetic */ LivePromotionCardArgument LIZJ;

    @Override // X.InterfaceC622650ONo
    public final LivePromotionCardV2$containerAbility$1$eventAction$1 LIZIZ() {
        return new LivePromotionCardV2$containerAbility$1$eventAction$1(this.LIZ);
    }

    @Override // X.InterfaceC622650ONo
    public final Long LIZJ() {
        C0OP6 c0op6;
        ECUIPromotionV2 eCUIPromotionV2;
        PromotionParams promotionParams = this.LIZ.c;
        if (promotionParams != null) {
            c0op6 = promotionParams.a;
        } else {
            c0op6 = null;
        }
        if (!(c0op6 instanceof ECUIPromotionV2) || (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) == null) {
            return null;
        }
        return Long.valueOf(eCUIPromotionV2.getCurrentTime());
    }

    @Override // X.InterfaceC622650ONo
    public final boolean LJI(View cartView) {
        Intrinsics.checkNotNullParameter(cartView, "cartView");
        PromotionParams promotionParams = this.LIZ.c;
        if (promotionParams != null) {
            return this.LIZJ.getContainerHandler().LJIIIZ(cartView, promotionParams.a);
        }
        return false;
    }

    @Override // X.InterfaceC622650ONo
    public final void LJFF(Action action) {
        LiveRoomParams liveRoomParams;
        String roomId;
        String roomUniqueKey;
        Intrinsics.checkNotNullParameter(action, "action");
        PromotionParams promotionParams = this.LIZ.c;
        if (promotionParams != null) {
            liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        } else {
            liveRoomParams = null;
        }
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        C2345511Gks.LIZ(roomId, roomUniqueKey, Action.SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR, null);
    }

    public C622640ONn(LivePromotionCardV2 livePromotionCardV2, ViewGroup viewGroup, LivePromotionCardArgument livePromotionCardArgument) {
        this.LIZ = livePromotionCardV2;
        this.LIZIZ = viewGroup;
        this.LIZJ = livePromotionCardArgument;
    }

    @Override // X.InterfaceC622650ONo
    public final Long LJ(long j, long j2, boolean z, boolean z2) {
        C0OP6 c0op6;
        ECUIPromotionV2 eCUIPromotionV2;
        ECPromotionAuctionInfo auctionInfo;
        PromotionParams promotionParams = this.LIZ.c;
        if (promotionParams != null) {
            c0op6 = promotionParams.a;
        } else {
            c0op6 = null;
        }
        if (!(c0op6 instanceof ECUIPromotionV2) || (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) == null) {
            return null;
        }
        if (z && (auctionInfo = eCUIPromotionV2.getAuctionInfo()) != null) {
            long jLongValue = Long.valueOf(auctionInfo.getEndTime()).longValue();
            if (jLongValue > 0) {
                return Long.valueOf((eCUIPromotionV2.getCurrentTime() + jLongValue) - (j * 1000));
            }
        }
        if (z2) {
            Long lValueOf = Long.valueOf(eCUIPromotionV2.getAuctionV2EndTime());
            if (lValueOf.longValue() > 0) {
                return Long.valueOf((eCUIPromotionV2.getCurrentTime() + lValueOf.longValue()) - (j * 1000));
            }
        }
        long j3 = 1000;
        return Long.valueOf((eCUIPromotionV2.getCurrentTime() + (j2 * j3)) - (j * j3));
    }

    @Override // X.InterfaceC622650ONo
    public final void LIZLLL(String clickArea, boolean z, String str, BtmItemBuilder btmItemBuilder, View view) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LIZ(promotionParams, clickArea, z, str, btmItemBuilder, view);
        }
    }

    @Override // X.InterfaceC622650ONo
    public final void LIZ(String clickArea, Integer num, C0A42 action, int i, int i2, AddCartListener addCartListener, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx) {
        C0OXX c0oxxLIZIZ;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(action, "action");
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            ViewGroup viewGroup = this.LIZIZ;
            IPromotionJumpDispatcher iPromotionJumpDispatcher = livePromotionCardV2.a.LJI;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iPromotionJumpDispatcher.LIZIZ(i, i2, -1, context, btmModel, addCartListener, promotionParams, action, livePromotionCardV2, interfaceC623520OQx, num, clickArea);
            return;
        }
        if (interfaceC623520OQx == null || (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("container_handle_click", "promotion_model_null", false, null, null, null)) == null) {
            return;
        }
        c0oxxLIZIZ.LIZLLL(false);
    }
}
