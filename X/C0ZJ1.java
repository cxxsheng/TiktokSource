package X;

import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJ1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ1 extends SearchTabNetworkModule<C1183690gnc, C898510Z6o> {
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final String LJJI() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final String LJIJJ() {
        String str = this.x;
        if (str == null) {
            return LJIJJLI();
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1183850gns<?> rK() {
        C1183690gnc c1183690gnc = new C1183690gnc();
        String str = this.u;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1183690gnc.LIZLLL = str;
        return c1183690gnc;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final void LJJIII(C0ZDV searchEventParam) {
        Intrinsics.checkNotNullParameter(searchEventParam, "searchEventParam");
        searchEventParam.LIZ = this.w;
        super.LJJIII(searchEventParam);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule, X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.e.LIZ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 235));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final void LJJII(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C0ZIA c0zia = LJIILLIIL().LIZLLL;
        C1183850gns<?> c1183850gnsRK = rK();
        c1183850gnsRK.LJJIFFI(keyword);
        c0zia.Rx(c1183850gnsRK);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule, X.InterfaceC901430ZHu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rv(X.C901420ZHt r14, X.C1183850gns<?> r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJ1.Rv(X.0ZHt, X.0gns):void");
    }

    public C0ZJ1(String requestPath, String mTabType, String mSearchType, String mEnterFrom, String mSearchChannel) {
        Intrinsics.checkNotNullParameter(requestPath, "requestPath");
        Intrinsics.checkNotNullParameter(mTabType, "mTabType");
        Intrinsics.checkNotNullParameter(mSearchType, "mSearchType");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mSearchChannel, "mSearchChannel");
        this.u = requestPath;
        this.v = mTabType;
        this.w = mSearchType;
        this.x = mEnterFrom;
        this.y = mSearchChannel;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 570));
    }
}
