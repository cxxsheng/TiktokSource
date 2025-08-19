package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607780rpd extends C1607830rpi {
    public final Context LIZ;
    public final InterfaceC1607880rpn LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public final C849740XEz LJ;
    public OverScrollRecyclerView LJFF;
    public C1607920rpr LJI;
    public InterfaceC1607800rpf LJII;
    public AbstractC1607590rpK LJIIIIZZ;

    public final void LIZIZ() {
        DataCenter widgetDataCenter;
        List<VSMsgBoardDress> listLIZ;
        List mutableList;
        String str;
        DressListTextConfig dressListTextConfigLIZIZ;
        DressListTextConfig dressListTextConfigLIZIZ2;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        AbstractC1607590rpK abstractC1607590rpK = this.LJIIIIZZ;
        String str2 = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        C1607840rpj c1607840rpjLJIIIIZZ = C1607570rpI.LJIIIIZZ(widgetDataCenter);
        TextView textView = this.LIZLLL;
        if (textView != null) {
            if (c1607840rpjLJIIIIZZ != null && (dressListTextConfigLIZIZ2 = c1607840rpjLJIIIIZZ.LIZIZ()) != null) {
                str = dressListTextConfigLIZIZ2.badgeTitle;
            } else {
                str = null;
            }
            if (C1020003s3.LIZIZ(str)) {
                str2 = "专属勋章";
            } else if (c1607840rpjLJIIIIZZ != null && (dressListTextConfigLIZIZ = c1607840rpjLJIIIIZZ.LIZIZ()) != null) {
                str2 = dressListTextConfigLIZIZ.badgeTitle;
            }
            textView.setText(str2);
        }
        ArrayList arrayList = new ArrayList();
        if (c1607840rpjLJIIIIZZ != null && (listLIZ = c1607840rpjLJIIIIZZ.LIZ()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) != null) {
            arrayList.addAll(mutableList);
        }
        C849740XEz c849740XEz = this.LJ;
        c849740XEz.a = arrayList;
        c849740XEz.notifyDataSetChanged();
    }

    public C1607780rpd(Context context, InterfaceC1607880rpn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = context;
        this.LIZIZ = listener;
        this.LJ = new C849740XEz();
    }
}
