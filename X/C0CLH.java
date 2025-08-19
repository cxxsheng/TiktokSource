package X;

import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLH implements C0CA4 {
    public final /* synthetic */ LinkPipelineManager a;

    @Override // X.C0CA4
    public final void A2() {
        MultiLinkConfig multiLinkConfig = this.a.LJI;
        if (multiLinkConfig != null) {
            Iterator<C0CLU> it = multiLinkConfig.LJIILIIL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LIZ.A2();
            }
        }
    }

    public C0CLH(LinkPipelineManager linkPipelineManager) {
        this.a = linkPipelineManager;
    }
}
