package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver;

import X.C269470AaU;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.message.model.IGroupLiveGiftRecipientRecommendMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final /* synthetic */ class GiftGroupLiveRecommendService$receiveRecommendMessage$1 extends FunctionReferenceImpl implements Function1<IGroupLiveGiftRecipientRecommendMessage, Unit> {
    public GiftGroupLiveRecommendService$receiveRecommendMessage$1(Object obj) {
        super(1, obj, C269470AaU.class, "onReceiveMessage", "onReceiveMessage(Lcom/bytedance/android/livesdk/message/model/IGroupLiveGiftRecipientRecommendMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IGroupLiveGiftRecipientRecommendMessage iGroupLiveGiftRecipientRecommendMessage) {
        invoke2(iGroupLiveGiftRecipientRecommendMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IGroupLiveGiftRecipientRecommendMessage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C269470AaU c269470AaU = (C269470AaU) this.receiver;
        c269470AaU.getClass();
        HashMap map = new HashMap();
        Map<String, String> extra = p0.getExtra();
        if (extra != null) {
            map.putAll(extra);
        }
        map.put("group_live_to_user_st", "rec");
        c269470AaU.b.LIZJ(UserIdCompat.Companion.userId(Long.valueOf(p0.getUserId()), p0.getRecipientUserOpenId()), String.valueOf(p0.getReason()), p0.getExtra(), map);
    }
}
