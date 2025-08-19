package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ui;

import X.C04TP;
import X.C078V;
import X.C07C2;
import X.C07C4;
import X.C07C6;
import X.C07DN;
import X.C07DU;
import X.C07DV;
import X.C18561078q;
import X.C1867707Dc;
import X.C1871807Er;
import X.InterfaceC1822606yD;
import X.InterfaceC1822806yF;
import X.InterfaceC1825806yj;
import X.InterfaceC1864807Bz;
import X.InterfaceC1867507Da;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.PanelElementProvider;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes34.dex */
public abstract class PanelComposer implements InterfaceC1864807Bz {
    public final DataCenter LIZ;
    public InterfaceC1822806yF LIZLLL;
    public ViewGroup LJI;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 287));
    public final List<C07DV<InterfaceC1867507Da<Object>>> LIZJ = new ArrayList();
    public final C07DU LJ = new ComposePool<ElementType, C07DV<InterfaceC1867507Da<Object>>>() { // from class: X.07DU
        {
            Integer num = 16;
            int iIntValue = num != null ? num.intValue() : 16;
        }
    };
    public final PanelElementProvider LJFF = PanelElementProvider.LIZ;
    public final TreeSet<RedDotDelegate> LJII = new TreeSet<>();

    public abstract C07DN LJ();

    @Override // X.InterfaceC1864807Bz
    public final C07C2<Object> LIZIZ() {
        return (C07C2) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1864807Bz
    public final void release() {
        DataCenter dataCenter;
        LIZIZ(AFLambdaS355S0000000_3.get$arr$(410));
        ArrayList arrayList = (ArrayList) this.LIZJ;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C07DV) it.next()).release();
        }
        arrayList.clear();
        MorePanelDynamicControllerViewModel.Companion companion = MorePanelDynamicControllerViewModel.w;
        InterfaceC1822806yF interfaceC1822806yF = this.LIZLLL;
        if (interfaceC1822806yF != null) {
            dataCenter = interfaceC1822806yF.getDataCenter();
        } else {
            dataCenter = null;
        }
        C07C4 c07c4 = (C07C4) companion.getInstance(dataCenter);
        if (c07c4 != null) {
            c07c4.eO0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.07DU] */
    public PanelComposer(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }

    @Override // X.InterfaceC1864807Bz
    public void LIZJ(InterfaceC1822806yF session) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        boolean zIsAnchor;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = session;
        this.LJI = (ViewGroup) session.LIZIZ(R.id.o2i);
        if (C18561078q.LIZIZ()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -15329245;
        }
        InterfaceC1822806yF interfaceC1822806yF = this.LIZLLL;
        boolean zIsPortrait = true;
        if (interfaceC1822806yF != null && (dataCenter = interfaceC1822806yF.getDataCenter()) != null) {
            zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
        } else {
            zIsAnchor = true;
        }
        DataCenter dataCenter2 = this.LIZ;
        if (dataCenter2 != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter2, true);
        }
        if (C04TP.LIZ(zIsAnchor, zIsPortrait)) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
        }
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    @Override // X.InterfaceC1864807Bz
    public final void LIZLLL(ArrayList<? extends InterfaceC1822606yD> buttons) {
        C1867707Dc c1867707DcLIZ;
        ArrayList<InterfaceC1867507Da<Object>> arrayList;
        boolean zIsAnchor;
        View viewLIZIZ;
        Sequence<View> sequenceLJII;
        Sequence sequenceMapNotNull;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        InterfaceC1822806yF interfaceC1822806yF = this.LIZLLL;
        if (interfaceC1822806yF != null && (c1867707DcLIZ = LIZIZ().LIZ(buttons)) != null && (arrayList = c1867707DcLIZ.LIZ) != null) {
            C078V c078vYd = null;
            if (!arrayList.isEmpty()) {
                InterfaceC1822806yF interfaceC1822806yF2 = this.LIZLLL;
                if (interfaceC1822806yF2 != null && (dataCenter = interfaceC1822806yF2.getDataCenter()) != null) {
                    zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
                } else {
                    zIsAnchor = true;
                }
                if (C07C6.LIZ(zIsAnchor)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<InterfaceC1867507Da<Object>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList2, it.next().getChildren());
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (next instanceof InterfaceC1825806yj) {
                            arrayList3.add(next);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        this.LJII.clear();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((InterfaceC1825806yj) it3.next()).getButton().a);
                        }
                        InterfaceC1822806yF interfaceC1822806yF3 = this.LIZLLL;
                        if (interfaceC1822806yF3 != null) {
                            c078vYd = interfaceC1822806yF3.Yd();
                        }
                        RedDotHelper.LIZIZ(arrayList4, c078vYd, this.LJII);
                    }
                }
                ArrayList arrayList5 = (ArrayList) this.LIZJ;
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    C07DV c07dv = (C07DV) it4.next();
                    ComposePool.LIZJ(this.LJ, c07dv);
                    View viewLJJLIIIJLLLLLLLZ = c07dv.LJJLIIIJLLLLLLLZ();
                    if (viewLJJLIIIJLLLLLLLZ != null) {
                        ViewGroup viewGroup = this.LJI;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJLIIIJLLLLLLLZ);
                        }
                        c07dv.LJFF();
                    }
                }
                arrayList5.clear();
                ViewGroup viewGroup2 = this.LJI;
                if (viewGroup2 != null && viewGroup2.getChildCount() > 0 && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup2)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceLJII, new ALambdaS887S0100000_3(this, 634))) != null) {
                    SequencesKt___SequencesKt.onEach(sequenceMapNotNull, new PanelComposer$resetPanel$4(this));
                }
                Iterator<InterfaceC1867507Da<Object>> it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    InterfaceC1867507Da<Object> elementModel = it5.next();
                    Intrinsics.checkNotNullParameter(elementModel, "elementModel");
                    C07DV<? extends InterfaceC1867507Da<Object>> c07dvLIZ = LIZ(elementModel.getElementType());
                    if (c07dvLIZ == null) {
                        c07dvLIZ = this.LJFF.LIZ(new C1871807Er(elementModel.getElementType(), interfaceC1822806yF));
                        Intrinsics.checkNotNullParameter(c07dvLIZ, "<this>");
                    }
                    ((ArrayList) this.LIZJ).add(c07dvLIZ);
                    ViewGroup viewGroup3 = this.LJI;
                    if (viewGroup3 != null && (viewLIZIZ = c07dvLIZ.LIZIZ(viewGroup3)) != null) {
                        viewLIZIZ.setTag(R.id._1an_res_0x7f0ab1db, c07dvLIZ);
                    }
                    c07dvLIZ.LIZJ(elementModel);
                }
            }
        }
    }
}
