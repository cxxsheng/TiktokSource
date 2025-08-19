package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ag8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272970Ag8 {
    public static final String LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("extra_live_new_room_back_source");
        String string2 = bundle.getString("enter_from_merge");
        String string3 = null;
        if (string2 == null) {
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (enterLiveExtra != null) {
                string2 = enterLiveExtra.getString("enter_from_merge");
            } else {
                string2 = null;
            }
        }
        String string4 = bundle.getString("enter_method");
        if (string4 == null) {
            Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (enterLiveExtra2 != null) {
                string3 = enterLiveExtra2.getString("enter_method");
            }
        } else {
            string3 = string4;
        }
        if (string == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string2);
            sb.append('-');
            sb.append(string3);
            return StringBuilderCache.release(sb);
        }
        return string;
    }
}
