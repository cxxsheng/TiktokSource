package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC552260LeX<K extends FlowAwemeSet> extends AbstractC554310Lhq<K> {
    public final C552290Lea u;
    public final String v;
    public final String w;
    public final TransmitHandler x;
    public int y;
    public InitFetchAction z;

    public void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
    }

    public final int r20() {
        return this.y;
    }

    public final void TC(int i) {
        this.y = i;
    }

    public final void Hl1(InitFetchAction initFetchAction) {
        Intrinsics.checkNotNullParameter(initFetchAction, "<set-?>");
        this.z = initFetchAction;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean el1(HashMap<String, Object> map) {
        if (Gl1(map)) {
            return false;
        }
        return true;
    }

    public final boolean Gl1(HashMap<String, Object> map) {
        if ((map != null && Intrinsics.areEqual(map.get(this.v), Boolean.FALSE)) || this.y <= 1 || !this.u.LIZ.LIZ) {
            return false;
        }
        int size = ((ArrayList) nl1()).size();
        int i = this.y;
        if (size - i < this.u.LIZ.LIZIZ || i >= ((ArrayList) nl1()).size()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC552260LeX(C554320Lhr config, C552290Lea baseFeatureConfig) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(baseFeatureConfig, "baseFeatureConfig");
        this.u = baseFeatureConfig;
        this.v = "use_fast_refresh";
        this.w = "preview_fake_refresh_anim_duration";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdvanceAwemeFlowViewModel_<init>_handler");
        this.x = transmitHandler;
        this.y = -1;
        this.z = InitFetchAction.Refresh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void Dl1(List<Aweme> list, boolean z, boolean z2) {
        this.y = -1;
        super.Dl1(list, z, false);
    }
}
