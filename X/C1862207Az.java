package X;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.ui.AudienceLiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.ui.LandscapeTopMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1862207Az {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public List<ExtendedToolbarButton> LIZLLL;
    public List<? extends ToolbarButton> LJ;
    public List<? extends ToolbarButton> LJFF;

    public final Dialog LIZ() {
        Context context = this.LIZ;
        boolean z = this.LIZIZ;
        boolean z2 = this.LIZJ;
        AbstractC18532077n layoutStrategy = C18527077i.LIZ(Panel.MORE);
        List arrayList = this.LIZLLL;
        List<? extends ToolbarButton> stableAreaStateConfigList = this.LJ;
        List arrayList2 = this.LJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutStrategy, "layoutStrategy");
        Intrinsics.checkNotNullParameter(stableAreaStateConfigList, "stableAreaStateConfigList");
        if (z2) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            return new LandscapeTopMoreDialog(context, arrayList, stableAreaStateConfigList);
        }
        if (z) {
            return new LiveToolbarMoreDialog(context, stableAreaStateConfigList, layoutStrategy, z2);
        }
        if (AnonymousClass0799.LIZ.getValue().booleanValue()) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            return new AudienceLiveToolbarMoreDialog(context, arrayList, stableAreaStateConfigList, arrayList2);
        }
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        return new LiveToolbarMoreDialog(context, (List<ToolbarButton>) stableAreaStateConfigList, (List<ToolbarButton>) arrayList2, layoutStrategy, z2);
    }

    public C1862207Az(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LJ = new ArrayList();
    }
}
