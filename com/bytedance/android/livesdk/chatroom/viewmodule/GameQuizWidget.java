package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C06PI;
import X.C1461740o25;
import X.C1621630sBy;
import X.C1673506aA;
import X.C1713006gX;
import X.C2476009gJ;
import X.C941030aUE;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.GameQuizInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.GameQuizTipDialog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* loaded from: classes34.dex */
public final class GameQuizWidget extends LiveWidget implements OnMessageListener, WeakHandler.IHandler {
    public static int e = -1;
    public static int f = -1;
    public GameQuizTipDialog a;
    public boolean b;
    public long c;
    public final C06PI d = new C06PI(this);

    public interface GameQuizApi {
        @GET("/live/gamb/_get")
        Observable<C941030aUE<List<GameQuizInfo>>> checkQuizState(@Query("room_id") long j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public GameQuizWidget() {
        if (e == -1) {
            e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF2200");
            f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#404040");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManagerLJ;
        if (!this.b && (iMessageManagerLJ = C1461740o25.LJ(this.dataCenter)) != null) {
            iMessageManagerLJ.removeMessageListener(this);
        }
        GameQuizTipDialog gameQuizTipDialog = this.a;
        if (gameQuizTipDialog != null && gameQuizTipDialog.isShowing()) {
            this.a.dismiss();
        }
        super.onDestroy();
    }

    public final void Ig() {
        SpannableString spannableString;
        if (this.b) {
            spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a15f));
            spannableString.setSpan(new ForegroundColorSpan(e), 0, spannableString.length(), 33);
        } else {
            String nickName = ((Room) this.dataCenter.get("data_room")).getOwner().getNickName();
            if (TextUtils.isEmpty(nickName)) {
                nickName = C1621630sBy.LJJIII(R.string.__res_0x7f118e6f);
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a160);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(e);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nickName);
            sb.append(strLJJIII);
            spannableString = new SpannableString(StringBuilderCache.release(sb));
            spannableString.setSpan(foregroundColorSpan, 0, nickName.length(), 33);
            spannableString.setSpan(foregroundColorSpan2, nickName.length(), spannableString.length(), 33);
        }
        if (this.a == null) {
            Context context = this.context;
            boolean z = this.b;
            C06PI c06pi = this.d;
            c06pi.getClass();
            int[] iArr = {0, 0};
            View view = c06pi.a;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            this.a = new GameQuizTipDialog(context, z, spannableString, iArr);
        }
        if (!this.a.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
        } else {
            this.a.refreshCountDown();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "GameQuizWidget_onCreate_handler");
        this.b = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        this.c = ((Long) this.dataCenter.get("data_room_id")).longValue();
        if (this.b) {
            if (!LivePluginProperties.GAME_QUIZ_ANCHOR_TIP_SHOW.LIZ().booleanValue()) {
                weakHandler.postDelayed(new ARunnableS342S0100000_3(this, 29), 2000L);
            }
        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) this.context) == 1) {
            C1713006gX.LIZLLL().getClass();
            ((GameQuizApi) LiveClient.get().getService(GameQuizApi.class)).checkQuizState(this.c).compose(getAutoUnbindTransformer()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 358), new AConsumerS174S0000000_3(15));
            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.dataCenter);
            if (iMessageManagerLJ != null) {
                iMessageManagerLJ.addMessageListener(MessageType.GAME_QUIZ.getIntType(), this);
            }
        }
        C1673506aA.LJFF().LIZJ(this.d, ToolbarButton.GAME_QUIZ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        GameQuizInfo gameQuizInfoLJIILJJIL = ((C2476009gJ) iMessage).LJIILJJIL();
        if (gameQuizInfoLJIILJJIL != null && gameQuizInfoLJIILJJIL.getStatus() == 1 && gameQuizInfoLJIILJJIL.getRoomId() == this.c) {
            Ig();
        }
    }
}
