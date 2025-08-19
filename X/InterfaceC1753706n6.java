package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseCommonService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;

/* renamed from: X.06n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1753706n6 extends IReplayExternalBaseCommonService {
    InterfaceC282530AvY LIZ(long j, Bundle bundle);

    InterfaceC1753406n3 LIZIZ();

    boolean LIZJ(DataCenter dataCenter);

    InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> LIZLLL(DataCenter dataCenter);

    ReplayDataContext LJFF(DataCenter dataCenter);
}
