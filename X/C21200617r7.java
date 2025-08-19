package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS133S0000000_42;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21200617r7 implements C07VH, C17W3 {
    public final C17R5 a;
    public final CompositeDisposable b;
    public int c;
    public int d;
    public final String e;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
        LIZLLL(this.c);
        ALogger.d("ExchangeCountDownService", "onStop: 倒计时Service停止");
    }

    @Override // X.C17W3
    public final void LJIILL() {
        if (((Boolean) C21146617iP.LJIIZILJ.getValue(null, C21146617iP.LIZ[15])).booleanValue() && C1641000shD.LIZ()) {
            RxUtilKt.LIZIZ(((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftSelectObservable().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 46), 60)), this.b);
            RxUtilKt.LIZIZ(((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).registerJsEventSubscriber("excitation.douyin.dailyWatchTask.boxOpen").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 48), 57)), this.b);
            RxUtilKt.LIZIZ(this.a.Ib0().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 47), 61), new AConsumerS129S0100000_42((Object) new AObjectS133S0000000_42(1), 0)), this.b);
        }
    }

    public C21200617r7(C17R5 goldBoxService) {
        Intrinsics.checkNotNullParameter(goldBoxService, "goldBoxService");
        this.a = goldBoxService;
        this.b = new CompositeDisposable();
        this.d = -1;
        this.e = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
    }

    public final boolean LIZIZ(String str) {
        if (str != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(str));
            Calendar calendar3 = Calendar.getInstance();
            Intrinsics.checkNotNull(calendar3);
            String str2 = new SimpleDateFormat("MM-dd").format(calendar3.getTime());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            calendar2.setTime(simpleDateFormat.parse(str2));
            if (calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ(int i) {
        C17Q8 c17q8 = C17Q8.LIZ;
        MapsKt__MapsKt.toMutableMap(c17q8.LIZ()).clear();
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c17q8.LIZ());
        mutableMap.put("userId", this.e);
        mutableMap.put("countdown", String.valueOf(i));
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNull(calendar);
        String str = new SimpleDateFormat("MM-dd").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableMap.put("date", str);
        c17q8.LIZIZ(mutableMap);
    }

    public final void LIZLLL(int i) {
        if (((Boolean) C21146617iP.LJIIZILJ.getValue(null, C21146617iP.LIZ[15])).booleanValue() && C1641000shD.LIZ()) {
            C17Q8 c17q8 = C17Q8.LIZ;
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c17q8.LIZ());
            if (LIZIZ(mutableMap.get("date")) && Intrinsics.areEqual(mutableMap.get("userId"), this.e)) {
                mutableMap.put("countdown", String.valueOf(i));
                c17q8.LIZIZ(mutableMap);
            } else {
                LIZJ(i);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSpCountDown: 缓存写入完毕，当前倒计时=");
            sb.append(i);
            sb.append("  缓存内容=");
            sb.append(c17q8.LIZ());
            ALogger.d("ExchangeCountDownService", StringBuilderCache.release(sb));
        }
    }
}
