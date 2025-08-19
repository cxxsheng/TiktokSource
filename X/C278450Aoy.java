package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Aoy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278450Aoy {
    public static final /* synthetic */ int LIZ = 0;

    public static ConcurrentHashMap LIZ(Map map) {
        C1374010lka c1374010lka;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(map, "<this>");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            if (size != 1) {
                c1374010lka = null;
                if (size == 2) {
                    try {
                        objCreateFailure = SlotsType.valueOf((String) listSplit$default.get(0));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.sub9.ui.v2.SubtitleDataKeyMapper", "toSubtitleDataKeyOrNull", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    SlotsType slotsType = (SlotsType) objCreateFailure;
                    if (slotsType != null) {
                        c1374010lka = new C1374010lka(slotsType, (String) listSplit$default.get(1));
                    }
                }
            } else {
                c1374010lka = new C1374010lka(SlotsType.ORIGINAL, (String) listSplit$default.get(0));
            }
            if (c1374010lka != null) {
                concurrentHashMap.put(c1374010lka, value);
            }
        }
        return concurrentHashMap;
    }
}
