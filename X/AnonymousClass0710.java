package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0710, reason: invalid class name */
/* loaded from: classes34.dex */
public interface AnonymousClass0710 {
    IReplayInnerProgressService LIZ(DataCenter dataCenter);

    void LIZIZ();

    void LIZJ();

    AnonymousClass0714 LIZLLL();

    C072F LJFF(C18363071a c18363071a, long j, String str, C071J c071j, DataCenter dataCenter);

    C1716806h9 LJII(Context context, ReplayDataContext replayDataContext, C1718006hL c1718006hL);

    void LJIIIIZZ();

    void LJIIIZ(long j, Bundle bundle, C18380071r c18380071r);

    void releaseService(DataCenter dataCenter);
}
