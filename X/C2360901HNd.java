package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.AbsInlineManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360901HNd implements InterfaceC2385461IJp {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ AbsInlineManager LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // X.InterfaceC2385461IJp
    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2385461IJp
    public final File LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(this.LIZIZ.LIZJ, name);
    }

    @Override // X.InterfaceC2385461IJp
    public final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/producer [");
        sb.append(this.LIZJ);
        sb.append("], ");
        sb.append(info);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public C2360901HNd(String str, AbsInlineManager absInlineManager, String str2) {
        this.LIZ = str;
        this.LIZIZ = absInlineManager;
        this.LIZJ = str2;
    }
}
