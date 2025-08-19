package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468360IId {
    public final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hot_spot_keva_repo", 1);
    public final Calendar LIZIZ;
    public final long LIZJ;

    public C468360IId() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(0L);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.LIZIZ = calendar;
        this.LIZJ = 86400000L;
    }

    public final List<Integer> LIZ() {
        boolean z;
        String string = this.LIZ.getString("hot_channel_enter_in_7_days", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            String string2 = this.LIZ.getString("hot_channel_enter_in_7_days", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.com.HotSpotChannelPinTopHelper", "getDaysFromKeva", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZ.erase("hot_channel_enter_in_7_days");
            return null;
        }
    }

    public final int LIZIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return (int) ((calendar.getTimeInMillis() - this.LIZIZ.getTimeInMillis()) / this.LIZJ);
    }
}
