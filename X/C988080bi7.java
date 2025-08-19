package X;

import android.util.Range;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bi7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988080bi7 extends C986790bg2 implements InterfaceC988090bi8, InterfaceC988140biD {
    @Override // X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988140biD) {
                ((InterfaceC988140biD) interfaceC986800bg3).onViewAttachedToWindow();
            }
        }
    }

    @Override // X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988140biD) {
                ((InterfaceC988140biD) interfaceC986800bg3).onViewDetachedFromWindow();
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void LIZ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).LIZ(contextState);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).onCardGone(contextState);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void LIZJ(long j, NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).LIZJ(j, contextState);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).onCardDisplay(contextState, cardCallback);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).onCardDisplayRange(contextState, range);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).onCardInvisiblePercent(contextState, f);
            }
        }
    }

    @Override // X.InterfaceC988090bi8
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC988090bi8) {
                ((InterfaceC988090bi8) interfaceC986800bg3).onCardVisiblePercent(contextState, f);
            }
        }
    }
}
