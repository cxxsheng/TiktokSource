package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.0wxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805100wxt {
    public static final /* synthetic */ int LIZ = 0;

    public static int[] LIZIZ() {
        boolean z;
        JSONArray jSONArray;
        int i;
        String string = MglFeedCardStorage.LIZ.getString("key_show_data", "");
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jSONArray = new JSONArray();
        } else {
            jSONArray = new JSONArray(string);
        }
        int[] iArr = new int[0];
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = jSONArray.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                String strOptString = jSONArray.optString(i3);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"_"}, false, 0, 6, (Object) null);
                if (DateUtils.LJI(Long.parseLong((String) listSplit$default.get(1)), jCurrentTimeMillis)) {
                    i = i2 + 1;
                    try {
                        iArr[i2] = Integer.parseInt((String) listSplit$default.get(0));
                        i2 = i;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.mgl3", "gscarids", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        i2 = i;
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                i = i2;
            }
        }
        return iArr;
    }

    public static boolean LIZ(long j, long j2) {
        long j3 = (j2 - j) / 86400000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dislikeTimeTreshold: now: ");
        sb.append(j2);
        sb.append(" start: ");
        sb.append(j);
        sb.append(" result: ");
        sb.append(j3);
        ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb));
        if (j3 < 7 && j2 > j) {
            return true;
        }
        return false;
    }
}
