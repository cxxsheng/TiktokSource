package X;

import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671320tU7 implements Consumer<Boolean> {
    public static final C1671320tU7 a = new C1671320tU7();
    public static Boolean b;

    @Override // io.reactivex.functions.Consumer
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void accept(Boolean bool) {
        Object obj;
        String str;
        if (Intrinsics.areEqual(b, bool)) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            Pair[] pairArr = new Pair[3];
            String str2 = "on";
            if (KeepBgPlayServiceImpl.LJFF().LIZJ()) {
                obj = "on";
            } else {
                obj = "off";
            }
            pairArr[0] = TuplesKt.to("background_switch_status", obj);
            if (!FeedPinchService.INSTANCE.getPIPService().isFeedPIPEnable()) {
                str2 = "off";
            }
            pairArr[1] = TuplesKt.to("background_window_switch_type", str2);
            if (KeepBgPlayServiceImpl.LJFF().LIZLLL()) {
                str = "default";
            } else {
                str = "setting";
            }
            pairArr[2] = TuplesKt.to("background_switch_source", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_setting_status", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.ml.video.channel.utils.BackgroundPlayStatusTask", "com.ss.android.ugc.aweme.ml.video.channel.utils.BackgroundPlayStatusTask$BackgroundStatusObserver", "accept", "(Ljava/lang/Boolean;)V", "0");
        }
        b = bool;
    }
}
