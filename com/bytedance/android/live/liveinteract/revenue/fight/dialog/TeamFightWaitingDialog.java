package com.bytedance.android.live.liveinteract.revenue.fight.dialog;

import X.C05F3;
import X.C0C62;
import X.C0C7H;
import X.C0CCE;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21248617yr;
import X.C306630BtK;
import X.C308500BwL;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeamFightWaitingDialog extends LinkCommonBottomDialog implements InterfaceC1698806eF<Integer> {
    public HSImageView anchorAvatar;
    public TextView applyText;
    public View cancelApplyBtn;
    public final CompositeDisposable compositeDisposable;
    public final DataCenter dataCenter;
    public ImageView loadingIcon;
    public final IRoom room;
    public ImageView teamIcon;
    public TextView waitingText;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39cc;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        C0C7H.LJIIJ().LJIIIZ(this);
        this.compositeDisposable.dispose();
    }

    private final boolean isApplyingRedTeam() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtZk1 = teamFightContextLIZJ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void setIconByApplyTeam() {
        int i;
        int i2;
        ImageView imageView = this.teamIcon;
        if (imageView != null) {
            if (isApplyingRedTeam()) {
                i2 = R.drawable.__res_0x7f087208;
            } else {
                i2 = R.drawable.__res_0x7f087207;
            }
            imageView.setImageResource(i2);
        }
        ImageView imageView2 = this.loadingIcon;
        if (imageView2 != null) {
            if (isApplyingRedTeam()) {
                i = R.drawable.__res_0x7f087205;
            } else {
                i = R.drawable.__res_0x7f087203;
            }
            imageView2.setImageResource(i);
        }
    }

    @Override // X.InterfaceC1698806eF
    public void onChanged(Integer num) {
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 0) {
                dismiss();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IImageModel avatarThumb;
        long roomId;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe3;
        String strLJJIII;
        IBaseUser baseOwner;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        this.cancelApplyBtn = findViewById(R.id.b5b);
        this.anchorAvatar = (HSImageView) findViewById(R.id.alt);
        this.loadingIcon = (ImageView) findViewById(R.id.a2h);
        this.teamIcon = (ImageView) findViewById(R.id.z2e);
        this.applyText = (TextView) findViewById(R.id.kh7);
        this.waitingText = (TextView) findViewById(R.id._472_res_0x7f0aca09);
        HSImageView hSImageView = this.anchorAvatar;
        IRoom iRoom = this.room;
        if (iRoom != null && (baseOwner = iRoom.getBaseOwner()) != null) {
            avatarThumb = baseOwner.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarThumb);
        setIconByApplyTeam();
        TextView textView = this.applyText;
        if (textView != null) {
            if (isApplyingRedTeam()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d9);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d8);
            }
            textView.setText(strLJJIII);
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom2 = this.room;
        long roomId2 = 0;
        if (iRoom2 != null) {
            roomId = iRoom2.getRoomId();
        } else {
            roomId = 0;
        }
        IRoom iRoom3 = this.room;
        if (iRoom3 != null) {
            roomId2 = iRoom3.getRoomId();
        }
        Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = linkAudienceApi.getUserWaitingRankPosition(roomId, roomId2, currentScene, 2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe4 = userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 327), 156), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 328), 156));
        if (disposableSubscribe4 != null) {
            this.compositeDisposable.add(disposableSubscribe4);
        }
        View view = this.cancelApplyBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 329)));
        }
        C0C7H.LJIIJ().LJI(this);
        if (this.room.isLiveTypeAudio()) {
            C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ != null && (interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 330), 156))) != null) {
                this.compositeDisposable.add(disposableSubscribe3);
            }
        } else {
            C0C62 c0c62LJIIIIZZ2 = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ2 != null && (interfaceC1702406epLLIIZ = c0c62LJIIIIZZ2.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 331), 156))) != null) {
                this.compositeDisposable.add(disposableSubscribe);
            }
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 332), 156))) != null) {
            this.compositeDisposable.add(disposableSubscribe2);
        }
        C308500BwL.LJII("show");
        ALogger.w("TeamFight", "TeamFightWaitingDialog show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightWaitingDialog(Context context, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.room = (IRoom) dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        this.compositeDisposable = new CompositeDisposable();
    }
}
