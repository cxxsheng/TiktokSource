package X;

import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C590460Mz3 implements IECLynxCardLifeCycle {
    public IECLynxCard a;
    public final String b;
    public C587150Mti c;

    public C590460Mz3() {
        this((String) null, 3);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
        this.a = null;
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onDestroy");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onFirstScreen() {
        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onFirstScreen");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onLoadStart");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onRuntimeReady() {
        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onRuntimeReady");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onLoadSuccess() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
        IECLynxCard iECLynxCard = this.a;
        if (iECLynxCard != null) {
            iECLynxCard.onLoadSuccess();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onLoadSuccess");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void createViewDuration(long j) {
        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onReceivedError");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onTimingSetup(Map<String, ? extends Object> map) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onTimingSetup");
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void useCache(String cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        switch (cache.hashCode()) {
            case -1673922063:
                if (cache.equals("decode_cache")) {
                    this.c.LIZLLL++;
                    break;
                }
                break;
            case -1655491983:
                if (cache.equals("kit_view_cache")) {
                    this.c.LIZ++;
                    break;
                }
                break;
            case -1574764756:
                if (cache.equals("gecko_cache")) {
                    this.c.LIZJ++;
                    break;
                }
                break;
            case 1069173657:
                if (cache.equals("render_cache")) {
                    this.c.LIZIZ++;
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
    }

    public /* synthetic */ C590460Mz3(String str, int i) {
        this((IECLynxCard) null, (i & 2) != 0 ? "ec_lynx_card" : str);
    }

    public C590460Mz3(IECLynxCard iECLynxCard, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = iECLynxCard;
        this.b = name;
        this.c = new C587150Mti(0);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
        IECLynxCard iECLynxCard = this.a;
        if (iECLynxCard != null) {
            iECLynxCard.onLoadFailed(str);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(" onLoadFailed, type:");
        sb.append(type);
        sb.append(" code:");
        sb.append(num);
        sb.append(" msg:");
        sb.append(str);
        ECMallLogUtil.LIZIZ(c591980N3p, StringBuilderCache.release(sb));
    }
}
