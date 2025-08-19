package X;

import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.072m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18401072m {
    MutableLiveData<Integer> LIZ();

    void LIZIZ(FrameLayout frameLayout, ReplayPaidInfo replayPaidInfo, String str, Map<String, String> map, IMessageManager iMessageManager, boolean z);

    long LIZLLL(long j);

    void LLIFFJFJJ(Function0<Unit> function0);

    MutableLiveData<Long> getReplayPaidCountDown();

    void release();
}
