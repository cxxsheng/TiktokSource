package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.closefriends.colorring.im.ImColorRingActionDelegate;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853440yDr implements InterfaceC1759500vmL {
    public final int LIZ;
    public final ColorRingView LIZIZ;
    public InterfaceC1853100yDJ LIZJ;
    public ImColorRingActionDelegate LIZLLL;
    public C1853170yDQ LJ = new C1853170yDQ(false, "");
    public Function2<? super String, ? super Boolean, Unit> LJFF;

    @Override // X.InterfaceC1759500vmL
    public final void unbind() {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        C1853170yDQ c1853170yDQ = new C1853170yDQ(false, "");
        this.LJ = c1853170yDQ;
        ImColorRingActionDelegate imColorRingActionDelegate = this.LIZLLL;
        if (imColorRingActionDelegate != null) {
            imColorRingActionDelegate.LIZ(this.LIZIZ, c1853170yDQ, this.LIZ);
        }
        if (!C1853050yDE.LIZ() && (interfaceC1853100yDJ = this.LIZJ) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    @Override // X.InterfaceC1759500vmL
    public final void LIZIZ(Function2<? super String, ? super Boolean, Unit> function2) {
        this.LJFF = function2;
    }

    public C1853440yDr(ViewStub viewStub, int i) {
        View viewInflate;
        this.LIZ = i;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d261a);
        }
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.LIZIZ = viewInflate instanceof ColorRingView ? (ColorRingView) viewInflate : null;
    }

    @Override // X.InterfaceC1759500vmL
    public final void LIZ(String str, boolean z, float f, float f2, Map<String, ? extends Object> map) {
        String str2;
        C1406140maP c1406140maP;
        C1406140maP c1406140maP2;
        Context context;
        Object obj = null;
        if (this.LIZJ == null) {
            ColorRingView colorRingView = this.LIZIZ;
            if (colorRingView != null) {
                context = colorRingView.getContext();
            } else {
                context = null;
            }
            InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = C1853500yDx.LIZIZ.LJIIL(C1853490yDw.LIZ(context), ColorRingScene.IM_SEARCH_PAGE);
            this.LIZJ = interfaceC1853100yDJLJIIL;
            if (interfaceC1853100yDJLJIIL != null) {
                interfaceC1853100yDJLJIIL.LIZJ(this.LIZIZ, Boolean.FALSE);
            }
            InterfaceC1853100yDJ interfaceC1853100yDJ = this.LIZJ;
            if (interfaceC1853100yDJ != null) {
                interfaceC1853100yDJ.LIZ(new InterfaceC1853200yDT() { // from class: X.0yDv
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZIZ(C1853130yDM info, int i) {
                        Intrinsics.checkNotNullParameter(info, "info");
                    }

                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z2, C1853130yDM info, ColorRingChangeReason reason) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("colorRing onChange call newVisible = ");
                        sb.append(z2);
                        sb.append(", info = ");
                        sb.append(info);
                        sb.append(", globalInfo = ");
                        sb.append(this.LIZ.LJ);
                        ALog.i("ImSearchColorRingCompatible", StringBuilderCache.release(sb));
                    }
                });
            }
            this.LIZLLL = new ImColorRingActionDelegate(this.LIZJ, new C1406140maP("message_cell_circle", "message", "message_cell"));
        }
        this.LJ = new C1853170yDQ(z, str);
        if (map != null) {
            obj = map.get("enter_from");
        }
        if ((obj instanceof String) && (str2 = (String) obj) != null) {
            ImColorRingActionDelegate imColorRingActionDelegate = this.LIZLLL;
            if (imColorRingActionDelegate != null && (c1406140maP2 = imColorRingActionDelegate.LIZIZ) != null) {
                c1406140maP2.LIZ = str2;
            }
            ImColorRingActionDelegate imColorRingActionDelegate2 = this.LIZLLL;
            if (imColorRingActionDelegate2 != null && (c1406140maP = imColorRingActionDelegate2.LIZIZ) != null) {
                c1406140maP.LIZJ = str2;
            }
        }
        ImColorRingActionDelegate imColorRingActionDelegate3 = this.LIZLLL;
        if (imColorRingActionDelegate3 != null) {
            imColorRingActionDelegate3.LIZ(this.LIZIZ, this.LJ, this.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind call info = ");
        sb.append(this.LJ);
        ALog.i("ImSearchColorRingCompatible", StringBuilderCache.release(sb));
    }
}
