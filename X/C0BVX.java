package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BVX, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BVX implements InterfaceC300900Bk5 {
    public final PanelItemSymbol LIZ;
    public View LIZIZ;
    public C1578470r4M LIZJ;
    public C06R7 LIZLLL;

    public abstract int LJ();

    @Override // X.InterfaceC300900Bk5
    public void onDestroyView() {
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC300900Bk5
    public final PanelItemSymbol LIZ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        IBaseLiveMessage iBaseLiveMessage;
        C1578470r4M c1578470r4M = this.LIZJ;
        if (c1578470r4M != null) {
            iBaseLiveMessage = c1578470r4M.LIZ;
        } else {
            iBaseLiveMessage = null;
        }
        if (iBaseLiveMessage instanceof InterfaceC1586800rHn) {
            return "reply";
        }
        return "create";
    }

    public C0BVX(PanelItemSymbol symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.LIZ = symbol;
    }

    @Override // X.InterfaceC300900Bk5
    public final View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZIZ == null) {
            View viewInflate = LayoutInflater.from(context).inflate(LJ(), (ViewGroup) null);
            this.LIZIZ = viewInflate;
            if (viewInflate != null) {
                viewInflate.setTag(this.LIZ);
            }
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    @Override // X.InterfaceC300900Bk5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r9) {
        /*
            r8 = this;
            java.lang.String r1 = r8.LIZLLL()
            java.lang.String r0 = "event_user_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol r0 = r8.LIZ
            long r2 = r0.getId()
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r4 = 0
            r1 = 3
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r0, r4, r1)
            if (r0 == 0) goto L37
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L37
        L33:
            X.C0BVZ.LIZ(r0, r2, r7)
            return
        L37:
            r0 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BVX.onClick(android.view.View):void");
    }

    @Override // X.InterfaceC300900Bk5
    public void LIZIZ(C1578470r4M event, C06R7 bridge) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LIZJ = event;
        this.LIZLLL = bridge;
    }
}
