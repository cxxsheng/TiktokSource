package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS44S0110000_43;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.16hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20886616hZ {
    public final InterfaceC20901816k1 LIZ;
    public final boolean LIZIZ;
    public Disposable LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public final ArrayDeque<Pair<Long, String>> LJFF = new ArrayDeque<>();
    public int LJI;
    public int LJII;

    public static InterfaceC20886716ha LIZIZ() {
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        return (InterfaceC20886716ha) C20951916s6.LJJI.getValue(c20951916s6, C20951916s6.LIZIZ[22]);
    }

    public final void LIZ() {
        if (this.LIZLLL == 0) {
            return;
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF.clear();
        this.LJ = false;
        this.LIZLLL = 0L;
        this.LJII = 0;
    }

    public final void LIZLLL(int i) {
        long pkWaitThreshold;
        boolean pkReportControl;
        this.LJ = true;
        if (this.LIZIZ) {
            pkWaitThreshold = LIZIZ().getWaitThreshold();
        } else {
            pkWaitThreshold = LIZIZ().getPkWaitThreshold();
        }
        if (this.LIZIZ) {
            pkReportControl = LIZIZ().getReportControl();
        } else {
            pkReportControl = LIZIZ().getPkReportControl();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(pkWaitThreshold, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LIZJ = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0110000_43(this, pkReportControl, 8), 746));
        this.LIZLLL = System.currentTimeMillis();
        this.LJI = i | this.LJI;
    }

    public final void LIZJ(String str) {
        String str2;
        Pair pair;
        int i;
        boolean pkIllegalReportControl;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20939316q4 c20939316q4X1;
        String str3 = str;
        if (!this.LJ) {
            return;
        }
        this.LJII++;
        String str4 = "";
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        C21223317um.LIZJ(4, "RevenueAudienceSeiMonitor", str2, null);
        if (str3 == null) {
            str3 = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "TTLiveSDK_", false, 2, (Object) null)) {
            pair = new Pair(1, null);
        } else {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "app_data", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                pair = new Pair(2, null);
            } else {
                int length = str3.length();
                while (iIndexOf$default < length && str3.charAt(iIndexOf$default) != '{') {
                    iIndexOf$default++;
                }
                if (iIndexOf$default < length && str3.charAt(iIndexOf$default) == '{' && (i = iIndexOf$default) != -1) {
                    int i2 = 0;
                    while (true) {
                        if (iIndexOf$default < length) {
                            if (str3.charAt(iIndexOf$default) == '{') {
                                i2++;
                            } else if (str3.charAt(iIndexOf$default) == '}') {
                                i2--;
                            }
                            if (i2 == 0) {
                                break;
                            } else {
                                iIndexOf$default++;
                            }
                        } else if (i2 != 0) {
                            pair = new Pair(3, str3);
                        }
                    }
                    String strSubstring = str3.substring(i, iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    pair = new Pair(4, strSubstring);
                } else {
                    pair = new Pair(3, str3);
                }
            }
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str5 = (String) pair.getSecond();
        if (str5 != null) {
            if (this.LJFF.size() > LIZIZ().getMaxStack()) {
                this.LJFF.removeFirstOrNull();
            }
            this.LJFF.addLast(new Pair<>(Long.valueOf(System.currentTimeMillis()), str5));
        }
        if (iIntValue == 3) {
            if (this.LIZIZ) {
                pkIllegalReportControl = LIZIZ().getIllegalReportControl();
            } else {
                pkIllegalReportControl = LIZIZ().getPkIllegalReportControl();
            }
            if (pkIllegalReportControl && (interfaceC20901816k1 = this.LIZ) != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZIZ(jSONObject, "error_code", iIntValue);
                if (str5 != null) {
                    str4 = str5;
                }
                C20881316gi.LIZLLL(jSONObject, "sei", str4);
                c20939316q4X1.LJI(jSONObject);
                c20939316q4X1.LJJJJJ("revenue_audience_illegal_sei", jSONObject, false);
            }
        }
    }

    public C20886616hZ(InterfaceC20901816k1 interfaceC20901816k1, boolean z) {
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = z;
    }
}
