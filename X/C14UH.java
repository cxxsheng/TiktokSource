package X;

import android.net.Uri;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorSingleExecutor;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14UH, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UH extends C14UD {
    public static final C14UH LIZLLL = new C14UH();
    public static final ArrayList<C14UD> LJ;

    public C14UH() {
        super("default_bid");
    }

    static {
        ArrayList<C14UD> arrayListArrayListOf;
        if (C1563800qgh.LIZLLL) {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(C14UB.LIZLLL, new C14UD() { // from class: X.14UF
                @Override // X.C14UD
                public final C14UG LIZ(String str, String str2) {
                    String DEFAULT = BidInfo.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                    return LIZIZ(DEFAULT);
                }
            });
        } else {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(C14UB.LIZLLL, new C14UD() { // from class: X.14UI
                @Override // X.C14UD
                public final C14UG LIZ(String str, String str2) {
                    Object objCreateFailure;
                    String str3;
                    List<C2338481GYx> rexList = HybridMultiMonitor.getInstance().getHybridSettingManager().getRexList();
                    if (rexList != null && !rexList.isEmpty()) {
                        if (str == null) {
                            return this.LIZIZ;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String str4 = C14UD.LIZJ.get(str);
                        if (str4 != null) {
                            LIZJ(true, str, jCurrentTimeMillis);
                            return LIZIZ(str4);
                        }
                        try {
                            Uri.parse(str).getQueryParameter("url");
                            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                                objCreateFailure = (String) CollectionsKt___CollectionsKt.first(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null));
                            } else {
                                objCreateFailure = str;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.uri4", "trgforur", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = str;
                        }
                        String str5 = (String) objCreateFailure;
                        Iterator<C2338481GYx> it = rexList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                C2338481GYx next = it.next();
                                if (next.LIZJ().containsMatchIn(str5)) {
                                    str3 = next.a;
                                    break;
                                }
                            } else {
                                str3 = "";
                                break;
                            }
                        }
                        C14UD.LIZJ.put(str, str3);
                        LIZJ(false, str, jCurrentTimeMillis);
                        return LIZIZ(str3);
                    }
                    return this.LIZIZ;
                }

                public static void LIZJ(boolean z, String str, long j) {
                    InternalWatcher.LIZ(null, "regex_perf", MapsKt__MapsKt.mapOf(TuplesKt.to("url", str), TuplesKt.to("hit_cache", String.valueOf(z))), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("regex_match_time", Long.valueOf(System.currentTimeMillis() - j))));
                }
            }, new C14UD() { // from class: X.14UF
                @Override // X.C14UD
                public final C14UG LIZ(String str, String str2) {
                    String DEFAULT = BidInfo.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                    return LIZIZ(DEFAULT);
                }
            });
        }
        LJ = arrayListArrayListOf;
    }

    public static void LIZJ(HybridEvent event, Function1 resolve) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(resolve, (Function1<? super C14UG, Unit>) event, (HybridEvent) 12);
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS872S0100000_41(aLambdaS566S0200000_41, (Function0<Unit>) 17));
    }

    @Override // X.C14UD
    public final C14UG LIZ(String str, String str2) {
        Iterator<C14UD> it = LJ.iterator();
        while (it.hasNext()) {
            C14UG c14ugLIZ = it.next().LIZ(str, str2);
            if (c14ugLIZ.LIZIZ()) {
                return c14ugLIZ;
            }
        }
        return this.LIZIZ;
    }
}
