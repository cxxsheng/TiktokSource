package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element;

import X.C07DW;
import X.C1824306yU;
import X.C1867907De;
import X.InterfaceC1822806yF;
import X.InterfaceC1825806yj;
import X.InterfaceC1868607Dl;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes34.dex */
public abstract class SingleLineScrollElement extends BaseElement<C1867907De> {
    public final InterfaceC1822806yF LIZJ;
    public final ComposePool<Integer, C07DW> LIZLLL;
    public ViewGroup LJ;

    @Override // X.C07DV
    public final void LJFF() {
    }

    @Override // X.InterfaceC1868607Dl
    public final void onRecycle() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
    public final Integer LJII() {
        return Integer.valueOf(R.layout.__res_0x7f0d42a2);
    }

    @Override // X.C07DV
    public final void release() {
        Sequence<View> sequenceLJII;
        Sequence sequenceMapNotNull;
        this.LIZLLL.LIZIZ(AFLambdaS355S0000000_3.get$arr$(408));
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceLJII, AFLambdaS355S0000000_3.get$arr$(409))) != null) {
            Iterator it = sequenceMapNotNull.iterator();
            while (it.hasNext()) {
                ((C07DW) it.next()).release();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLineScrollElement(InterfaceC1822806yF session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZJ = session;
        this.LIZLLL = new ComposePool<>(30);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
    public void LJIIIIZZ(View elementView) {
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(elementView, R.id.pbt);
    }

    @Override // X.C07DV
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public void LIZJ(C1867907De model) {
        InterfaceC1868607Dl interfaceC1868607Dl;
        Intrinsics.checkNotNullParameter(model, "model");
        ViewGroup viewGroup = this.LJ;
        if (viewGroup == null) {
            return;
        }
        Sequence<View> sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        Iterator<View> it = sequenceLJII.iterator();
        while (it.hasNext()) {
            Object tag = it.next().getTag(R.id._1am_res_0x7f0ab1da);
            if ((tag instanceof C07DW) && (interfaceC1868607Dl = (InterfaceC1868607Dl) tag) != null) {
                ComposePool.LIZJ(this.LIZLLL, interfaceC1868607Dl);
            }
        }
        Iterator it2 = model.LIZIZ.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1825806yj interfaceC1825806yj = (InterfaceC1825806yj) next;
            C07DW c07dw = (C07DW) this.LIZLLL.LIZ(Integer.valueOf(interfaceC1825806yj.getButton().h));
            C07DW c1824306yU = c07dw;
            if (c07dw == null) {
                InterfaceC1822806yF session = this.LIZJ;
                Intrinsics.checkNotNullParameter(session, "session");
                c1824306yU = new C1824306yU(session, interfaceC1825806yj);
            }
            View itemView = c1824306yU.getItemView();
            if (itemView == null) {
                itemView = c1824306yU.LIZ(viewGroup, interfaceC1825806yj.getButton());
                itemView.setTag(R.id._1am_res_0x7f0ab1da, c1824306yU);
            }
            c1824306yU.LIZLLL(interfaceC1825806yj, itemView, i);
            viewGroup.addView(itemView);
            i = i2;
        }
    }
}
