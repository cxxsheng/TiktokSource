package X;

import Y.AConsumerS132S0100000_45;
import Y.AObjectS136S0000000_45;
import android.app.Application;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import com.bytedance.ies.ugc.statisticlogger.config.LazyLoadLegoTask;
import com.bytedance.ies.ugc.statisticlogger.config.SetAppTrackTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.main_miniapp.ConfigLaunchRegister;
import com.ss.android.ugc.aweme.statistic.AppLogNetworkClient;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21676819lj {
    public static final BehaviorSubject<ConfigUpdateEvent> LIZ;
    public static final C21676919lk LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19lk] */
    static {
        BehaviorSubject<ConfigUpdateEvent> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LIZ = behaviorSubjectCreate;
        LIZIZ = new InterfaceC21652219hl() { // from class: X.19lk
            @Override // X.InterfaceC21652219hl
            public final void onConfigUpdate() {
                DeviceidManager.INSTANCE.publishDid$statisticlogger_release();
                ConfigLaunchRegister.ObserverProvider.LIZLLL().LIZIZ();
                C21676819lj.LIZ.onNext(ConfigUpdateEvent.Local);
            }

            @Override // X.InterfaceC21652219hl
            public final void onRemoteConfigUpdate(boolean z) {
                DeviceidManager.INSTANCE.publishDid$statisticlogger_release();
                ConfigLaunchRegister.ObserverProvider.LIZLLL().LIZIZ();
                C21676819lj.LIZ.onNext(ConfigUpdateEvent.Remote);
            }
        };
    }

    public static void LIZ(final C21677219ln configuration, C21674919lQ c21674919lQ, boolean z) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        AppLog.addAppCount();
        AppLog.setIsNotRequestSender(true);
        AppLog.setReleaseBuild(AppContextManager.INSTANCE.getReleaseBuild());
        C19826812b1 c19826812b1 = new AbstractC19826712b0() { // from class: X.12b1
        };
        c19826812b1.LIZ = false;
        AppLog.setAppContext(c19826812b1);
        AppLog.setUseGoogleAdId(false);
        NetworkClient.setDefault(new AppLogNetworkClient());
        AppLog.setLogEncryptConfig(new InterfaceC21651419hd() { // from class: X.19ll
            @Override // X.InterfaceC21651419hd
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21651419hd
            public final boolean LIZ() {
                configuration.LIZIZ();
                return true;
            }

            @Override // X.InterfaceC21651419hd
            public final boolean LIZJ() {
                return configuration.LIZ();
            }
        });
        AppLog.registerLogRequestCallback(new InterfaceC1756900vi9() { // from class: X.01gf
            @Override // X.InterfaceC1756900vi9
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1756900vi9
            public final void LJ() {
            }

            @Override // X.InterfaceC1756900vi9
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEventDiscard discardReason(");
                sb.append(i);
                sb.append(')');
                CrashlyticsWrapper.log(6, "AppLogLogRequestTrace", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1756900vi9
            public void onEventExpired(List<Long> list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEventExpired teaEventIndex(");
                sb.append(list);
                sb.append(')');
                CrashlyticsWrapper.log(6, "AppLogLogRequestTrace", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1756900vi9
            public final void LIZIZ(String str) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPackSizeOverflow packSizeMsg(");
                sb.append(str);
                sb.append(')');
                CrashlyticsWrapper.log(6, "AppLogLogRequestTrace", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "package_size_overflow");
                if (str == null) {
                    str = "";
                }
                jSONObject.put("packSizeMsg", str);
                TerminalMonitor.monitorStatusRate("aweme_applog_size_overflow", 1, jSONObject);
            }

            @Override // X.InterfaceC1756900vi9
            public final void LIZLLL(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLogDataStateChange data_source(");
                sb.append("terminate");
                sb.append(") session_id(");
                sb.append(str);
                sb.append(") eventIndex(");
                sb.append((String) null);
                sb.append(") is_success(");
                sb.append(false);
                sb.append(") error_message(");
                sb.append("");
                sb.append(')');
                CrashlyticsWrapper.log(6, "AppLogLogRequestTrace", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1756900vi9
            public final void LJFF(int i, String str, String str2, String str3) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEventSizeOverflow category(");
                sb.append(str);
                sb.append(") tag(");
                sb.append(str2);
                sb.append(") label(");
                sb.append(str3);
                sb.append(") extSize(");
                sb.append(i);
                sb.append(')');
                CrashlyticsWrapper.log(6, "AppLogLogRequestTrace", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "event_size_overflow");
                if (str == null) {
                    str = "";
                }
                jSONObject.put("mob_category", str);
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("tag", str2);
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put("label", str3);
                jSONObject.put("extSize", i);
                TerminalMonitor.monitorStatusRate("aweme_applog_size_overflow", 1, jSONObject);
            }
        });
        if (!z) {
            C1761190vp4.LIZIZ.LIZ();
        }
        c21674919lQ.LIZ();
        AppLog.setConfigUpdateListener(LIZIZ);
        LIZ.subscribe(new AConsumerS132S0100000_45((Object) new AObjectS136S0000000_45(5), 5));
        DeviceidManager.INSTANCE.publishDid$statisticlogger_release();
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(DeviceidManager.deviceInfoUpdateListener);
        AppLog.addSessionHook(C21684219mv.LIZJ);
        if (C457230Hpe.LIZIZ == null) {
            synchronized (C457230Hpe.class) {
                if (C457230Hpe.LIZIZ == null) {
                    C457230Hpe.LIZIZ = new C457230Hpe();
                }
            }
        }
        AppLog.setAliYunHanlder(C457230Hpe.LIZIZ);
        Application application = configuration.LIZ;
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new LazyLoadLegoTask(application));
        taskTransaction.addTask((LegoTask) new SetAppTrackTask());
        taskTransaction.commit();
    }
}
