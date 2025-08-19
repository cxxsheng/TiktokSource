package X;

import android.text.TextUtils;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFQ implements Consumer<Boolean> {
    public static final C1GFQ a = new C1GFQ();
    public static final C1GFR b = new C1GFR();
    public static String c = "";
    public static Disposable d;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LIZ("life_app_change_out_tech");
        } else {
            LIZ("life_app_change_back_tech");
        }
    }

    public final void LIZ(String str) {
        String str2;
        String strRelease = c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.equals(str, "life_app_change_out_tech")) {
            String deviceId = LiveLifeSaaSUtil.LIZLLL().getDeviceId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(deviceId);
            sb.append('_');
            sb.append(jCurrentTimeMillis);
            strRelease = StringBuilderCache.release(sb);
            c = strRelease;
        }
        C1GFR c1gfr = b;
        if (c1gfr.LIZ) {
            str2 = "card_show";
        } else {
            str2 = "live_play";
        }
        if (c1gfr.LIZIZ) {
            str2 = "shelf_show";
        }
        C1015280cPz.LIZJ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("change_id", strRelease), TuplesKt.to("time", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("page_name", str2)));
    }
}
