package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFV implements Consumer<Boolean> {
    public static final C1GFV a = new C1GFV();
    public static final C1GFW b = new C1GFW();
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
            String serverDeviceId = TeaAgent.getServerDeviceId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(serverDeviceId);
            sb.append('_');
            sb.append(jCurrentTimeMillis);
            strRelease = StringBuilderCache.release(sb);
            c = strRelease;
        }
        C1GFW c1gfw = b;
        if (c1gfw.LIZ) {
            str2 = "card_show";
        } else {
            str2 = "live_play";
        }
        if (c1gfw.LIZIZ) {
            str2 = "shelf_show";
        }
        C1002310c54.LIZJ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("change_id", strRelease), TuplesKt.to("time", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("page_name", str2)));
    }
}
