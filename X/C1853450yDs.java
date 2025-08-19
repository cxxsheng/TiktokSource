package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.closefriends.colorring.im.ImColorRingActionDelegate;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853450yDs implements InterfaceC1759500vmL {
    public final int LIZ;
    public final ColorRingView LIZIZ;
    public InterfaceC1853100yDJ LIZJ;
    public ImColorRingActionDelegate LIZLLL;
    public C1853180yDR LJ = new C1853180yDR(false, "");
    public Function2<? super String, ? super Boolean, Unit> LJFF;

    @Override // X.InterfaceC1759500vmL
    public final void unbind() {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        C1853180yDR c1853180yDR = new C1853180yDR(false, "");
        this.LJ = c1853180yDR;
        ImColorRingActionDelegate imColorRingActionDelegate = this.LIZLLL;
        if (imColorRingActionDelegate != null) {
            imColorRingActionDelegate.LIZ(this.LIZIZ, c1853180yDR, this.LIZ);
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind call info = ");
        sb.append(this.LJ);
        socialLog.LIZLLL("ImSessionColorRingCompatible", StringBuilderCache.release(sb));
        if (!C1853050yDE.LIZ() && (interfaceC1853100yDJ = this.LIZJ) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    @Override // X.InterfaceC1759500vmL
    public final void LIZIZ(Function2<? super String, ? super Boolean, Unit> function2) {
        this.LJFF = function2;
    }

    public C1853450yDs(ViewStub viewStub, int i) {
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
        Context context;
        if (this.LIZJ == null) {
            ColorRingView colorRingView = this.LIZIZ;
            if (colorRingView != null) {
                context = colorRingView.getContext();
            } else {
                context = null;
            }
            InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = C1853500yDx.LIZIZ.LJIIL(C1853490yDw.LIZ(context), ColorRingScene.IM_SESSION_PAGE);
            this.LIZJ = interfaceC1853100yDJLJIIL;
            if (interfaceC1853100yDJLJIIL != null) {
                interfaceC1853100yDJLJIIL.LIZJ(this.LIZIZ, Boolean.FALSE);
            }
            InterfaceC1853100yDJ interfaceC1853100yDJ = this.LIZJ;
            if (interfaceC1853100yDJ != null) {
                interfaceC1853100yDJ.LIZ(new InterfaceC1853200yDT() { // from class: X.0yDu
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZIZ(C1853130yDM info, int i) {
                        Intrinsics.checkNotNullParameter(info, "info");
                    }

                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z2, C1853130yDM info, ColorRingChangeReason reason) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        SocialLog socialLog = SocialLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("colorRing onChange call newVisible = ");
                        sb.append(z2);
                        sb.append(", info = ");
                        sb.append(info);
                        sb.append(", globalInfo = ");
                        sb.append(this.LIZ.LJ);
                        socialLog.LIZLLL("ImSessionColorRingCompatible", StringBuilderCache.release(sb));
                    }
                });
            }
            this.LIZLLL = new ImColorRingActionDelegate(this.LIZJ, new C1406140maP("message_cell_circle", "message", "message_cell"));
        }
        C1853180yDR c1853180yDR = new C1853180yDR(z, str);
        this.LJ = c1853180yDR;
        ImColorRingActionDelegate imColorRingActionDelegate = this.LIZLLL;
        if (imColorRingActionDelegate != null) {
            imColorRingActionDelegate.LIZ(this.LIZIZ, c1853180yDR, this.LIZ);
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind call info = ");
        sb.append(this.LJ);
        socialLog.LIZLLL("ImSessionColorRingCompatible", StringBuilderCache.release(sb));
    }
}
