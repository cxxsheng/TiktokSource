package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0rpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607790rpe extends C1607830rpi {
    public final Context LIZ;
    public final InterfaceC1607890rpo LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public OverScrollRecyclerView LJ;
    public C1607930rps LJFF;
    public final C849740XEz LJI = new C849740XEz();
    public InterfaceC1607800rpf LJII;
    public AbstractC1607590rpK LJIIIIZZ;

    public final void LIZIZ() {
        DataCenter widgetDataCenter;
        List<VSMsgBoardDress> listLIZJ;
        List<?> mutableList;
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
                str2 = "主题皮肤";
            } else if (c1607840rpjLJIIIIZZ != null && (dressListTextConfigLIZIZ = c1607840rpjLJIIIIZZ.LIZIZ()) != null) {
                str2 = dressListTextConfigLIZIZ.dressTitle;
            }
            textView.setText(str2);
        }
        if (c1607840rpjLJIIIIZZ != null && (listLIZJ = c1607840rpjLJIIIIZZ.LIZJ()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ)) != null) {
            C849740XEz c849740XEz = this.LJI;
            c849740XEz.a = mutableList;
            c849740XEz.notifyDataSetChanged();
        }
    }

    public C1607790rpe(Context context, InterfaceC1607890rpo interfaceC1607890rpo) {
        this.LIZ = context;
        this.LIZIZ = interfaceC1607890rpo;
    }
}
