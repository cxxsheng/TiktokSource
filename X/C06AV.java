package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06AV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String requestPage, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("request_page", requestPage);
        if (z) {
            str = "add";
        } else {
            str = "cancel";
        }
        pairArr[1] = TuplesKt.to("button_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_livevip_anchor_emoji_upload_popup_click", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }
}
