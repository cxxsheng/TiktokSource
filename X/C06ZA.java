package X;

import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.Map;

/* renamed from: X.06ZA, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C06ZA {
    String LIZ(DataCenter dataCenter);

    void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter);

    boolean LIZLLL(DataCenter dataCenter);

    NextLiveData<Boolean> LJ(DataCenter dataCenter);

    IProgressCastService LJFF();

    NextLiveData<Boolean> LJI(DataCenter dataCenter);

    boolean LJII(DataCenter dataCenter);

    boolean LJIIIIZZ(DataCenter dataCenter);

    void LJIIIZ(DataCenter dataCenter);

    ILivePlayerClient getLivePlayerClient();
}
