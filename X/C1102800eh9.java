package X;

import Y.AObjectS329S0100000_40;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102800eh9 {
    public final Function1<Boolean, Unit> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public C1102800eh9(AObjectS329S0100000_40 visibleChangeListener) {
        Intrinsics.checkNotNullParameter(visibleChangeListener, "visibleChangeListener");
        this.LIZ = visibleChangeListener;
    }

    public final void LIZ(boolean z) {
        if (!this.LIZJ || z == this.LIZIZ) {
            return;
        }
        this.LIZIZ = z;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1102640egt interfaceC1102640egt = (InterfaceC1102640egt) obj;
        boolean z2 = false;
        if (interfaceC1102640egt != null && interfaceC1102640egt.LJII()) {
            z2 = true;
        }
        if (z2) {
            boolean z3 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVisibleToUserChanged:");
            sb2.append(z3);
            ALog.d("FeedFollowFragmentVisibleHelper", StringBuilderCache.release(sb2));
            Function1<Boolean, Unit> function1 = this.LIZ;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z3));
                return;
            }
            return;
        }
        ALog.d("FeedFollowFragmentVisibleHelper", "not in follow page");
    }
}
