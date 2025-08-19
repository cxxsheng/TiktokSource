package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C12M5;
import X.C1419205aF;
import X.C1637570sbg;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoTalkRoomApplyCancelDialog extends LinkCommonBottomDialog {
    public static final C1419205aF Companion = new Object() { // from class: X.05aF
    };
    public static final String TAG = "VideoTalkRoomApplyCancelDialog";
    public final CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public boolean isApply;
    public int mPosition;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ac7;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final int getMPosition() {
        return this.mPosition;
    }

    public final boolean isApply() {
        return this.isApply;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    private final void getWaitingRankState() {
        DataCenterCommonFields dataCenterCommonFieldsMiddlewareCommon;
        IRoom room;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (dataCenterCommonFieldsMiddlewareCommon = DataCenterMiddlewareExKt.middlewareCommon(dataCenter)) != null && (room = dataCenterCommonFieldsMiddlewareCommon.getRoom()) != null) {
            long id = room.getId();
            Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getUserWaitingRankPosition(id, id, 8, 0);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 42), 9), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(23), 9));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void setApply(boolean z) {
        this.isApply = z;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setMPosition(int i) {
        this.mPosition = i;
    }

    public final void updateWaitingRankInfo(IGetUserWaitingRankResult iGetUserWaitingRankResult) {
        findViewById(R.id.n_g_res_0x7f0a5f84).setVisibility(0);
        ((TextView) findViewById(R.id._3ks_res_0x7f0ac00f)).setText(iGetUserWaitingRankResult.getPrompt());
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.isApply) {
            findViewById(R.id._4jw_res_0x7f0ac637).setVisibility(0);
            findViewById(R.id.c1t).setVisibility(8);
            findViewById(R.id.n_g_res_0x7f0a5f84).setVisibility(8);
        } else {
            findViewById(R.id._4jw_res_0x7f0ac637).setVisibility(8);
            findViewById(R.id.c1t).setVisibility(0);
            getWaitingRankState();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4jw_res_0x7f0ac637), new ACListenerS40S0100000_2(this, 358));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c1t), new ACListenerS40S0100000_2(this, 359));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 360));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkRoomApplyCancelDialog(Context context, DataCenter dataCenter, int i, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataCenter = dataCenter;
        this.mPosition = i;
        this.isApply = z;
        this.compositeDisposable = new CompositeDisposable();
    }
}
