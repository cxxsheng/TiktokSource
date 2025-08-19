package X;

import Y.AConsumerS45S0400000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.CoreRoomApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304710BqE extends FrameLayout {
    public final TextView a;
    public final LiveDoubleColorBallAnimationView b;
    public final Disposable c;
    public final C274780Aj3 d;

    public final void setContentText(CharSequence charSequence) {
        this.b.setVisibility(4);
        this.a.setVisibility(0);
        this.a.setText(charSequence);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.EndingDialogView", "com_bytedance_android_live_broadcast_refactoring_EndingDialogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Bundle bundle, String str, HashMap map) {
        if (bundle != null && bundle.containsKey("time") && !Intrinsics.areEqual(str, "start")) {
            map.put("interval_time", String.valueOf(System.currentTimeMillis() - bundle.getLong("time")));
        }
        map.put("action_type", str);
        map.put("is_new_ending_dialog", String.valueOf(C304730BqG.LIZ.getValue().LIZ()));
        C2359291HGy.LIZLLL().sendLog("anchor_close_live_action", map, this.d, new RemoveStagingFlagLog());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C304710BqE(Context context, Room mRoom, CharSequence defaultMessage, Bundle bundle, HashMap<String, String> extra) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(defaultMessage, "defaultMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3945, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ek7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = liveDoubleColorBallAnimationView;
        String string = "click";
        if (bundle != null) {
            string = bundle.getString("action_type", "click");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = string;
        c274780Aj3.LIZ = "live_take";
        this.d = c274780Aj3;
        liveDoubleColorBallAnimationView.setVisibility(0);
        textView.setVisibility(4);
        this.c = ((CoreRoomApi) LiveClient.get().getService(CoreRoomApi.class)).fetchEndingBlockingStrategy(mRoom.getRoomId()).timeout(C304730BqG.LIZ.getValue().LIZJ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS45S0400000_6(bundle, this, defaultMessage, extra, 0), new AConsumerS45S0400000_6(bundle, this, defaultMessage, extra, 1));
    }
}
