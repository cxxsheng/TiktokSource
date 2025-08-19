package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070B, reason: invalid class name */
/* loaded from: classes34.dex */
public class C070B extends AnonymousClass0709 {
    public final String d;
    public Episode e;
    public String f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0708] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r19) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C070B.onClick(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C070B(Context mContext, String str) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.d = str;
    }

    @Override // X.C078W
    public void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        C1678306aw value;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = dataCenter;
        String str = this.d;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1140094085) {
                if (iHashCode != 3357525) {
                    if (iHashCode != 116576946 || !str.equals("top_right")) {
                        return;
                    }
                } else {
                    if (!str.equals("more")) {
                        return;
                    }
                    C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
                    HashMap map = new HashMap();
                    String str2 = this.d;
                    if (str2 != null) {
                        map.put("vs_scene_source", str2);
                    }
                    c1721806hxLIZ.LIZLLL("share_button_show", map, new Object[0]);
                    return;
                }
            } else if (!str.equals("toolbar")) {
                return;
            }
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ == null || (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) == null || (value = interfaceC1702406epBl1.getValue()) == null) {
                return;
            }
            HashMap map2 = new HashMap();
            String str3 = this.d;
            if (str3 != null) {
                map2.put("vs_scene_source", str3);
            }
            value.LIZ("share_button_show", map2);
        }
    }
}
