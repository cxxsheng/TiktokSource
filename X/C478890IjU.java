package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsGetAnalysisInfoRequester;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478890IjU extends AbsGetAnalysisInfoRequester {
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C478890IjU(BdpAppContext appContext, String str, long j, String str2, String str3, String str4) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
