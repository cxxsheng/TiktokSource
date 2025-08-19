package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1467670oBe extends MiniGameContext {
    public InterfaceC1468110oCM l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3382m;

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public final boolean LIZLLL() {
        return this.f3382m;
    }

    @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJI() {
        OpenPlatformContext openPlatformContextLIZ;
        InterfaceC1468110oCM interfaceC1468110oCM;
        super.LJI();
        InterfaceC1468110oCM interfaceC1468110oCM2 = this.l;
        if (interfaceC1468110oCM2 != null) {
            openPlatformContextLIZ = interfaceC1468110oCM2.LIZ();
        } else {
            openPlatformContextLIZ = null;
        }
        if (Intrinsics.areEqual(openPlatformContextLIZ, this) && (interfaceC1468110oCM = this.l) != null) {
            interfaceC1468110oCM.LIZIZ(null);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJFF() {
        super.LJFF();
        OpenPlatformMgAnchorServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformMgAnchorServiceImpl.diComponent;
        c1469280oEF.getClass();
        InterfaceC1468110oCM interfaceC1468110oCM = c1469280oEF.LIZ.LJ.get();
        this.l = interfaceC1468110oCM;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.LIZIZ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1467670oBe(Context context, ViewGroup viewGroup, DataCenter dataCenter) {
        super(context, viewGroup, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3382m = true;
    }
}
