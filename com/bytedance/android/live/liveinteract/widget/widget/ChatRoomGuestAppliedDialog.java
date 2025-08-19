package com.bytedance.android.live.liveinteract.widget.widget;

import X.C05H1;
import X.C0BTP;
import X.C0C58;
import X.C0C7H;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C183P;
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
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChatRoomGuestAppliedDialog extends CommonBottomDialog implements InterfaceC1698806eF<Integer> {
    public C05H1 changeRoom;
    public CompositeDisposable compositeDisposable;
    public IBaseUser currentUser;
    public DataCenter dataCenter;
    public IRoom room;
    public ChatMatchViewModel vm;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d394f;
    }

    public final C05H1 getChangeRoom() {
        return this.changeRoom;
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

    public final ChatMatchViewModel getVm() {
        return this.vm;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
        C0C7H.LJIIJ().LJIIIZ(this);
    }

    public final void startFastMatch() {
        C05H1 c05h1 = this.changeRoom;
        if (c05h1 == null) {
            ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
            if (chatMatchViewModel != null) {
                chatMatchViewModel.dl1(true);
                chatMatchViewModel.fl1(0, this.room, false);
            }
        } else {
            c05h1.show();
        }
        dismiss();
    }

    public final void setChangeRoom(C05H1 c05h1) {
        this.changeRoom = c05h1;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setVm(ChatMatchViewModel chatMatchViewModel) {
        this.vm = chatMatchViewModel;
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
            Intrinsics.checkNotNull(strLJJIIJ);
            return strLJJIIJ;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d13);
        Intrinsics.checkNotNull(strLJJIII);
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        long roomId;
        long roomId2;
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onCreate(bundle);
        this.vm = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom = this.room;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        IRoom iRoom2 = this.room;
        if (iRoom2 != null) {
            roomId2 = iRoom2.getRoomId();
        } else {
            roomId2 = 0;
        }
        Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = linkAudienceApi.getUserWaitingRankPosition(roomId, roomId2, currentScene, 2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 45), 16), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 46), 16));
        if (disposableSubscribe != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
        if (C0BTP.LIZJ() == 1) {
            findViewById(R.id.dbq).setVisibility(0);
            ChatMatchViewModel chatMatchViewModel = this.vm;
            if (chatMatchViewModel != null && (mutableLiveData2 = chatMatchViewModel.e) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                ((TextView) findViewById(R.id.dbq)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f118f39));
                ((LiveDoubleColorBallAnimationView) findViewById(R.id.dbt)).setVisibility(0);
                ((LiveDoubleColorBallAnimationView) findViewById(R.id.dbt)).startAnimate();
            } else {
                if (C0C7H.LJIIJ().LJFF > 0 && System.currentTimeMillis() - C0C7H.LJIIJ().LJFF >= 60000) {
                    ((TextView) findViewById(R.id.dbq)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFE2C55"));
                    C0C7H.LJIIJ().LJFF = 0L;
                }
                ((TextView) findViewById(R.id.dbq)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f118f2c));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.dbq), new ACListenerS40S0100000_2(this, 427));
            findViewById(R.id.dbs).setVisibility(0);
        } else if (C0BTP.LIZJ() == 2) {
            findViewById(R.id.dbn).setVisibility(0);
            ChatMatchViewModel chatMatchViewModel2 = this.vm;
            if (chatMatchViewModel2 != null && (mutableLiveData = chatMatchViewModel2.e) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                ((TextView) findViewById(R.id.dbp)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F161823"));
                ((TextView) findViewById(R.id.dbp)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f118f3a));
                UtilityKotlinExtentionsKt.LJIJJ(findViewById(R.id.dbo));
            } else {
                ((TextView) findViewById(R.id.dbp)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f118f2b));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.dbn), new ACListenerS40S0100000_2(this, 428));
            findViewById(R.id._472_res_0x7f0aca09).setVisibility(8);
            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(18), findViewById(R.id.cmr));
            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(18), findViewById(R.id.vhu));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 429));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cmr), new ACListenerS40S0100000_2(this, 430));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vhu), new ACListenerS40S0100000_2(this, 431));
        IRoom iRoom3 = this.room;
        if (iRoom3 != null && iRoom3.isThirdParty()) {
            findViewById(R.id.cmr).setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomGuestAppliedDialog(Context context, DataCenter dataCenter, C05H1 c05h1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.changeRoom = c05h1;
        this.room = (IRoom) dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        this.currentUser = currentUser;
        this.compositeDisposable = new CompositeDisposable();
    }
}
