package X;

import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19692511uS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String gameId, boolean z, Boolean bool, ILiveRoomControllerProvider.ProviderSource providerSource) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Pair[] pairArr = new Pair[4];
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_from_im", obj);
        if (providerSource == null || !C19650311ne.LIZIZ(providerSource)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_livecell_report", obj2);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("screen_orientation_change", str);
        pairArr[3] = TuplesKt.to("status", "0");
        C0PIR.LIZ("dygame_tech_promote_icon_show", gameId, MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
