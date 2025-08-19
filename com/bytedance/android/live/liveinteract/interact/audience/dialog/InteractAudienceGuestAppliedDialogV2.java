package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import X.C0C58;
import X.C0C7H;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21248617yr;
import X.C310300BzF;
import X.C945080aal;
import X.InterfaceC1698806eF;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InteractAudienceGuestAppliedDialogV2 extends CommonStandardBottomDialog implements InterfaceC1698806eF<Integer> {
    public CompositeDisposable compositeDisposable;
    public IBaseUser currentUser;
    public DataCenter dataCenter;
    public IRoom room;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39b9;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final IBaseUser getCurrentUser() {
        return this.currentUser;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
        C0C7H.LJIIJ().LJIIIZ(this);
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final void setCurrentUser(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<set-?>");
        this.currentUser = iBaseUser;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    @Override // X.InterfaceC1698806eF
    public void onChanged(Integer num) {
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 0) {
                dismiss();
            }
        }
    }

    public final String getWaitingCount(int i) {
        if (i != 0 && i != 1) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119bee, String.valueOf(i - 1));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            return strLJJIIJ;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d13);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        long roomId;
        super.onCreate(bundle);
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom = this.room;
        long roomId2 = 0;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        IRoom iRoom2 = this.room;
        if (iRoom2 != null) {
            roomId2 = iRoom2.getRoomId();
        }
        Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = linkAudienceApi.getUserWaitingRankPosition(roomId, roomId2, 4, 2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2(this, 10), new AConsumerS90S0100000_2(this, 11));
        if (disposableSubscribe != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 374));
        C0C7H.LJIIJ().LJI(this);
        if (TextUtils.isEmpty(C0C58.LJIIL().LJJIIZI)) {
            View viewFindViewById = findViewById(R.id.vhu);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.cmr);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
        } else {
            View viewFindViewById3 = findViewById(R.id.vhu);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            View viewFindViewById4 = findViewById(R.id.cmr);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
            TextView textView = (TextView) findViewById(R.id.a2m);
            if (textView != null) {
                textView.setText(C0C58.LJIIL().LJJIIZI);
            }
        }
        ((LottieAnimationView) findViewById(R.id.a2i)).setAnimation("link_apply_waiting.json");
        C310300BzF.LJIILIIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cmr), new ACListenerS40S0100000_2(this, 375));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vhu), new ACListenerS40S0100000_2(this, 376));
        IRoom iRoom3 = this.room;
        if (iRoom3 != null && iRoom3.isThirdParty()) {
            findViewById(R.id.cmr).setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractAudienceGuestAppliedDialogV2(Context context, DataCenter dataCenter) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.room = (IRoom) dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        this.currentUser = currentUser;
        this.compositeDisposable = new CompositeDisposable();
    }
}
