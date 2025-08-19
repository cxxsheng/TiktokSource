package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1848550y5y extends IMMobEvent {
    public final SharePackage LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public void report() {
        LIZJ("panel_name", this.LJII);
        StringBuilder sb = StringBuilderCache.get();
        String string = this.LJI.getExtras().getString("share_panel_id");
        if (string == null) {
            string = "";
        }
        sb.append(string);
        sb.append('-');
        sb.append(this.LJIIIIZZ);
        LIZJ("share_panel_id", StringBuilderCache.release(sb));
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1848550y5y(int i, SharePackage sharePackage, String eventName, String panelName) {
        super(eventName, null, null, 6);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        this.LJI = sharePackage;
        this.LJII = panelName;
        this.LJIIIIZZ = i;
        LJ(new C1848490y5s(sharePackage));
    }
}
