package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.settings.PublishSettingsInjectAutoPrepareDelayExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747940TFl {
    public static final C319470CXm LIZ = new C319470CXm(null);
    public static final Map<PublishSettingName, C319470CXm> LIZIZ;
    public static final AtomicBoolean LIZJ;

    static {
        Map<PublishSettingName, C319470CXm> mapSynchronizedMap = Collections.synchronizedMap(new EnumMap(PublishSettingName.class));
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZIZ = mapSynchronizedMap;
        LIZJ = new AtomicBoolean(false);
    }

    public static void LIZIZ() {
        try {
            if (((Number) PublishSettingsInjectAutoPrepareDelayExperiment.LIZ.getValue()).longValue() > 0 && LIZJ.compareAndSet(false, true)) {
                ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.025O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0TDu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                for (PublishSettingName publishSettingName : PublishSettingName.values()) {
                                    Map<PublishSettingName, C319470CXm> map = C747940TFl.LIZIZ;
                                    C319470CXm c319470CXmLIZ = C747940TFl.LIZ(publishSettingName);
                                    if (c319470CXmLIZ == null) {
                                        c319470CXmLIZ = C747940TFl.LIZ;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("prepareAsync: ");
                                    sb.append(publishSettingName.getUniqueName());
                                    sb.append(" is prepared, fansCountLimit=");
                                    sb.append(c319470CXmLIZ.LIZ());
                                    ToolsLogUtil.i(C0GHI.LIZIZ, "PublishSettingCommonConfigManager", StringBuilderCache.release(sb));
                                    map.put(publishSettingName, c319470CXmLIZ);
                                }
                            }
                        }, ((Number) PublishSettingsInjectAutoPrepareDelayExperiment.LIZ.getValue()).longValue(), TimeUnit.SECONDS);
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.set6.set1.pub26", "pre2as", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static C319470CXm LIZ(PublishSettingName publishSettingName) {
        String string;
        Object obj = null;
        try {
            if (C238000pD.LIZ) {
                String name = publishSettingName.getUniqueName();
                Intrinsics.checkNotNullParameter(name, "name");
                string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("publish_setting_preload_repo", 0).getString(name, null);
            } else {
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(O.C("awe_publish_", publishSettingName.getUniqueName(), "_config"));
                if (valueByKey instanceof String) {
                    string = (String) valueByKey;
                } else {
                    string = null;
                }
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            ToolsLogUtil.i(C0GHI.LIZIZ, "PublishSettingCommonConfigManager", O.C("getConfigFromAB: abValue=", string));
            return (C319470CXm) GsonUtil.fromJson(string, C319470CXm.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.set6.set1.pub26", "gconfab", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C319470CXm) obj;
        }
    }
}
