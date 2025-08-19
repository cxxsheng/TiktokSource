package Y;

import X.AbstractViewOnAttachStateChangeListenerC872800Y5r;
import X.C03WC;
import X.C0UQW;
import X.C0UQY;
import X.C0W2K;
import X.C0W3I;
import X.C1231970i3U;
import X.C2397761Imx;
import X.C787460Uo1;
import X.C789810Uro;
import X.C793650Uy0;
import X.C809930VjA;
import X.C823920WDr;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import X.ViewOnTouchListenerC21603019Zp;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.livesdk.chatroom.event.AppLifecycleEvent;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.oscar.common.view.ui.settings.PassportDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.accountmanager.SocialSettingsQueryData;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeKeva;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeResponse;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardHeaderView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ab.SystemAuthSettingExplainTextSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.MaybeEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class AConsumerS106S0100000_19 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$101(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$102(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$103(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$108(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$109(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$110(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$111(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$112(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$113(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$114(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$115(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$116(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$117(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$118(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$119(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$120(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$121(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$122(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$123(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$124(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$125(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$126(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$127(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$128(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$130(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$131(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$135(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$136(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$137(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$138(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$139(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$140(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$141(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$142(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$143(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$144(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$145(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$146(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$147(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$148(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$149(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$150(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$151(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$152(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$153(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$154(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$155(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$156(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$157(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$158(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$159(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$160(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$161(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$162(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$163(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$164(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$165(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$166(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$167(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$168(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$169(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$170(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$171(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$172(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$173(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$175(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$176(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$177(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$178(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$179(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$180(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$181(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$182(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$183(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$184(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$185(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$186(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$187(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$188(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$189(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$190(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$191(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$192(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$195(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$196(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$197(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$198(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$199(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$200(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$201(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$202(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$203(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$204(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$206(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$207(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$208(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$209(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$21(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$210(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$211(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$212(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$213(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$219(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$22(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$220(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$221(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$222(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$223(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$224(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$225(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$226(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$227(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$228(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$229(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$230(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$25(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$26(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$38(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$60(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$61(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$63(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$64(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$65(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$66(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$67(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$68(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$69(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$70(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$71(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$72(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$73(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$74(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$75(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$78(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$88(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$90(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$91(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
            case 123:
                accept$123(this, obj);
                break;
            case 124:
                accept$124(this, obj);
                break;
            case 125:
                accept$125(this, obj);
                break;
            case 126:
                accept$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                accept$127(this, obj);
                break;
            case 128:
                accept$128(this, obj);
                break;
            case 129:
                accept$129(this, obj);
                break;
            case 130:
                accept$130(this, obj);
                break;
            case 131:
                accept$131(this, obj);
                break;
            case 132:
                accept$132(this, obj);
                break;
            case 133:
                accept$133(this, obj);
                break;
            case 134:
                accept$134(this, obj);
                break;
            case 135:
                accept$135(this, obj);
                break;
            case 136:
                accept$136(this, obj);
                break;
            case 137:
                accept$137(this, obj);
                break;
            case 138:
                accept$138(this, obj);
                break;
            case 139:
                accept$139(this, obj);
                break;
            case 140:
                accept$140(this, obj);
                break;
            case 141:
                accept$141(this, obj);
                break;
            case 142:
                accept$142(this, obj);
                break;
            case 143:
                accept$143(this, obj);
                break;
            case 144:
                accept$144(this, obj);
                break;
            case 145:
                accept$145(this, obj);
                break;
            case 146:
                accept$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                accept$147(this, obj);
                break;
            case 148:
                accept$148(this, obj);
                break;
            case 149:
                accept$149(this, obj);
                break;
            case 150:
                accept$150(this, obj);
                break;
            case 151:
                accept$151(this, obj);
                break;
            case 152:
                accept$152(this, obj);
                break;
            case 153:
                accept$153(this, obj);
                break;
            case 154:
                accept$154(this, obj);
                break;
            case 155:
                accept$155(this, obj);
                break;
            case 156:
                accept$156(this, obj);
                break;
            case 157:
                accept$157(this, obj);
                break;
            case 158:
                accept$158(this, obj);
                break;
            case 159:
                accept$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                accept$160(this, obj);
                break;
            case 161:
                accept$161(this, obj);
                break;
            case 162:
                accept$162(this, obj);
                break;
            case 163:
                accept$163(this, obj);
                break;
            case 164:
                accept$164(this, obj);
                break;
            case 165:
                accept$165(this, obj);
                break;
            case 166:
                accept$166(this, obj);
                break;
            case 167:
                accept$167(this, obj);
                break;
            case 168:
                accept$168(this, obj);
                break;
            case 169:
                accept$169(this, obj);
                break;
            case 170:
                accept$170(this, obj);
                break;
            case 171:
                accept$171(this, obj);
                break;
            case 172:
                accept$172(this, obj);
                break;
            case 173:
                accept$173(this, obj);
                break;
            case 174:
                accept$174(this, obj);
                break;
            case 175:
                accept$175(this, obj);
                break;
            case 176:
                accept$176(this, obj);
                break;
            case 177:
                accept$177(this, obj);
                break;
            case 178:
                accept$178(this, obj);
                break;
            case 179:
                accept$179(this, obj);
                break;
            case 180:
                accept$180(this, obj);
                break;
            case 181:
                accept$181(this, obj);
                break;
            case 182:
                accept$182(this, obj);
                break;
            case 183:
                accept$183(this, obj);
                break;
            case 184:
                accept$184(this, obj);
                break;
            case 185:
                accept$185(this, obj);
                break;
            case 186:
                accept$186(this, obj);
                break;
            case 187:
                accept$187(this, obj);
                break;
            case 188:
                accept$188(this, obj);
                break;
            case 189:
                accept$189(this, obj);
                break;
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                accept$190(this, obj);
                break;
            case 191:
                accept$191(this, obj);
                break;
            case 192:
                accept$192(this, obj);
                break;
            case 193:
                accept$193(this, obj);
                break;
            case 194:
                accept$194(this, obj);
                break;
            case 195:
                accept$195(this, obj);
                break;
            case 196:
                accept$196(this, obj);
                break;
            case 197:
                accept$197(this, obj);
                break;
            case 198:
                accept$198(this, obj);
                break;
            case 199:
                accept$199(this, obj);
                break;
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                accept$200(this, obj);
                break;
            case 201:
                accept$201(this, obj);
                break;
            case 202:
                accept$202(this, obj);
                break;
            case 203:
                accept$203(this, obj);
                break;
            case 204:
                accept$204(this, obj);
                break;
            case 205:
                accept$205(this, obj);
                break;
            case 206:
                accept$206(this, obj);
                break;
            case 207:
                accept$207(this, obj);
                break;
            case 208:
                accept$208(this, obj);
                break;
            case 209:
                accept$209(this, obj);
                break;
            case 210:
                accept$210(this, obj);
                break;
            case 211:
                accept$211(this, obj);
                break;
            case 212:
                accept$212(this, obj);
                break;
            case 213:
                accept$213(this, obj);
                break;
            case 214:
                accept$214(this, obj);
                break;
            case 215:
                accept$215(this, obj);
                break;
            case 216:
                accept$216(this, obj);
                break;
            case 217:
                accept$217(this, obj);
                break;
            case 218:
                accept$218(this, obj);
                break;
            case 219:
                accept$219(this, obj);
                break;
            case 220:
                accept$220(this, obj);
                break;
            case 221:
                accept$221(this, obj);
                break;
            case 222:
                accept$222(this, obj);
                break;
            case 223:
                accept$223(this, obj);
                break;
            case 224:
                accept$224(this, obj);
                break;
            case 225:
                accept$225(this, obj);
                break;
            case 226:
                accept$226(this, obj);
                break;
            case 227:
                accept$227(this, obj);
                break;
            case 228:
                accept$228(this, obj);
                break;
            case 229:
                accept$229(this, obj);
                break;
            case 230:
                accept$230(this, obj);
                break;
            case 231:
                accept$231(this, obj);
                break;
            case 232:
                accept$232(this, obj);
                break;
            case 233:
                accept$233(this, obj);
                break;
            case 234:
                accept$234(this, obj);
                break;
            case 235:
                accept$235(this, obj);
                break;
        }
    }

    public static final void accept$231(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public static final void accept$232(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((Function1) aConsumerS106S0100000_19.l0).invoke(obj);
    }

    public AConsumerS106S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$104(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((TaskCompletionSource) aConsumerS106S0100000_19.l0).LIZJ(new Pair(Boolean.TRUE, null));
    }

    public static final void accept$193(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ((MultiAccountNoticeViewModel) aConsumerS106S0100000_19.l0).d = false;
    }

    public static final void accept$20(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((TextMessageWidget) aConsumerS106S0100000_19.l0).k.setVisibility(8);
    }

    public static final void accept$7(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((C789810Uro) aConsumerS106S0100000_19.l0).onEvent((C0UQW) obj);
    }

    public static final void accept$8(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((C789810Uro) aConsumerS106S0100000_19.l0).onMiniGameEvent((C0UQY) obj);
    }

    public static final void accept$9(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        ((C789810Uro) aConsumerS106S0100000_19.l0).onAppLifecycleEvent((AppLifecycleEvent) obj);
    }

    public AConsumerS106S0100000_19(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$133(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aConsumerS106S0100000_19.l0;
        c1231970i3U.getClass();
        FeedCacheLiveStatusHelper.LIZ.getClass();
        FeedCacheLiveStatusHelper.LJ = false;
        Disposable disposable = c1231970i3U.V;
        if (disposable != null) {
            disposable.dispose();
            c1231970i3U.V = null;
        }
    }

    public static final void accept$214(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        final C0W3I c0w3i = (C0W3I) aConsumerS106S0100000_19.l0;
        if (c0w3i.f) {
            final boolean z = c0w3i.d;
            C2397761Imx.LIZIZ.changeExifPermissionSettingTo(z).subscribe(new Observer<BaseResponse>() { // from class: X.0W3H
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    c0w3i.e.add(p0);
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (c0w3i.getContext() != null) {
                        DmtToast.makeNeutralToast(c0w3i.getContext(), R.string.__res_0x7f117d7e).show();
                    }
                    C0W3I c0w3i2 = c0w3i;
                    boolean zIsExifPermissionSwitchOn = C2397761Imx.LIZIZ.isExifPermissionSwitchOn();
                    ((CommonItemView) c0w3i2._$_findCachedViewById(R.id.l_w)).setChecked(zIsExifPermissionSwitchOn);
                    c0w3i2.d = zIsExifPermissionSwitchOn;
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseResponse p0) {
                    String str;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (z) {
                        str = "turn_on";
                    } else {
                        str = "turn_off";
                    }
                    eventMapBuilderNewBuilder.appendParam("action_type", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("read_location_status_auth", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment$switchExifPermissionSetting$1", "onNext", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                }
            });
        }
    }

    public static final void accept$218(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C0W3I c0w3i = (C0W3I) aConsumerS106S0100000_19.l0;
        boolean z = !c0w3i.g;
        ((CommonItemView) c0w3i._$_findCachedViewById(R.id.md5)).setChecked(z);
        c0w3i.g = z;
    }

    public static final void accept$30(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C823920WDr.LIZ("保存成功!");
        ((PassportDialog) ((ACListenerS32S0200000_19) aConsumerS106S0100000_19.l0).l0).activity.LLLFF();
    }

    public static final void accept$31(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C823920WDr.LIZ("保存失败!");
        ((PassportDialog) ((ACListenerS32S0200000_19) aConsumerS106S0100000_19.l0).l0).activity.LLLFF();
    }

    public static final void accept$32(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object it) {
        MaybeEmitter maybeEmitter = (MaybeEmitter) aConsumerS106S0100000_19.l0;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (maybeEmitter != null && !maybeEmitter.isDisposed()) {
            maybeEmitter.onSuccess(it);
        }
    }

    public static final void accept$33(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        Throwable it = (Throwable) obj;
        MaybeEmitter maybeEmitter = (MaybeEmitter) aConsumerS106S0100000_19.l0;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (maybeEmitter != null && !maybeEmitter.isDisposed()) {
            maybeEmitter.onError(it);
        }
    }

    public static final void accept$35(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aConsumerS106S0100000_19.l0;
        if (!accountManagerActivity.g.LJIIIZ()) {
            accountManagerActivity.g.setVisibility(8);
        }
        accountManagerActivity.dismissProgressDialog();
    }

    public static final void accept$129(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((User) aConsumerS106S0100000_19.l0).getUid(), String.valueOf(c787460Uo1.LIZ))) {
            User user = (User) aConsumerS106S0100000_19.l0;
            long j = user.roomId;
            long j2 = c787460Uo1.LIZIZ;
            if (j != j2) {
                user.roomId = j2;
            }
        }
    }

    public static final void accept$134(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        User author;
        C1231970i3U c1231970i3U = (C1231970i3U) aConsumerS106S0100000_19.l0;
        if (c1231970i3U.getCurrentAweme() != null && (author = c1231970i3U.getCurrentAweme().getAuthor()) != null) {
            RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
            String uid = author.getUid();
            if (!TextUtils.isEmpty(uid)) {
                roomStatusEvent.b = Long.parseLong(uid);
                roomStatusEvent.a = author.roomId;
                roomStatusEvent.d = !author.isLive();
                EventBusWrapper.post(roomStatusEvent);
            }
        }
    }

    public static final void accept$174(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        Bundle bundle = (Bundle) aConsumerS106S0100000_19.l0;
        if (!((Boolean) obj).booleanValue()) {
            Disposable disposable = C809930VjA.LIZ;
            if (disposable != null && !disposable.isDisposed()) {
                C809930VjA.LIZ.dispose();
                C809930VjA.LIZ = null;
            }
            C809930VjA.LIZLLL(bundle);
        }
    }

    public static final void accept$194(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        final MultiAccountNoticeResponse multiAccountNoticeResponse = (MultiAccountNoticeResponse) obj;
        MultiAccountNoticeViewModel multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) aConsumerS106S0100000_19.l0;
        multiAccountNoticeViewModel.d = false;
        if (multiAccountNoticeResponse != null) {
            C03WC.LIZ(Observable.create(new ObservableOnSubscribe() { // from class: X.02In
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Lazy lazy = MultiAccountNoticeKeva.LIZ;
                    String json = GsonUtil.toJson(multiAccountNoticeResponse);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).storeString("local_notice_data", json);
                }
            }).doOnError(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(439), 195)).subscribeOn(Schedulers.io()).subscribe(), multiAccountNoticeViewModel.c);
            multiAccountNoticeViewModel.Zk1(multiAccountNoticeResponse, false);
        }
    }

    public static final void accept$217(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        String str;
        boolean z = ((C0W3I) aConsumerS106S0100000_19.l0).g;
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        c2397761Imx.changeAlbumScanPermissionSettingTo(z);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2397761Imx.getAlbumScanPermissionEnable()) {
            str = "turn_on";
        } else {
            str = "turn_off";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_album_content_auth", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment", "switchScanPermissionSetting", "(Z)V", "0");
    }

    public static final void accept$132(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        Aweme item;
        C1231970i3U c1231970i3U = (C1231970i3U) aConsumerS106S0100000_19.l0;
        kotlin.Pair pair = (kotlin.Pair) obj;
        AbstractFeedAdapter abstractFeedAdapter = c1231970i3U.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() > 0 && (item = c1231970i3U.mAdapter.getItem(0)) != null && item.getAuthor() != null) {
            User author = item.getAuthor();
            UserLiveStatus userLiveStatus = (UserLiveStatus) pair.getFirst();
            if (TextUtils.equals(author.getUid(), String.valueOf(userLiveStatus.LIZLLL()))) {
                author.roomId = userLiveStatus.LIZJ();
                author.liveStatus = userLiveStatus.getLiveStatus();
                author.roomData = (String) pair.getSecond();
                IFeedViewHolder viewHolderByAwemeId = c1231970i3U.getViewHolderByAwemeId(item.getAid());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getFeedVM() != null) {
                    viewHolderByAwemeId.getFeedVM().Z.setValue(item);
                }
            }
        }
        FeedCacheLiveStatusHelper.LIZ.getClass();
        FeedCacheLiveStatusHelper.LJ = false;
        Disposable disposable = c1231970i3U.V;
        if (disposable != null) {
            disposable.dispose();
            c1231970i3U.V = null;
        }
    }

    public static final void accept$205(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        String uid;
        User author;
        User author2;
        User author3;
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        Aweme aweme = ((SchoolFlowCardHeaderView) aConsumerS106S0100000_19.l0).i;
        if (aweme != null && (author3 = aweme.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, String.valueOf(c787460Uo1.LIZ))) {
            Aweme aweme2 = ((SchoolFlowCardHeaderView) aConsumerS106S0100000_19.l0).i;
            if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                author2.roomId = c787460Uo1.LIZIZ;
            }
            Aweme aweme3 = ((SchoolFlowCardHeaderView) aConsumerS106S0100000_19.l0).i;
            if (aweme3 != null && (author = aweme3.getAuthor()) != null && !author.isLive()) {
                ((SchoolFlowCardHeaderView) aConsumerS106S0100000_19.l0).LIZ();
            }
        }
    }

    public static final void accept$215(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C0W3I c0w3i = (C0W3I) aConsumerS106S0100000_19.l0;
        c0w3i.f = NetworkUtils.isNetworkAvailable(c0w3i.getContext());
        C0W3I c0w3i2 = (C0W3I) aConsumerS106S0100000_19.l0;
        if (c0w3i2.f) {
            boolean z = !c0w3i2.d;
            ((CommonItemView) c0w3i2._$_findCachedViewById(R.id.l_w)).setChecked(z);
            c0w3i2.d = z;
        } else {
            if (c0w3i2.getContext() == null) {
                return;
            }
            DmtToast.makeNeutralToast(((C0W3I) aConsumerS106S0100000_19.l0).getContext(), R.string.__res_0x7f117d7e).show();
        }
    }

    public static final void accept$216(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        Context context;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "photo_location_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_photo_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLocationPermissionFragment$gotoSystemClickNext$1", "accept", "(Lkotlin/Unit;)V", "0");
        C0W3I c0w3i = (C0W3I) aConsumerS106S0100000_19.l0;
        String strLIZ = SystemAuthSettingExplainTextSettings.LIZ().LIZ();
        if (strLIZ == null) {
            strLIZ = "关闭后，将无法上传本地相册/存储中的照片或视频进行发布，也无法下载作品到你的本地相册/存储。";
        }
        if (c0w3i.getActivity() != null) {
            FragmentActivity activity = c0w3i.getActivity();
            if ((activity != null && activity.isFinishing()) || (context = c0w3i.getContext()) == null) {
                return;
            }
            C0W2K c0w2k = new C0W2K(context);
            String string = c0w3i.getString(R.string.__res_0x7f117b23);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0w2k.LIZIZ(string);
            String string2 = c0w3i.getString(R.string.__res_0x7f117efd);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0w2k.LIZLLL = string2;
            c0w2k.LIZJ = strLIZ;
            c0w2k.LJI = R.drawable.__res_0x7f08584d;
            c0w2k.LJFF = new ALambdaS903S0100000_19(c0w3i, 595);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
        }
    }

    public static final void accept$233(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((ViewOnAttachStateChangeListenerC868360XvD) aConsumerS106S0100000_19.l0).b.getAuthor().getUid(), String.valueOf(c787460Uo1.LIZ))) {
            ((ViewOnAttachStateChangeListenerC868360XvD) aConsumerS106S0100000_19.l0).b.getAuthor().roomId = c787460Uo1.LIZIZ;
            if (!((ViewOnAttachStateChangeListenerC868360XvD) aConsumerS106S0100000_19.l0).b.getAuthor().isLive()) {
                ((ViewOnAttachStateChangeListenerC868360XvD) aConsumerS106S0100000_19.l0).G2();
            }
        }
    }

    public static final void accept$234(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((AbstractViewOnAttachStateChangeListenerC872800Y5r) aConsumerS106S0100000_19.l0).G.getAuthor().getUid(), String.valueOf(c787460Uo1.LIZ))) {
            ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aConsumerS106S0100000_19.l0).G.getAuthor().roomId = c787460Uo1.LIZIZ;
            if (!((AbstractViewOnAttachStateChangeListenerC872800Y5r) aConsumerS106S0100000_19.l0).G.getAuthor().isLive()) {
                ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aConsumerS106S0100000_19.l0).m2();
            }
        }
    }

    public static final void accept$34(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aConsumerS106S0100000_19.l0;
        SocialSettingsQueryData socialSettingsQueryData = (SocialSettingsQueryData) obj;
        accountManagerActivity.dismissProgressDialog();
        if (!accountManagerActivity.g.LJIIIZ()) {
            String strLJJLIIIJLJLI = socialSettingsQueryData.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                accountManagerActivity.g.setVisibility(8);
                return;
            }
            try {
                if (!new JSONObject(strLJJLIIIJLJLI).optBoolean("hide_fans_count_sync_switch", true)) {
                    return;
                }
                accountManagerActivity.g.setVisibility(8);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.acc6.acc14", "lam27hisyswi5", "org/json/JSONException", ProfileManager.VERSION);
                accountManagerActivity.g.setVisibility(8);
            }
        }
    }

    public static final void accept$79(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        String string;
        Throwable th = (Throwable) obj;
        View view_$_findCachedViewById = ((UpSmsLoginFragment) aConsumerS106S0100000_19.l0)._$_findCachedViewById(R.id.kib);
        final UpSmsLoginFragment upSmsLoginFragment = (UpSmsLoginFragment) aConsumerS106S0100000_19.l0;
        TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0V1e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNegativeToast(upSmsLoginFragment.getContext(), R.string.__res_0x7f11b528).show();
                C0X1W.LIZ(upSmsLoginFragment.M);
            }
        });
        if (th instanceof NetworkException) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            UpSmsLoginFragment upSmsLoginFragment2 = (UpSmsLoginFragment) aConsumerS106S0100000_19.l0;
            c793650Uy0.LIZLLL("status", "fail");
            c793650Uy0.LIZ(((NetworkException) th).getErrorCode(), "error_code");
            Context context = upSmsLoginFragment2.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11b528);
            } else {
                string = null;
            }
            c793650Uy0.LIZLLL("fail_info", string);
            c793650Uy0.LIZLLL("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_verify_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment$tryToVerifyUpSms$4", "accept", "(Ljava/lang/Throwable;)V", "0");
        }
    }

    public static final void accept$235(AConsumerS106S0100000_19 aConsumerS106S0100000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ() != null && ((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ().getAuthor() != null) {
            if (c787460Uo1 != null) {
                if (TextUtils.equals(((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ().getAuthorUid(), String.valueOf(c787460Uo1.LIZ))) {
                    User author = ((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ().getAuthor();
                    Intrinsics.checkNotNull(author);
                    if (TextUtils.equals(author.getUid(), String.valueOf(c787460Uo1.LIZ))) {
                        User author2 = ((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ().getAuthor();
                        Intrinsics.checkNotNull(author2);
                        if (author2.roomId == c787460Uo1.LIZIZ) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (ViewOnTouchListenerC21603019Zp.LJIILIIL(((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ())) {
                return;
            }
            User author3 = ((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJ().getAuthor();
            Intrinsics.checkNotNull(author3);
            if (author3.isLive()) {
                return;
            }
            ((ViewOnTouchListenerC21603019Zp) aConsumerS106S0100000_19.l0).LJIIJJI();
        }
    }
}
