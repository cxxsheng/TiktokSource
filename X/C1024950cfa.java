package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0cfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024950cfa {
    public final Function1<Boolean, Unit> LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZ(boolean z) {
        if (!this.LIZLLL || z == this.LIZJ) {
            return;
        }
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
        if (interfaceC1102640egt != null && interfaceC1102640egt.LJI()) {
            z2 = true;
        }
        if (z2) {
            this.LIZJ = z;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVisibleToUserChanged:");
            sb2.append(z);
            ALog.d("FragmentVisibleHelper", StringBuilderCache.release(sb2));
            Function1<Boolean, Unit> function1 = this.LIZ;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
            Function1<Boolean, Unit> function12 = this.LIZIZ;
            if (function12 != null) {
                function12.invoke(Boolean.valueOf(z));
                return;
            }
            return;
        }
        ALog.d("FragmentVisibleHelper", "setVisibleToUser check error");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1024950cfa(Function1<? super Boolean, Unit> visibleChangeListener, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(visibleChangeListener, "visibleChangeListener");
        this.LIZ = visibleChangeListener;
        this.LIZIZ = function1;
    }
}
