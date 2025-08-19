package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;

/* renamed from: X.0ca7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021560ca7 extends BaseComponentGroup<ViewModel> {
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    public final String LIZLLL() {
        return "MFMsgReachFetcherComponentGroup";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
    public final void LIZJ() {
        MFMsgReachComponent mFMsgReachComponent = new MFMsgReachComponent();
        if (MsgReachOptimizeLinkAB.LIZ()) {
            MsgReachFetcher msgReachFetcher = MsgReachFetcher.b;
            WeakReference<MFMsgReachComponent> weakReference = new WeakReference<>(mFMsgReachComponent);
            msgReachFetcher.getClass();
            MsgReachFetcher.h = weakReference;
        }
        LIZ(mFMsgReachComponent);
    }
}
