package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405590mZW<T> extends C1405630mZa<T> {
    public final List<InterfaceC1352490lBs> LIZ = new ArrayList();

    public final void LIZIZ(InterfaceC1352490lBs monitorExtension) {
        Intrinsics.checkNotNullParameter(monitorExtension, "monitorExtension");
        if (!((ArrayList) this.LIZ).contains(monitorExtension)) {
            ((ArrayList) this.LIZ).add(monitorExtension);
        }
    }

    @Override // X.C1405630mZa, X.InterfaceC1405900ma1
    public final void LJI(String tag, C1405640mZb dataChangeResult) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
        super.LJI(tag, dataChangeResult);
    }

    @Override // X.C1405630mZa, X.InterfaceC1405900ma1
    public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
        super.LJIIJ(tag, dataChangeException);
    }

    @Override // X.C1405630mZa, X.InterfaceC1405660mZd
    public final void LJFF(String tag, C1405620mZZ monitorInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(monitorInfo, "monitorInfo");
        super.LJFF(tag, monitorInfo);
        if (monitorInfo.LIZJ) {
            str = "close_friends_feed_load_success";
        } else {
            str = "close_friends_feed_load_fail";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(monitorInfo.LIZIZ)), TuplesKt.to("start_time", String.valueOf(monitorInfo.LIZ)));
        if (monitorInfo.LIZJ) {
            if (monitorInfo.LIZLLL) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mapMutableMapOf.put("is_empty", str2);
        } else {
            String str3 = monitorInfo.LJ;
            if (str3 == null) {
                str3 = "unknown";
            }
            mapMutableMapOf.put("error", str3);
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1352490lBs) it.next()).onMonitorEvent(str, mapMutableMapOf);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.f.dat.nod.mom21", "omofetd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C1400850mRs.LIZ(str, mapMutableMapOf);
    }
}
