package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118600f6d {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_key_widget_guess_left_");
        sb.append(key);
        return kevaLIZ.getString(StringBuilderCache.release(sb), "");
    }

    public static String LIZIZ(int i) {
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget_response_");
        sb.append(i);
        return kevaLIZ.getString(StringBuilderCache.release(sb), "");
    }

    public static void LIZJ(String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_key_widget_guess_left_");
        sb.append(key);
        kevaLIZ.storeString(StringBuilderCache.release(sb), str);
    }

    public static void LIZLLL(String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_key_widget_guess_right_");
        sb.append(key);
        kevaLIZ.storeString(StringBuilderCache.release(sb), str);
    }
}
