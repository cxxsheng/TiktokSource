package X;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903660zWr implements InterfaceC2321971Fo0 {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC2321971Fo0
    public final String LIZJ() {
        return "default";
    }

    @Override // X.InterfaceC2321971Fo0
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC2321971Fo0
    public final long getCacheValidTime() {
        return Long.MAX_VALUE;
    }

    @Override // X.InterfaceC2321971Fo0
    public final PrefetchType getPrefetchType() {
        return PrefetchType.INTERCEPTOR_PREFETCH;
    }

    @Override // X.InterfaceC2321971Fo0
    public final String getScene() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2321971Fo0
    public final String LIZLLL() {
        String str = this.LIZIZ;
        if (str == null) {
            return "default";
        }
        return str;
    }

    @Override // X.InterfaceC2321971Fo0
    public final Map<String, String> getExtParams() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC2321971Fo0
    public final Function2<SsResponse<?>, String, Unit> LIZ() {
        return AFLambdaS436S0000000_23.get$arr$(40);
    }

    @Override // X.InterfaceC2321971Fo0
    public final C1903640zWp LIZIZ() {
        return new C1903640zWp("PERFECT_MATCH", SetsKt__SetsKt.emptySet());
    }

    public C1903660zWr(String mScene) {
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        this.LIZ = mScene;
        this.LIZIZ = null;
    }
}
