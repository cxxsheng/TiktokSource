package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.appointment.AppointmentApi;
import com.bytedance.android.livesdk.chatroom.appointment.SubscribeStatusData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* renamed from: X.04ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1186904ds extends LiveRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public TextView b;
    public TextView c;
    public ImageView d;
    public boolean e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37c9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        this.e = false;
    }

    public final void Ig() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11901c));
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText("");
            textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f085fc7));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 549));
            textView2.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11900e));
        }
    }

    public final void Jg() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11901a));
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119015));
            textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f085fcb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 550));
            textView2.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f119018));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        this.b = (TextView) findViewById(R.id._2g1_res_0x7f0ab922);
        this.c = (TextView) findViewById(R.id.btn_subscribe);
        this.d = (ImageView) findViewById(R.id.nm1);
        Jg();
        AppointmentApi appointmentApi = (AppointmentApi) LiveClient.get().getService(AppointmentApi.class);
        C04YG c04yg = RoomContext.R9;
        long createTime = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            createTime = value.getCreateTime();
        }
        Observable<C1430760nE7<SubscribeStatusData, Extra>> observableQuerySubscribetStatus = appointmentApi.querySubscribetStatus(ownerUserIdString, createTime);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableQuerySubscribetStatus.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 63), 18), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(39), 18)), this.a);
    }
}
