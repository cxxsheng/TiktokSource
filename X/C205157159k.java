package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205157159k {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String keyWords) {
        Intrinsics.checkNotNullParameter(keyWords, "keyWords");
        C16ET c16etLIZ = C1726060uuP.LIZ(Uri.parse("aweme://search").buildUpon().appendQueryParameter("keyword", keyWords).appendQueryParameter("enter_from", "chat").appendQueryParameter("search_from", "chat_search").appendQueryParameter("needBack2Origin", ProfileManager.VERSION).toString(), "jump_to_search");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }
}
