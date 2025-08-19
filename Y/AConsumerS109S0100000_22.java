package Y;

import X.C075U;
import X.C0BZY;
import X.C0G0D;
import X.C1430760nE7;
import X.C1485580oeX;
import X.C1557705wa;
import X.C1593070rRu;
import X.C1604850rku;
import X.C883730Yeu;
import X.C907990Zcw;
import X.C919500ZvV;
import X.C921390ZyY;
import X.C921580Zyr;
import X.C926300a6T;
import X.C926310a6U;
import X.C926320a6V;
import X.C926430a6g;
import X.C930890aDs;
import X.C944410aZg;
import X.InterfaceC937930aPE;
import X.InterfaceC940090aSi;
import X.RunnableC941190aUU;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.core.utils.LiveRoomMemoryCacheOptUtils;
import com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewEvent;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.LandscapeZDanmakuWidget;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.config.LivePerformanceStrategyConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.ErrorBackendGeneratedData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AConsumerS109S0100000_22 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$1(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$101(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$102(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$103(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$104(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$110(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$111(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$113(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$114(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$115(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$117(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$118(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$119(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$120(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$121(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$122(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$123(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$124(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$126(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$127(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$128(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$129(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$130(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$131(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$132(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$133(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$134(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$135(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$136(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$137(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$138(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$139(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$140(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$141(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$142(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$143(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$144(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$145(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$146(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$147(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$148(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$149(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$150(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$151(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$152(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$153(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$154(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$155(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$156(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$157(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$158(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$159(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$160(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$161(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$162(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$163(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$164(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$165(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$166(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$167(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$168(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$169(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$170(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$171(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$172(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$173(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$174(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$175(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$176(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$177(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$178(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$179(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$180(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$181(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$182(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$183(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$184(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$185(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$186(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$187(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$188(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$189(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$190(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$191(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$192(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$193(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$194(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$195(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$196(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$197(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$198(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$199(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$20(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$200(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$201(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$202(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$203(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$204(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$205(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$206(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$207(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$208(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$209(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$21(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$210(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$211(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$212(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$213(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$214(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$215(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$216(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$217(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$218(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$219(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$22(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$220(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$221(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$222(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$223(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$224(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$225(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$226(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$228(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$229(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$230(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$231(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$232(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$233(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$234(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$236(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$237(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$238(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$239(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$240(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$241(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$242(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$243(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$244(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$245(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$246(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$247(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$248(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$249(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$25(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$250(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$251(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$252(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$253(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$254(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$255(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$256(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$257(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$258(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$26(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$31(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$34(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final void accept$6(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        TTLiveSettingUtil.lambda$updateSettingsV2$1((Context) aConsumerS109S0100000_22.l0, (JsonObject) obj);
    }

    public static final /* synthetic */ void accept$60(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$61(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$63(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$64(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$65(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$66(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$70(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$71(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$72(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$73(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$74(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$75(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$78(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$79(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$88(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$90(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$91(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
            case 236:
                accept$236(this, obj);
                break;
            case 237:
                accept$237(this, obj);
                break;
            case 238:
                accept$238(this, obj);
                break;
            case 239:
                accept$239(this, obj);
                break;
            case ReportExperiment.MASK_REPORT /* 240 */:
                accept$240(this, obj);
                break;
            case 241:
                accept$241(this, obj);
                break;
            case 242:
                accept$242(this, obj);
                break;
            case 243:
                accept$243(this, obj);
                break;
            case 244:
                accept$244(this, obj);
                break;
            case 245:
                accept$245(this, obj);
                break;
            case 246:
                accept$246(this, obj);
                break;
            case 247:
                accept$247(this, obj);
                break;
            case 248:
                accept$248(this, obj);
                break;
            case 249:
                accept$249(this, obj);
                break;
            case 250:
                accept$250(this, obj);
                break;
            case 251:
                accept$251(this, obj);
                break;
            case 252:
                accept$252(this, obj);
                break;
            case 253:
                accept$253(this, obj);
                break;
            case 254:
                accept$254(this, obj);
                break;
            case 255:
                accept$255(this, obj);
                break;
            case 256:
                accept$256(this, obj);
                break;
            case 257:
                accept$257(this, obj);
                break;
            case 258:
                accept$258(this, obj);
                break;
            case 259:
                accept$259(this, obj);
                break;
            case 260:
                accept$260(this, obj);
                break;
            case 261:
                accept$261(this, obj);
                break;
            case 262:
                accept$262(this, obj);
                break;
            case 263:
                accept$263(this, obj);
                break;
            case 264:
                accept$264(this, obj);
                break;
            case 265:
                accept$265(this, obj);
                break;
            case 266:
                accept$266(this, obj);
                break;
            case 267:
                accept$267(this, obj);
                break;
            case 268:
                accept$268(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((ObservableEmitter) aConsumerS109S0100000_22.l0).onNext(obj);
    }

    public static final void accept$10(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final void accept$259(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final void accept$260(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final void accept$264(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public static final void accept$9(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((Function1) aConsumerS109S0100000_22.l0).invoke(obj);
    }

    public AConsumerS109S0100000_22(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$109(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        InterfaceC940090aSi interfaceC940090aSi = (InterfaceC940090aSi) aConsumerS109S0100000_22.l0;
        if (interfaceC940090aSi != null) {
            interfaceC940090aSi.invoke(obj);
        }
    }

    public static final void accept$116(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((C921580Zyr) aConsumerS109S0100000_22.l0).LIZJ = (Disposable) obj;
    }

    public static final void accept$263(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((C926430a6g) aConsumerS109S0100000_22.l0).k = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$38(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C0BZY.LIZIZ(null, 3).LIZ((Context) aConsumerS109S0100000_22.l0, (Throwable) obj);
    }

    public static final void accept$68(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((C926300a6T) aConsumerS109S0100000_22.l0).onEvent((C926310a6U) obj);
    }

    public static final void accept$69(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((C926300a6T) aConsumerS109S0100000_22.l0).onGlobalLoginEvent((C926320a6V) obj);
    }

    public AConsumerS109S0100000_22(Context context, int i) {
        this.$t = i;
        switch (i) {
            case 6:
            case 7:
                this.l0 = context;
                break;
            default:
                this.l0 = context;
                break;
        }
    }

    public static final void accept$108(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C944410aZg event = (C944410aZg) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((LandscapeZDanmakuWidget) aConsumerS109S0100000_22.l0).onLotterySettingChangeEvent(event.LIZ);
    }

    public static final void accept$261(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C907990Zcw c907990Zcw = (C907990Zcw) aConsumerS109S0100000_22.l0;
        c907990Zcw.getClass();
        if (obj instanceof LiveEvent) {
            c907990Zcw.onEvent((LiveEvent) obj);
        }
    }

    public static final void accept$7(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        ((InterfaceC937930aPE) Annie.LJIIIZ(InterfaceC937930aPE.class, "webcast")).LJJJJLL((Context) aConsumerS109S0100000_22.l0, (String) obj);
    }

    public AConsumerS109S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$112(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        LivePerformanceStrategyConfig livePerformanceStrategyConfig = (LivePerformanceStrategyConfig) obj;
        if (livePerformanceStrategyConfig.getEnable()) {
            ((LivePerformanceManager) aConsumerS109S0100000_22.l0).mPerformanceStrategyManager.setLivePerformanceStrategyConfig(livePerformanceStrategyConfig);
        }
        Disposable disposable = ((LivePerformanceManager) aConsumerS109S0100000_22.l0).configObservable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((LivePerformanceManager) aConsumerS109S0100000_22.l0).shouldReadConfig = false;
    }

    public static final void accept$227(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        RunnableC941190aUU runnableC941190aUU = (RunnableC941190aUU) aConsumerS109S0100000_22.l0;
        runnableC941190aUU.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh net:");
        sb.append(Log.getStackTraceString((Throwable) obj));
        CrashlyticsWrapper.log("LiveStateManager", StringBuilderCache.release(sb));
        runnableC941190aUU.a = false;
        runnableC941190aUU.g.LJIIIZ();
    }

    public static final void accept$265(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C1593070rRu c1593070rRu = (C1593070rRu) aConsumerS109S0100000_22.l0;
        ProfilePreviewEvent profilePreviewEvent = (ProfilePreviewEvent) obj;
        c1593070rRu.getClass();
        if (profilePreviewEvent.LIZIZ instanceof C1604850rku) {
            ProfilePreviewEvent.EventType eventType = profilePreviewEvent.LIZ;
            if (eventType == ProfilePreviewEvent.EventType.EnterStart) {
                c1593070rRu.containerView.setVisibility(4);
            } else {
                if (eventType != ProfilePreviewEvent.EventType.ExitStart) {
                    return;
                }
                c1593070rRu.containerView.setVisibility(0);
            }
        }
    }

    public static final void accept$266(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        Handler handler = (Handler) aConsumerS109S0100000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failure: ");
        sb.append(((Throwable) obj).toString());
        ALogger.i("enter_backend", StringBuilderCache.release(sb));
        Message messageObtainMessage = handler.obtainMessage(43);
        messageObtainMessage.obj = new ErrorBackendGeneratedData();
        handler.sendMessage(messageObtainMessage);
    }

    public static final void accept$267(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        Function2 function2 = (Function2) aConsumerS109S0100000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failure: ");
        sb.append(((Throwable) obj).toString());
        ALogger.i("enter_backend", StringBuilderCache.release(sb));
        if (function2 != null) {
            function2.invoke(null, -1);
        }
    }

    public static final void accept$268(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        Function2 function2 = (Function2) aConsumerS109S0100000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failure: ");
        sb.append(((Throwable) obj).toString());
        ALogger.i("enter_backend", StringBuilderCache.release(sb));
        if (function2 != null) {
            BackendData backendData = new BackendData();
            backendData.isApiAllFailure = true;
            function2.invoke(backendData, -1);
        }
    }

    public static final void accept$46(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        String xTtLogId;
        BaseRoomFetcher baseRoomFetcher = (BaseRoomFetcher) aConsumerS109S0100000_22.l0;
        Throwable th = (Throwable) obj;
        if (baseRoomFetcher.mFetching) {
            if (th instanceof CustomApiServerException) {
                xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            } else {
                xTtLogId = "";
            }
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                baseRoomFetcher.onFetchFailed(apiServerException.getErrorCode(), apiServerException.getErrorMsg(), xTtLogId);
            } else {
                baseRoomFetcher.onFetchFailed(0, th.toString(), xTtLogId);
            }
        }
    }

    public static final void accept$67(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C926300a6T c926300a6T = (C926300a6T) aConsumerS109S0100000_22.l0;
        C1485580oeX c1485580oeX = (C1485580oeX) obj;
        c926300a6T.getClass();
        if (c1485580oeX != null && c1485580oeX.LIZ == IBaseUser.Status.Login) {
            if (!c926300a6T.i && C1557705wa.LIZ.getValue().booleanValue()) {
                return;
            }
            c926300a6T.Ig();
        }
    }

    public static final void accept$125(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        Long lValueOf;
        String str;
        Map map = (Map) obj;
        String uid = ((User) aConsumerS109S0100000_22.l0).getUid();
        if (uid != null) {
            lValueOf = Long.valueOf(Long.parseLong(uid));
        } else {
            lValueOf = null;
        }
        Long l = (Long) map.get(Long.valueOf(C0G0D.LJII(lValueOf)));
        if (l != null) {
            User user = (User) aConsumerS109S0100000_22.l0;
            long jLongValue = l.longValue();
            C930890aDs.LJIILL(String.valueOf(jLongValue), user.getUid());
            String uid2 = user.getUid();
            if (jLongValue > 0) {
                str = "live_on";
            } else {
                str = "live_finish";
            }
            C930890aDs.LJIILJJIL(jLongValue, uid2, str);
        }
    }

    public static final void accept$235(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        Long lValueOf;
        String str;
        Map map = (Map) obj;
        String uid = ((User) aConsumerS109S0100000_22.l0).getUid();
        if (uid != null) {
            lValueOf = Long.valueOf(Long.parseLong(uid));
        } else {
            lValueOf = null;
        }
        Long l = (Long) map.get(Long.valueOf(C0G0D.LJII(lValueOf)));
        if (l != null) {
            User user = (User) aConsumerS109S0100000_22.l0;
            long jLongValue = l.longValue();
            C930890aDs.LJIILL(String.valueOf(jLongValue), user.getUid());
            String uid2 = user.getUid();
            if (jLongValue > 0) {
                str = "live_on";
            } else {
                str = "live_finish";
            }
            C930890aDs.LJIILJJIL(jLongValue, uid2, str);
        }
    }

    public static final void accept$262(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        C926430a6g c926430a6g = (C926430a6g) aConsumerS109S0100000_22.l0;
        LiveStateResponse liveStateResponse = (LiveStateResponse) obj;
        c926430a6g.k = false;
        if (liveStateResponse != null && liveStateResponse.LJJLIIIJLJLI() != null && c926430a6g.i != null) {
            Long l = liveStateResponse.LJJLIIIJLJLI().get(Long.valueOf(UserIdCompat.CC.toAwemeUserId(c926430a6g.i.getOwnerUserIdString())));
            if (l != null && l.longValue() == c926430a6g.i.getId()) {
                c926430a6g.j = true;
                return;
            }
            c926430a6g.j = false;
            c926430a6g.l.stop();
            c926430a6g.f2714m.setVisibility(8);
            C883730Yeu c883730Yeu = c926430a6g.x;
            if (c883730Yeu == null) {
                return;
            }
            c883730Yeu.LIZIZ();
        }
    }

    public static final void accept$45(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        BaseRoomFetcher baseRoomFetcher = (BaseRoomFetcher) aConsumerS109S0100000_22.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (baseRoomFetcher.mFetching) {
            if (c1430760nE7 == null) {
                baseRoomFetcher.onFetchFailed(0, "invalid room data _ response is null", "");
                return;
            }
            if (!LiveRoomMemoryCacheOptUtils.LIZ()) {
                C075U c075uLIZ = C075U.LIZ();
                Object obj2 = c1430760nE7.data;
                String str = c1430760nE7.logId;
                c075uLIZ.getClass();
                if (obj2 != null && !TextUtils.isEmpty(str)) {
                    c075uLIZ.LIZ.put(obj2, str);
                }
            }
            IRoom iRoom = (IRoom) c1430760nE7.data;
            if (iRoom != null) {
                iRoom.setEnterLogId(c1430760nE7.logId);
            }
            IRoom iRoom2 = (IRoom) c1430760nE7.data;
            baseRoomFetcher.LIZJ = iRoom2;
            baseRoomFetcher.mFetching = false;
            baseRoomFetcher.isVSEndType = false;
            baseRoomFetcher.LIZIZ.LIZ(iRoom2);
        }
    }

    public static final void accept$47(AConsumerS109S0100000_22 aConsumerS109S0100000_22, Object obj) {
        MiddlewareRoomContext middlewareRoomContextMm1 = MiddlewareRoomContext.Mm1(((C921390ZyY) aConsumerS109S0100000_22.l0).b.c);
        String strRelease = "";
        if (middlewareRoomContextMm1 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(middlewareRoomContextMm1.hashCode());
            sb.append("");
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("room_id = ");
        sb2.append(((C921390ZyY) aConsumerS109S0100000_22.l0).b.c);
        sb2.append(" dataContext = ");
        sb2.append(strRelease);
        ALogger.i("EnterRoomController", StringBuilderCache.release(sb2));
        if (middlewareRoomContextMm1 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("room_id = ");
            sb3.append(((C921390ZyY) aConsumerS109S0100000_22.l0).b.c);
            sb3.append(" dataContext = ");
            sb3.append(middlewareRoomContextMm1.hashCode());
            ALogger.i("EnterRoomController", StringBuilderCache.release(sb3));
            middlewareRoomContextMm1.j50().setValue(obj);
            middlewareRoomContextMm1.f6249X.onNext(obj);
            return;
        }
        Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
        MutableLiveData<BackendGeneratedData> mutableLiveData = C919500ZvV.LIZ().LIZLLL;
        if (mutableLiveData == null) {
            return;
        }
        mutableLiveData.setValue(obj);
    }
}
