package X;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.livesdk.revenue.host.RevHostPluginType;

/* renamed from: X.17tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21215117tS extends InterfaceC926170a6G {
    C1645920sp9 NC0(RevHostPluginType revHostPluginType);

    boolean checkPluginLoaded(String str);

    String getHostPackageName();

    void linkNSForLive();

    Pair<Boolean, String> loadLibraryV2(int i, Context context, String str, String str2, ClassLoader classLoader);
}
