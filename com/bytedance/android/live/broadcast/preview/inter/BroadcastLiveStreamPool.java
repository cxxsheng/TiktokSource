package com.bytedance.android.live.broadcast.preview.inter;

import X.C289910BHu;
import X.C637800OtD;
import X.C638960Ov5;
import X.C639030OvC;
import X.C639040OvD;
import X.InterfaceC1485280oe3;
import X.InterfaceC639050OvE;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BroadcastLiveStreamPool {
    public static String LJ;
    public static boolean LJI;
    public static final HashMap<String, InterfaceC639050OvE> LIZ = new HashMap<>();
    public static final PluginProperty<String> LIZIZ = new PluginProperty<>("live_preview_stream_info", "");
    public static final String LIZJ = "live_broadcast_sdk_params_store_count";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(18));
    public static final CompositeDisposable LJFF = new CompositeDisposable();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CreateState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CreateState[] $VALUES;
        public static final CreateState FINISH;
        public static final CreateState RUNNING;
        public static final CreateState START;

        public static EnumEntries<CreateState> getEntries() {
            return $ENTRIES;
        }

        public static CreateState[] values() {
            return (CreateState[]) $VALUES.clone();
        }

        static {
            CreateState createState = new CreateState("START", 0);
            START = createState;
            CreateState createState2 = new CreateState("RUNNING", 1);
            RUNNING = createState2;
            CreateState createState3 = new CreateState("FINISH", 2);
            FINISH = createState3;
            CreateState[] createStateArr = {createState, createState2, createState3};
            $VALUES = createStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(createStateArr);
        }

        public static CreateState valueOf(String str) {
            return (CreateState) Enum.valueOf(CreateState.class, str);
        }

        public CreateState(String str, int i) {
        }
    }

    public static InterfaceC639050OvE LIZIZ() {
        return LIZ.get("LIVE_NORMAL");
    }

    public static InterfaceC639050OvE LJ() {
        InterfaceC639050OvE interfaceC639050OvE = LIZ.get("LIVE_NORMAL");
        if (interfaceC639050OvE != null) {
            return interfaceC639050OvE;
        }
        " use liveStream before created.".toString();
        throw new IllegalArgumentException(" use liveStream before created.");
    }

    static {
        C637800OtD.LIZ = AFLambdaS369S0000000_15.get$arr$(23);
        C637800OtD.LIZIZ = AFLambdaS312S0000000_15.get$arr$(17);
    }

    public static void LJFF(String str) {
        Disposable disposableLJI;
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            LJI(str);
            ALogger.i("BroadcastLiveStreamPool", "req update sdkParam");
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (C639040OvD.LIZ.getValue().booleanValue()) {
            LJ = str;
        }
        InterfaceC639050OvE interfaceC639050OvELIZIZ = LIZIZ();
        if (interfaceC639050OvELIZIZ != null && (disposableLJI = interfaceC639050OvELIZIZ.LJI(new ALambdaS66S1000000_15(str, 0))) != null) {
            RxUtilKt.LIZIZ(disposableLJI, LJFF);
        }
    }

    public static void LIZLLL(BroadcastStreamDestroyReason from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJ = "";
        if (from == BroadcastStreamDestroyReason.EXIT_PREVIEW_PAGE || from == BroadcastStreamDestroyReason.EXIT_ROOM) {
            LJI = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseLiveStream from = ");
        sb.append(from);
        ALogger.i("BroadcastLiveStreamPool", StringBuilderCache.release(sb));
        HashMap<String, InterfaceC639050OvE> map = LIZ;
        InterfaceC639050OvE interfaceC639050OvE = map.get("LIVE_NORMAL");
        if (interfaceC639050OvE != null) {
            interfaceC639050OvE.destroy();
        }
        map.remove("LIVE_NORMAL");
        LJFF.clear();
    }

    public static void LJI(String str) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        PluginProperty<String> pluginProperty = LIZIZ;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, str);
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (C639030OvC.LIZ.getValue().booleanValue()) {
            Lazy lazy2 = LIZLLL;
            if (((Keva) lazy2.getValue()).getInt(LIZJ, 0) > 100) {
                ALogger.e("BroadcastLiveStreamPool", "clear sdkParam too much");
                ((Keva) lazy2.getValue()).clear();
            }
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("write sdkParam to id = ");
            sb.append(currentUserIdStr);
            ALogger.i("BroadcastLiveStreamPool", StringBuilderCache.release(sb));
            ((Keva) lazy2.getValue()).storeString(currentUserIdStr, str);
        }
    }

    public static void LIZ(C638960Ov5 c638960Ov5, String str, boolean z) {
        C638960Ov5 c638960Ov52;
        InterfaceC639050OvE interfaceC639050OvELJ = LJ();
        if (c638960Ov5 != null) {
            c638960Ov52 = new C638960Ov5(str, c638960Ov5.LIZIZ);
        } else {
            c638960Ov52 = new C638960Ov5(str, null);
        }
        interfaceC639050OvELJ.LJII(c638960Ov52, z);
    }

    public static CreateState LIZJ(String from, C638960Ov5 c638960Ov5, Context context, boolean z) {
        String str;
        String strLIZ;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC639050OvE liveStreamController;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLiveStream in ");
        sb.append(from);
        ALogger.i("BroadcastLiveStreamPool", StringBuilderCache.release(sb));
        if (c638960Ov5 != null) {
            str = c638960Ov5.LIZ;
        } else {
            str = null;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            LJI(str);
            ALogger.i("BroadcastLiveStreamPool", "liveStream update sdkParam");
        }
        HashMap<String, InterfaceC639050OvE> map = LIZ;
        if (map.get("LIVE_NORMAL") == null && (liveStreamController = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getLiveStreamController(context)) != null) {
            map.put("LIVE_NORMAL", liveStreamController);
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (C639040OvD.LIZ.getValue().booleanValue()) {
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                ALogger.i("BroadcastLiveStreamPool", "sdkParam is ready.");
                LIZ(c638960Ov5, str, z);
            } else if (IsNotNullOrEmptyKt.isNotNullOrEmpty(LJ)) {
                ALogger.i("BroadcastLiveStreamPool", "sdkParam is ready req.");
                LIZ(c638960Ov5, LJ, z);
                LJ = "";
            } else {
                ALogger.i("BroadcastLiveStreamPool", "sdkParam is not ready.");
                return CreateState.START;
            }
        } else {
            if (C639030OvC.LIZ.getValue().booleanValue()) {
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get local sdkParam uid = ");
                sb2.append(currentUserIdStr);
                ALogger.i("BroadcastLiveStreamPool", StringBuilderCache.release(sb2));
                strLIZ = ((Keva) LIZLLL.getValue()).getString(currentUserIdStr, "");
            } else {
                strLIZ = LIZIZ.LIZ();
            }
            if (strLIZ == null || strLIZ.length() == 0) {
                ALogger.e("BroadcastLiveStreamPool", "sdkParam is null.");
                Object value = NewStartLiveFragmentConfig.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (((Number) value).intValue() != 2 && ((strLIZ = new SSettingKey<String>() { // from class: X.0OmM
                }.getValue()) == null || strLIZ.length() == 0)) {
                    strLIZ = (String) NewStartLiveFragmentConfig.LIZJ.getValue();
                }
            }
            LIZ(c638960Ov5, strLIZ, z);
        }
        return CreateState.FINISH;
    }
}
