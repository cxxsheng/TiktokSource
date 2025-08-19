package X;

import android.os.SystemClock;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20168213oz {
    public final BitRate LIZIZ(List list) {
        Object next;
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(networkTypeFast, "getNetworkTypeFast(...)");
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    BitRate bitRate = (BitRate) next;
                    if (networkTypeFast.isWifi() || networkTypeFast == NetworkUtils.NetworkType.MOBILE_5G) {
                        if (bitRate.getQualityType() == MediaQuality.AUDIO_HIGHER.getLevel()) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BitRate bitRate2 = (BitRate) next;
            if (bitRate2 != null) {
                return bitRate2;
            }
        }
        return null;
    }

    public final boolean LIZ(long j, long j2, List list) {
        if (list == null) {
            return true;
        }
        if (TypeIntrinsics.isMutableList(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme/v1/play", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme/v2/play", false, 2, (Object) null)) {
                    if (j2 > 0) {
                        if (TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) >= j2 - 0) {
                            list.remove(str);
                        }
                    } else if (SystemClock.elapsedRealtime() - j >= 2400000) {
                        list.remove(str);
                    }
                }
            }
        }
        return list.isEmpty();
    }
}
