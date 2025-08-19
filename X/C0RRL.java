package X;

import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.preference.StickerPreferencesRecordAdapter;
import com.ss.android.ugc.effectmanager.FetchModelType;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS2S0301100_9;
import kotlin.jvm.internal.ALambdaS33S0102000_29;
import kotlin.jvm.internal.ALambdaS3S0201100_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RRL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRL {
    public static final C0R3E LIZLLL() {
        C841800WtT c841800WtT = new C841800WtT(new C02LY());
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return (C0R3E) c841800WtT.LIZ(applicationLIZIZ, StickerPreferencesRecordAdapter.class);
    }

    public static final RecordStickerLogicComponent LIZIZ(ObjectContainer diContainer, String str, ArrayList arrayList, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new RecordStickerLogicComponent(diContainer, str, arrayList, new ALambdaS489S0200000_16(function1, (Function1<? super C0RPX, Unit>) diContainer, (ObjectContainer) 277));
    }

    public static final C0G87 LIZ(ObjectContainer objectContainer, AppCompatActivity activity, C0G77 configure, InterfaceC1357870lKY musicFetcher, C0GDR effectPlatform, List<? extends EffectCategoryModel> defaultCategories) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        C0G87 c0g87LJIILLIIL = C2268221DjV.LIZ().LJLIIIL().LJIILLIIL(objectContainer, activity, configure, musicFetcher, effectPlatform, defaultCategories);
        C0RRS c0rrs = new C0RRS() { // from class: X.0leu
            public static JSONObject LIZLLL(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("tag", "ttlive_sdk");
                    if (jSONObject != null) {
                        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                        return jSONObject2;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.do.log8", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return jSONObject2;
            }

            @Override // X.InterfaceC1358270lLC
            public final void LIZIZ(int i, int i2, C701120RVj c701120RVj) {
                C701120RVj key = c701120RVj;
                Intrinsics.checkNotNullParameter(key, "key");
                CreativeMonitorExperiment.LJII("tp_effect_begin_download_context_info", new ALambdaS33S0102000_29(key, i, i2, 1));
            }

            @Override // X.InterfaceC1358270lLC
            public final void LIZ(Long l, Object obj, Object obj2) throws JSONException {
                long j;
                long jLongValue;
                String strJoinToString$default;
                String strJoinToString$default2;
                C701120RVj key = (C701120RVj) obj;
                C1357880lKZ c1357880lKZ = (C1357880lKZ) obj2;
                String str = "";
                Intrinsics.checkNotNullParameter(key, "key");
                Effect effect = key.LIZ;
                if (c1357880lKZ != null) {
                    long j2 = c1357880lKZ.LIZJ;
                    if (j2 != 0) {
                        DownloadEffectLogger.LIZIZ(effect, j2);
                    }
                }
                if (NetworkUtils.isNetworkAvailable(C2268221DjV.LIZIZ())) {
                    boolean zLJIIL = C0RQX.LJIIL(effect);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", String.valueOf(zLJIIL ? 1 : 0));
                        jSONObject.put("url", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(effect.getFileUrl()));
                        jSONObject.put("zip_model", FetchModelType.ORIGIN.getValue());
                        jSONObject.put("duration", String.valueOf(l));
                        List<String> tags = effect.getTags();
                        if (tags == null || (strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tags, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                            strJoinToString$default2 = "";
                        }
                        jSONObject.put("tags", strJoinToString$default2);
                        TerminalMonitor.monitorStatusRate("sticker_download_error_rate", 0, jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.do.log8", "odowsu", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sticker_download_error_rate tags is ");
                    List<String> tags2 = effect.getTags();
                    if (tags2 != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(tags2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                        str = strJoinToString$default;
                    }
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", l);
                        boolean z = true;
                        if (!zLJIIL) {
                            z = false;
                        }
                        jSONObject2.put("isAr", z);
                        TerminalMonitor.monitorDuration("type_av_sticker_download_time", new JSONObject().put("duration", 0), jSONObject2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.do.log8", "odowsu", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    JSONObject jSONObjectLIZLLL = LIZLLL(null);
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONArray jSONArrayNames = jSONObjectLIZLLL.names();
                        if (jSONArrayNames != null) {
                            int length = jSONArrayNames.length();
                            for (int i = 0; i < length; i++) {
                                Object obj3 = jSONArrayNames.get(i);
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) obj3;
                                Object obj4 = jSONObjectLIZLLL.get(str2);
                                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                                jSONObject3.put(str2, obj4);
                            }
                        }
                        jSONObject3.put("duration", l);
                        TerminalMonitor.monitorStatusRate("ttlive_download_sticker_all", 0, jSONObject3);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.st.do.log8", "odowsu", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (c1357880lKZ != null) {
                        j = c1357880lKZ.LIZJ;
                    } else {
                        j = 0;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    DownloadEffectLogger.LIZ(effect, j, jLongValue, 0, null);
                }
                CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS239S0300000_16(l, effect, key, 246));
            }

            /* JADX WARN: Removed duplicated region for block: B:55:0x013b A[Catch: all -> 0x015b, LOOP:1: B:54:0x0139->B:55:0x013b, LOOP_END, TryCatch #3 {all -> 0x015b, blocks: (B:49:0x0127, B:51:0x012e, B:53:0x0134, B:55:0x013b, B:56:0x0151), top: B:84:0x0127 }] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0170  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01a6  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01a9  */
            @Override // X.InterfaceC1358270lLC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C701120RVj r20, java.lang.Long r21, java.lang.Exception r22, X.C1357880lKZ r23) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 428
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1370490leu.LIZJ(java.lang.Object, java.lang.Long, java.lang.Exception, java.lang.Object):void");
            }
        };
        c0g87LJIILLIIL.getClass();
        c0g87LJIILLIIL.LJII = c0rrs;
        c0g87LJIILLIIL.LJIIIIZZ = new InterfaceC431800Gpj() { // from class: X.0GUj
            @Override // X.InterfaceC431800Gpj
            public final void LIZ(long j, Integer num, Effect effect, int i) {
                CreativeMonitorExperiment.LJII("tool_performance_resource_download_user_view", new ALambdaS3S0201100_9(j, num, effect, i, 1));
            }

            @Override // X.InterfaceC431800Gpj
            public final void LIZIZ(long j, Integer num, Effect effect, ExceptionResult exceptionResult, int i) {
                CreativeMonitorExperiment.LJII("tool_performance_resource_download_user_view", new ALambdaS2S0301100_9(j, num, effect, exceptionResult, i, 0));
            }
        };
        c0g87LJIILLIIL.LJIIIZ = new C0RW1();
        return c0g87LJIILLIIL;
    }

    public static final C0RRM LJ(C1826370xWC stickerViewConfigure, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN stickerSelectedController, C0GDR effectPlatform, IStickerMob stickerMobHelper, ObjectContainer objectContainer) {
        C0RRQ c0rrq;
        final C0RPP c0rpp;
        Object objLJIILIIL;
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerSelectedController, "stickerSelectedController");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        C0RRM c0rrm = new C0RRM(stickerViewConfigure, stickerDataManager, stickerSelectedController, stickerMobHelper, new C689270Qu2(), new C1370200leR(effectPlatform));
        C0RQ1 logger = C0RQ1.LIZ;
        Intrinsics.checkNotNullParameter(logger, "logger");
        c0rrm.g = logger;
        if (objectContainer != null && (objLJIILIIL = objectContainer.LJIILIIL(null, C696760REp.class)) != null) {
            ((ArrayList) c0rrm.f2077m).add(objLJIILIIL);
        }
        C0RRQ[] c0rrqArr = new C0RRQ[2];
        int i = 0;
        c0rrqArr[0] = new C703210RbQ(stickerDataManager, stickerMobHelper);
        if (objectContainer != null && (c0rpp = (C0RPP) objectContainer.LJIILIIL(null, C0RPP.class)) != null) {
            c0rrq = new C0RRQ(c0rpp) { // from class: X.0RRN
                public final C0RPP LIZ;
                public final HashMap<String, Boolean> LIZIZ;

                @Override // X.C0RRQ
                public final void LIZ(int i2) {
                }

                {
                    Intrinsics.checkNotNullParameter(c0rpp, "rawAdLog");
                    this.LIZ = c0rpp;
                    this.LIZIZ = new HashMap<>();
                    new ArrayList();
                }

                @Override // X.C0RRQ
                public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
                    Intrinsics.checkNotNullParameter(propList, "propList");
                    Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
                    Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
                }

                @Override // X.C0RRQ
                public final void LJII(int i2, Bundle bundle, String str, Function1 effectProvider) {
                    String adRawData;
                    Intrinsics.checkNotNullParameter(effectProvider, "effectProvider");
                    Effect effect = (Effect) effectProvider.invoke(Integer.valueOf(i2 + 1));
                    if (effect != null && (adRawData = effect.getAdRawData()) != null && adRawData.length() != 0) {
                        String effectId = effect.getEffectId();
                        Boolean bool = this.LIZIZ.get(effectId);
                        if (bool == null || !bool.booleanValue()) {
                            this.LIZ.LIZ();
                        }
                        this.LIZIZ.put(effectId, Boolean.TRUE);
                    }
                }
            };
        } else {
            c0rrq = null;
        }
        c0rrqArr[1] = c0rrq;
        C0RRO c0rro = new C0RRO();
        do {
            C0RRQ c0rrq2 = c0rrqArr[i];
            if (c0rrq2 != null) {
                ((ArrayList) c0rro.LIZ).add(c0rrq2);
            }
            i++;
        } while (i < 2);
        c0rrm.f = c0rro;
        if (objectContainer != null) {
            InterfaceC1825350xUY<C1369710lde, Fragment> interfaceC1825350xUY = (InterfaceC1825350xUY) objectContainer.LJIILIIL(null, InterfaceC1825350xUY.class);
            if (interfaceC1825350xUY != null) {
                c0rrm.i = interfaceC1825350xUY;
            }
            InterfaceC1825450xUi interfaceC1825450xUi = (InterfaceC1825450xUi) objectContainer.LJIILIIL(null, InterfaceC1825450xUi.class);
            if (interfaceC1825450xUi != null) {
                c0rrm.l = interfaceC1825450xUi;
            }
            InterfaceC700250RSa interfaceC700250RSa = (InterfaceC700250RSa) objectContainer.LJIILIIL(null, InterfaceC700250RSa.class);
            if (interfaceC700250RSa != null) {
                c0rrm.k = interfaceC700250RSa;
            }
        }
        return c0rrm;
    }
}
