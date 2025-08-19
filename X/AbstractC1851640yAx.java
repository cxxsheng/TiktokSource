package X;

import X.InterfaceC1852260yBx;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LongPressConfData;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1851640yAx<S extends InterfaceC1852260yBx> extends SkylightVHComponent<S> {
    public C1850490y96 LJIIJJI;

    @Override // X.AbstractC1852350yC6
    public final void LJJJLIIL() {
        C1850490y96 c1850490y96 = this.LJIIJJI;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = true;
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJJLZIJ() {
        C1850490y96 c1850490y96 = this.LJIIJJI;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = false;
            c1850490y96.LIZLLL();
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        View view = LJJLIIIIJ();
        Intrinsics.checkNotNullParameter(view, "view");
        C1850490y96 c1850490y96 = new C1850490y96();
        c1850490y96.LIZIZ = view;
        this.LJIIJJI = c1850490y96;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    @Override // X.AbstractC1852350yC6
    public final void LJJLIL(C0BII c0bii) {
        Object obj;
        BaseInfo baseInfo;
        int type;
        List<LongPressConfData> listLJIILLIIL;
        int type2;
        InterfaceC1851930yBQ interfaceC1851930yBQLJI;
        T tLJIIIIZZ;
        String strLIZ;
        CharSequence charSequence;
        Object objValueOf;
        Pair<Boolean, String> pairLJJIJLIJ;
        C1852870yCw c1852870yCw;
        String strLJJ = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof BaseInfo) {
            baseInfo = (BaseInfo) obj;
        } else {
            baseInfo = null;
        }
        boolean z = false;
        if (baseInfo instanceof RecommendFriendsInfo) {
            C1850490y96 c1850490y96 = this.LJIIJJI;
            if (c1850490y96 != null) {
                c1850490y96.LIZ((RecommendFriendsInfo) baseInfo);
            }
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) baseInfo;
            if (recommendFriendsInfo == null) {
                IMLog.LIZIZ("SkylightBaseLongClickComponent", "obtainLongClickListener, info is null ");
                return;
            }
            InterfaceC1851850yBI interfaceC1851850yBI = (InterfaceC1851850yBI) LJJJZ(InterfaceC1851850yBI.class);
            if (interfaceC1851850yBI == null || (pairLJJIJLIJ = interfaceC1851850yBI.LJJIJLIJ(recommendFriendsInfo)) == null || recommendFriendsInfo.LJI() != 1 || !(LJJL() instanceof Activity)) {
                return;
            }
            ?? BooleanValue = pairLJJIJLIJ.getFirst().booleanValue();
            InterfaceC1851820yBF interfaceC1851820yBF = (InterfaceC1851820yBF) LJJJZ(InterfaceC1851820yBF.class);
            if (interfaceC1851820yBF != null) {
                if (BooleanValue > 0) {
                    z = true;
                }
                strLJJ = interfaceC1851820yBF.LJJ(recommendFriendsInfo, Boolean.valueOf(z));
            }
            C1850490y96 c1850490y962 = this.LJIIJJI;
            if (c1850490y962 == null) {
                return;
            }
            c1850490y962.LIZJ(LJJLIIIIJ(), strLJJ);
            return;
        }
        if (!(baseInfo instanceof IconInfo)) {
            return;
        }
        IconInfo iconInfo = (IconInfo) baseInfo;
        if (iconInfo != null) {
            type = iconInfo.LJJI();
        } else {
            type = TopWindowType.DEFAULT.getType();
        }
        AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(type);
        if (iconInfo != null) {
            listLJIILLIIL = iconInfo.LJIILLIIL();
            type2 = iconInfo.LJJI();
        } else {
            listLJIILLIIL = null;
            type2 = TopWindowType.DEFAULT.getType();
        }
        AbstractC1851800yBD abstractC1851800yBDLIZ2 = C1851400yAZ.LIZ(type2);
        ArrayList arrayList = new ArrayList();
        if (listLJIILLIIL != null) {
            for (LongPressConfData longPressConfData : listLJIILLIIL) {
                if (longPressConfData.LIZJ() != null && longPressConfData.LIZ() != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (abstractC1851800yBDLIZ2 != null) {
                        tLJIIIIZZ = abstractC1851800yBDLIZ2.LJIIIIZZ(longPressConfData.LJ(), longPressConfData.LIZLLL());
                    } else {
                        tLJIIIIZZ = 0;
                    }
                    objectRef.element = tLJIIIIZZ;
                    if (C3261018e.LIZ && longPressConfData.LJ() == 1 && ((charSequence = (CharSequence) objectRef.element) == null || charSequence.length() == 0)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://skylight/default_long_click_exit?version_id=");
                        Object objValueOf2 = "0";
                        if (iconInfo == null) {
                            objValueOf = "0";
                        } else {
                            objValueOf = Integer.valueOf(iconInfo.LJJIFFI());
                        }
                        sb.append(objValueOf);
                        sb.append("&type=");
                        if (iconInfo != null) {
                            objValueOf2 = Integer.valueOf(iconInfo.LJJI());
                        }
                        sb.append(objValueOf2);
                        objectRef.element = StringBuilderCache.release(sb);
                    }
                    if (C1865790yXm.LJIILJJIL() && longPressConfData.LIZIZ() != null) {
                        strLIZ = longPressConfData.LIZIZ();
                    } else {
                        strLIZ = longPressConfData.LIZ();
                    }
                    if (objectRef.element != 0) {
                        String strLIZJ = longPressConfData.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        arrayList.add(new C1853580yE5(strLIZJ, strLIZ, new ALambdaS113S0400000_36((AbstractC1851640yAx) this, (AbstractC1851640yAx<InterfaceC1852260yBx>) iconInfo, (IconInfo) abstractC1851800yBDLIZ2, (AbstractC1851800yBD) objectRef, (Ref.ObjectRef<String>) 4)));
                    }
                }
            }
        }
        if (!(!arrayList.isEmpty())) {
            return;
        }
        if (iconInfo != null && abstractC1851800yBDLIZ != null && (interfaceC1851930yBQLJI = abstractC1851800yBDLIZ.LJI()) != null) {
            interfaceC1851930yBQLJI.LIZJ(iconInfo);
        }
        AhaUtil.Companion.getClass();
        Hardware.LIZ.vibrate().getClass();
        C559490LqC.LIZIZ(25L);
        if (!(LJJL() instanceof Activity)) {
            return;
        }
        OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = new OnlineListLongPressPopupWindow(LJJL(), arrayList);
        onlineListLongPressPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(this) { // from class: X.0yBO
            public final /* synthetic */ AbstractC1851640yAx<InterfaceC1852260yBx> a;

            {
                this.a = this;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.a.getClass();
            }
        });
        onlineListLongPressPopupWindow.LIZLLL(LJJLIIIIJ());
    }
}
