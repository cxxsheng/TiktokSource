package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sE1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622900sE1 {
    public static final C1888507Lc LIZ(IToolbarControllerMessage iToolbarControllerMessage) {
        Intrinsics.checkNotNullParameter(iToolbarControllerMessage, "<this>");
        C1888507Lc c1888507Lc = new C1888507Lc();
        c1888507Lc.LIZ = iToolbarControllerMessage.getComponentType();
        String str = "";
        if (!TextUtils.isEmpty(iToolbarControllerMessage.getText())) {
            String text = iToolbarControllerMessage.getText();
            if (text == null) {
                text = "";
            }
            c1888507Lc.LIZIZ = text;
        }
        if (!TextUtils.isEmpty(iToolbarControllerMessage.getSchema())) {
            String schema = iToolbarControllerMessage.getSchema();
            if (schema == null) {
                schema = "";
            }
            c1888507Lc.LJ = schema;
        }
        c1888507Lc.LIZJ = iToolbarControllerMessage.getIcon();
        String extraData = iToolbarControllerMessage.getExtraData();
        if (extraData != null) {
            str = extraData;
        }
        c1888507Lc.LIZLLL = str;
        c1888507Lc.LJFF = iToolbarControllerMessage.getGroupId();
        c1888507Lc.LJIIJJI.LIZIZ = true;
        c1888507Lc.LJI = (int) iToolbarControllerMessage.getShowType();
        return c1888507Lc;
    }

    public static final ToolbarButton LIZIZ(C1888507Lc c1888507Lc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(c1888507Lc, "<this>");
        return C1941007cD.LIZ(c1888507Lc.LIZ, z, z2);
    }
}
