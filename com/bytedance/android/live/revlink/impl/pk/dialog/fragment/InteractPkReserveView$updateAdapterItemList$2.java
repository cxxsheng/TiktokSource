package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.C171A;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IReserveRecord;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final /* synthetic */ class InteractPkReserveView$updateAdapterItemList$2 extends FunctionReferenceImpl implements Function2<IReserveRecord, Function1<? super Integer, ? extends Unit>, Unit> {
    public InteractPkReserveView$updateAdapterItemList$2(Object obj) {
        super(2, obj, InteractPkReserveView.class, "openReserveReplyDialog", "openReserveReplyDialog(Lcom/bytedance/android/livesdk/link/model/IReserveRecord;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(IReserveRecord iReserveRecord, Function1<? super Integer, ? extends Unit> function1) {
        invoke2(iReserveRecord, (Function1<? super Integer, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IReserveRecord p0, Function1<? super Integer, Unit> p1) {
        String realNickName;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        InteractPkReserveView interactPkReserveView = (InteractPkReserveView) this.receiver;
        interactPkReserveView.getClass();
        long j = interactPkReserveView.h;
        String userId = p0.getUser().getUserId();
        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
        long roomId = p0.getRoom().getRoomId();
        String battleAttachedInfo = p0.getBattleAttachedInfo();
        String reserveId = p0.getReserveId();
        String userId2 = p0.getUser().getUserId();
        Intrinsics.checkNotNullExpressionValue(userId2, "getUserId(...)");
        C171A c171a = new C171A(userId, battleAttachedInfo, j, roomId, reserveId, userId2, 8);
        Context context = interactPkReserveView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IBaseUser user = p0.getUser();
        if (user == null || (realNickName = user.getRealNickName()) == null) {
            realNickName = "";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnchorReplyReserveDialog(context, c171a, realNickName, interactPkReserveView.f, p1));
        Function1<? super Boolean, Unit> function1 = interactPkReserveView.f;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }
}
