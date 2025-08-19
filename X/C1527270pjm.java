package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1527270pjm implements InterfaceC1527280pjn {
    public final void LIZ() {
        Observable.create(new ObservableOnSubscribe() { // from class: X.0pvL
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> observableEmitter) {
                List<C1534450pvM> listLIZ;
                String strLIZ;
                String strLIZIZ;
                String str;
                Object objCreateFailure;
                Object objCreateFailure2;
                Long lValueOf;
                Long lValueOf2;
                Map<String, String> map = C1534480pvP.LIZ;
                C1534460pvN c1534460pvN = (C1534460pvN) HostServiceUtilsKt.LJJJJLI().LIZ(C1534460pvN.class, null, "local_life_gecko");
                if (c1534460pvN != null && (listLIZ = c1534460pvN.LIZ()) != null) {
                    for (C1534450pvM c1534450pvM : listLIZ) {
                        if (c1534450pvM != null && (strLIZ = c1534450pvM.LIZ()) != null && strLIZ.length() != 0 && (strLIZIZ = c1534450pvM.LIZIZ()) != null && strLIZIZ.length() != 0 && c1534450pvM.LIZLLL() != null && c1534450pvM.LIZLLL().longValue() > 0 && (str = C1534480pvP.LIZ.get(c1534450pvM.LIZ())) != null) {
                            String strLIZIZ2 = c1534450pvM.LIZIZ();
                            long jLIZLLL = HostServiceUtilsKt.LJJI().LIZLLL(str, strLIZIZ2);
                            if (jLIZLLL > 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append('_');
                                sb.append(strLIZIZ2);
                                sb.append('_');
                                sb.append(jLIZLLL);
                                String strRelease = StringBuilderCache.release(sb);
                                long j = Keva.getRepo("LocalLifeGeckoCacheClearLogicRepo").getLong(strRelease, 0L);
                                if (j > 0) {
                                    lValueOf2 = Long.valueOf(j);
                                } else {
                                    String strLIZIZ3 = HostServiceUtilsKt.LJJI().LIZIZ(str, strLIZIZ2);
                                    if (strLIZIZ3 != null && strLIZIZ3.length() != 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strLIZIZ3);
                                        sb2.append("/info.json");
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        if (HostServiceUtilsKt.LJIJJLI().LIZ(strRelease2)) {
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(strRelease2)));
                                                try {
                                                    objCreateFailure = TextStreamsKt.readText(bufferedReader);
                                                    CloseableKt.closeFinally(bufferedReader, null);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    try {
                                                        CatcherTrace.reportThrowable(th, "c.b.lo.com.ge.clear.log1.LocalLifeGeckoCacheClearLogic", "getCustomVersion", "java/lang/Throwable", ProfileManager.VERSION);
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            CloseableKt.closeFinally(bufferedReader, th);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        th = null;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                CatcherTrace.reportThrowable(th4, "c.b.lo.com.ge.clear.log1.LocalLifeGeckoCacheClearLogic", "getCustomVersion", "java/lang/Throwable", ProfileManager.VERSION);
                                                objCreateFailure = ResultKt.createFailure(th4);
                                                Result.m1866constructorimpl(objCreateFailure);
                                            }
                                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                                objCreateFailure = null;
                                            }
                                            String str2 = (String) objCreateFailure;
                                            if (str2 != null) {
                                                try {
                                                    objCreateFailure2 = (Map) C02A8.LIZIZ().fromJson(str2, (Type) Map.class);
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                } catch (Throwable th5) {
                                                    CatcherTrace.reportThrowable(th5, "c.b.lo.com.ge.clear.log1.LocalLifeGeckoCacheClearLogic", "getCustomVersion", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure2 = ResultKt.createFailure(th5);
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                }
                                                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                                    objCreateFailure2 = null;
                                                }
                                                Map map2 = (Map) objCreateFailure2;
                                                if (map2 != null) {
                                                    Object obj = map2.get("version");
                                                    if (obj instanceof Double) {
                                                        lValueOf = Long.valueOf((long) ((Number) obj).doubleValue());
                                                    } else if (obj instanceof Float) {
                                                        lValueOf = Long.valueOf((long) ((Number) obj).floatValue());
                                                    } else if (obj instanceof Integer) {
                                                        lValueOf = Long.valueOf(((Number) obj).intValue());
                                                    } else if (obj instanceof Long) {
                                                        lValueOf = (Long) obj;
                                                    }
                                                    if (lValueOf != null) {
                                                        long jLongValue = lValueOf.longValue();
                                                        Keva.getRepo("LocalLifeGeckoCacheClearLogicRepo").storeLong(strRelease, jLongValue);
                                                        lValueOf2 = Long.valueOf(jLongValue);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (lValueOf2 != null) {
                                    if (lValueOf2.longValue() < c1534450pvM.LIZLLL().longValue()) {
                                        HostServiceUtilsKt.LJJI().LJFF(str, c1534450pvM.LIZIZ());
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(c1534450pvM.LIZJ(), Boolean.TRUE)) {
                                HostServiceUtilsKt.LJJI().LJFF(str, c1534450pvM.LIZIZ());
                            }
                        }
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Ym
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new Consumer() { // from class: X.01c1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            }
        });
    }
}
