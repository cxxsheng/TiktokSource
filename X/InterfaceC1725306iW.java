package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.ReplayCacheDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.06iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1725306iW {
    C1707906fi LIZ(Context context, DataCenter dataCenter);

    InterfaceC1753406n3 LIZIZ();

    ReplayCacheDialog LIZJ(Context context, DataCenter dataCenter, Integer num);

    void LIZLLL(Map<String, String> map, boolean z);

    void deleteCache(String str);

    String getCachedVideoId(long j);

    Map<String, Pair<String, String>> getLocalVideoPath(String str);
}
