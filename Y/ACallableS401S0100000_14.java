package Y;

import X.C01ZB;
import X.C0N6W;
import X.C0N6X;
import X.C1532150pre;
import X.C5643021u;
import X.C585220Mqb;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.shop.prefetch.ECWindowPreCreate4LynxCard;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.prefetch.ECWindowPreCreate4AnnieX;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowTabModelBffModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.BackRefreshRecorder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ACallableS401S0100000_14 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$15(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        return ((Function0) aCallableS401S0100000_14.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        ((Runnable) aCallableS401S0100000_14.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        ((Runnable) aCallableS401S0100000_14.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        ((Runnable) aCallableS401S0100000_14.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
        if (iWebPreCreateService != null) {
            iWebPreCreateService.submitPreCreateWebView((Context) aCallableS401S0100000_14.l0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        C5643021u.LIZIZ(new ALambdaS845S0100000_14((Long) aCallableS401S0100000_14.l0, 19));
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        Object objCreateFailure;
        Keva keva;
        Keva keva2 = C0N6X.LIZ;
        FollowTabModelBffModel followTabModelBffModel = (FollowTabModelBffModel) aCallableS401S0100000_14.l0;
        try {
            if ((followTabModelBffModel.getFeed() != null || followTabModelBffModel.getSkylightCard() != null) && (keva = C0N6X.LIZ) != null) {
                keva.storeString("cache_data", ECHybridGsonUtilKt.toJSONString(followTabModelBffModel));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.dat.MallFollowCacheData$setStorage$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$12(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        String json;
        Keva keva;
        try {
            json = new Gson().toJson((BackRefreshRecorder.BackRefreshRecordModel) aCallableS401S0100000_14.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.wholepage.ut.BackRefreshRecorder$recordFinish$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (json == null) {
            json = "";
        }
        if (json.length() > 0 && (keva = (Keva) BackRefreshRecorder.LIZ.getValue()) != null) {
            keva.storeString("mall_back_refresh_record_data", json);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        GeckoClientManager geckoClientManager = GeckoClientManager.INSTANCE;
        C1532150pre c1532150pre = C1532150pre.LJ;
        GeckoClient geckoClientFromRegister = geckoClientManager.getGeckoClientFromRegister(c1532150pre.LIZ());
        if (geckoClientFromRegister == null) {
            return null;
        }
        geckoClientFromRegister.checkUpdateMulti((String) null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(c1532150pre.LIZ(), CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel("live_local_life_shelf_components")))), (OptionCheckUpdateParams) aCallableS401S0100000_14.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        Context applicationContext;
        Runnable runnable = (Runnable) aCallableS401S0100000_14.l0;
        if (ECSdk.INSTANCE.isInitialized() && (applicationContext = ECAppInfoService.INSTANCE.getApplicationContext()) != null && ToolUtils.isMainProcess(applicationContext)) {
            runnable.run();
        }
        return 1;
    }

    public static final Object call$6(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        int iIntValue;
        C585220Mqb c585220Mqb = (C585220Mqb) aCallableS401S0100000_14.l0;
        Runtime.getRuntime().totalMemory();
        c585220Mqb.getClass();
        C585220Mqb c585220Mqb2 = (C585220Mqb) aCallableS401S0100000_14.l0;
        String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
        Intrinsics.checkNotNullExpressionValue(runtimeStat, "getRuntimeStat(...)");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(runtimeStat);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        c585220Mqb2.LIZJ = iIntValue;
        ((C585220Mqb) aCallableS401S0100000_14.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        if (ECLynxAnnieXService.LIZLLL()) {
            ECWindowActivity eCWindowActivity = (ECWindowActivity) aCallableS401S0100000_14.l0;
            new ECWindowPreCreate4AnnieX(eCWindowActivity, eCWindowActivity.Y3()).run();
        } else {
            ECWindowActivity eCWindowActivity2 = (ECWindowActivity) aCallableS401S0100000_14.l0;
            new ECWindowPreCreate4LynxCard(eCWindowActivity2, eCWindowActivity2.Y3()).run();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(LiveLifeSaaSUtil.LIZIZ());
        if (geckoClientFromRegister == null) {
            return null;
        }
        geckoClientFromRegister.checkUpdateMulti((String) null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LiveLifeSaaSUtil.LIZIZ(), CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel("live_local_life_shelf_components")))), (OptionCheckUpdateParams) aCallableS401S0100000_14.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    public static final Object call$9(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        String string;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Keva keva = C0N6X.LIZ;
            if (keva != null && (string = keva.getString("cache_data", "")) != null && string.length() != 0) {
                objectRef.element = GsonUtil.fromJson(string, FollowTabModelBffModel.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.dat.MallFollowCacheData$getStorageModel$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
        final C0N6W c0n6w = (C0N6W) aCallableS401S0100000_14.l0;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0N6V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c0n6w.LIZ(objectRef.element);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        if (Intrinsics.areEqual(((SuperMallFragment) aCallableS401S0100000_14.l0).K.getValue(), Boolean.TRUE) && C01ZB.LJ) {
            ((SuperMallFragment) aCallableS401S0100000_14.l0).getClass();
            LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (companion.isLocationEnabled()) {
                SimpleLocationHelper instance = companion.getINSTANCE();
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-mall_request_location");
                tokenCertWith.auth("pvwc");
                instance.tryToLocate(tokenCertWith, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS401S0100000_14 aCallableS401S0100000_14) {
        Object objCreateFailure;
        int realItemCount;
        C585220Mqb c585220Mqb = (C585220Mqb) aCallableS401S0100000_14.l0;
        try {
            if (Build.VERSION.SDK_INT > 23) {
                long j = Runtime.getRuntime().totalMemory();
                long jMaxMemory = Runtime.getRuntime().maxMemory();
                double d = j / jMaxMemory;
                ECHybridListEngine eCHybridListEngine = c585220Mqb.LIZ;
                int iIntValue = 0;
                if (eCHybridListEngine != null) {
                    realItemCount = eCHybridListEngine.getRealItemCount();
                } else {
                    realItemCount = 0;
                }
                String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
                Intrinsics.checkNotNullExpressionValue(runtimeStat, "getRuntimeStat(...)");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(runtimeStat);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("used_memory", Long.valueOf(j));
                jSONObject.putOpt("max_memory", Long.valueOf(jMaxMemory));
                jSONObject.putOpt("used_percent", Double.valueOf(d));
                jSONObject.putOpt("item_count", Integer.valueOf(realItemCount));
                jSONObject.putOpt("gc_count", Integer.valueOf(iIntValue - c585220Mqb.LIZJ));
                jSONObject.putOpt("page_name", c585220Mqb.LIZIZ);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_memory_monitor", jSONObject, "com.bytedance.android.shopping.mall.feed.help.ECMallMemoryHelp", "com.bytedance.android.shopping.mall.feed.help.ECMallMemoryHelp$startCheckAndReport$1", "call-xLWZpok", "()Lkotlin/Result;", "0");
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.ECMallMemoryHelp$startCheckAndReport$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public ACallableS401S0100000_14(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS401S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
