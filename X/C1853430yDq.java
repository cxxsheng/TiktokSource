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
import com.ss.android.ugc.aweme.im.IMProxy;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853430yDq implements InterfaceC1759500vmL {
    public final int LIZ;
    public final ColorRingView LIZIZ;
    public InterfaceC1853100yDJ LIZJ;
    public ImColorRingActionDelegate LIZLLL;
    public C1853130yDM LJ = new C1853130yDM("", 6);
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
        if (!C1853050yDE.LIZ() && (interfaceC1853100yDJ = this.LIZJ) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    @Override // X.InterfaceC1759500vmL
    public final void LIZIZ(Function2<? super String, ? super Boolean, Unit> function2) {
        this.LJFF = function2;
    }

    public C1853430yDq(ViewStub viewStub, int i) {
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
            InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = C1853500yDx.LIZIZ.LJIIL(C1853490yDw.LIZ(context), ColorRingScene.IM_CHAT_TITLE);
            this.LIZJ = interfaceC1853100yDJLJIIL;
            if (interfaceC1853100yDJLJIIL != null) {
                interfaceC1853100yDJLJIIL.LIZJ(this.LIZIZ, Boolean.FALSE);
            }
            InterfaceC1853100yDJ interfaceC1853100yDJ = this.LIZJ;
            if (interfaceC1853100yDJ != null) {
                interfaceC1853100yDJ.LIZ(new InterfaceC1853200yDT() { // from class: X.0yDt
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
                        sb.append(", localInfo = ");
                        sb.append(info);
                        sb.append(", globalInfo = ");
                        sb.append(this.LIZ.LJ);
                        ALog.i("ImSingleChatTitleColorRingCompatible", StringBuilderCache.release(sb));
                        Function2<? super String, ? super Boolean, Unit> function2 = this.LIZ.LJFF;
                        if (function2 != null) {
                            String str2 = info.LIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            function2.invoke(str2, Boolean.valueOf(z2));
                        }
                        if (z2) {
                            C1853430yDq c1853430yDq = this.LIZ;
                            c1853430yDq.getClass();
                            IMProxy.get().getContactService().LJJJJZI(c1853430yDq.LJ.LIZ, "", "ImSingleChatTitleColorRingCompatible-QueryUser", false, AFLambdaS387S0000000_29.get$arr$(40));
                        }
                    }
                });
            }
            this.LIZLLL = new ImColorRingActionDelegate(this.LIZJ, new C1406140maP("chat_circle", "chat", "chat"));
        }
        C1853180yDR c1853180yDR = new C1853180yDR(z, str, f, f2);
        this.LJ = c1853180yDR;
        ImColorRingActionDelegate imColorRingActionDelegate = this.LIZLLL;
        if (imColorRingActionDelegate != null) {
            imColorRingActionDelegate.LIZ(this.LIZIZ, c1853180yDR, this.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind call info = ");
        sb.append(this.LJ);
        ALog.i("ImSingleChatTitleColorRingCompatible", StringBuilderCache.release(sb));
    }
}
