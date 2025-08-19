package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeGlueDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215288197b implements ICommercializeGlueDepend {
    public static final C215288197b LIZIZ = new C215288197b();
    public final /* synthetic */ ICommercializeGlueDepend LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final List<IBridgeMethod> LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return this.LIZ.LIZ(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LIZJ(String str, Aweme aweme, int i) {
        return this.LIZ.LIZJ(str, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final List<IBridgeMethod> LJFF(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return this.LIZ.LJFF(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean startAdsAppActivity(Context context, String str) {
        return this.LIZ.startAdsAppActivity(context, str);
    }

    public C215288197b() {
        ICommercializeGlueDepend iCommercializeGlueDependLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeGlueDepend.class, false);
        if (serviceFromMap != null) {
            iCommercializeGlueDependLJII = (ICommercializeGlueDepend) serviceFromMap;
        } else {
            iCommercializeGlueDependLJII = CommercializeGlueDependImpl.LJII();
        }
        this.LIZ = iCommercializeGlueDependLJII;
    }
}
