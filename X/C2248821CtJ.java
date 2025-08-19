package X;

import Y.ACallableS139S0200000_48;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent;
import java.util.List;

/* renamed from: X.1CtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248821CtJ implements InterfaceC1094880eUN {
    public final /* synthetic */ MFHomeActivityComponent LIZ;

    public C2248821CtJ(MFHomeActivityComponent mFHomeActivityComponent) {
        this.LIZ = mFHomeActivityComponent;
    }

    @Override // X.InterfaceC1094880eUN
    public final void LIZ(List<String> list) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.a);
        sb.append(" tab offline ids:");
        sb.append(list);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        MFHomeActivityComponent mFHomeActivityComponent = this.LIZ;
        mFHomeActivityComponent.e = true;
        Task.call(new ACallableS139S0200000_48(mFHomeActivityComponent, list, 4), Task.UI_THREAD_EXECUTOR);
    }
}
