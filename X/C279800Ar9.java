package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.bytedance.android.livesdk.landscapeslide.MatchMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ar9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279800Ar9 extends C1627510sLS {
    public static String d = "LiveLandJumpContext";
    public static final List<C279820ArB> e;
    public boolean b;
    public long c = -1;

    static {
        MatchMode matchMode = MatchMode.EQUALS;
        e = CollectionsKt__CollectionsKt.listOf((Object[]) new C279820ArB[]{new C279820ArB("drawer_[a-zA-Z]+_drawer_[\\w]+", MatchMode.REGEX), new C279820ArB("drawer_hot_live_history", matchMode), new C279820ArB("general_search_drawer_cover", matchMode)});
    }

    @JvmStatic
    public static final void Zk1(Fragment fragment, Bundle bundle, LiveRoomOrientation orientation, InterfaceC273870Aha func) {
        String string;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(func, "func");
        if (C286110B3e.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveLandJumpContext");
            sb.append(fragment.hashCode());
            d = StringBuilderCache.release(sb);
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            String string2 = "";
            if (enterLiveExtra == null) {
                string = "";
            } else {
                string = enterLiveExtra.getString("enter_from_merge", "");
            }
            Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (enterLiveExtra2 != null) {
                string2 = enterLiveExtra2.getString("enter_method", "");
            }
            List<C279820ArB> list = e;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append('_');
            sb2.append(string2);
            if (!C279830ArC.LIZ(StringBuilderCache.release(sb2), list)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not from landscape drawer:");
                sb3.append(string);
                sb3.append('_');
                sb3.append(string2);
                ALogger.i("LiveLandJumpContext", StringBuilderCache.release(sb3));
                return;
            }
            if (bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", -1) != 0) {
                ALogger.i("LiveLandJumpContext", "not from landscape drawer: not landscape");
                return;
            }
            if (bundle.getInt("live.intent.extra.EXTRA_ENTER_MULTI_TAB_TYPE", -1) != 1) {
                return;
            }
            C183P.LIZLLL(d, C183P.LIZIZ(fragment, null).LIZ(C279800Ar9.class));
            C279800Ar9 c279800Ar9LIZ = C279810ArA.LIZ();
            if (c279800Ar9LIZ != null) {
                c279800Ar9LIZ.c = bundle.getLong("live.intent.extra.ROOM_ID");
            }
            C279810ArA.LIZ();
            C279810ArA.LIZ();
            C279800Ar9 c279800Ar9LIZ2 = C279810ArA.LIZ();
            if (c279800Ar9LIZ2 == null) {
                return;
            }
            c279800Ar9LIZ2.b = false;
        }
    }
}
