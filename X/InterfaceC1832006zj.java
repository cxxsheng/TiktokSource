package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSPlayerService$createGestureViewManager$manager$1;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import kotlin.Pair;

/* renamed from: X.06zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1832006zj {
    String LIZ();

    void LIZIZ(IBaseStreamUrl iBaseStreamUrl);

    void LIZJ(DataCenter dataCenter);

    void LIZLLL(long j, long j2, boolean z);

    VSPlayerService$createGestureViewManager$manager$1 LJFF(Context context, View view, ViewGroup viewGroup, C18483075q c18483075q);

    ILivePlayerClient currentClient();

    Pair<WeakReference<View>, WeakReference<View>> getLivePlayerView();
}
