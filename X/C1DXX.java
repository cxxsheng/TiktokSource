package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DXX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXX extends AbstractC1040350d4Q<C961340b0z> {
    public ViewStub LJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        C961340b0z state = (C961340b0z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        ViewStub viewStub = this.LJI;
        if (viewStub != null) {
            viewStub.setVisibility(state.LIZ);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        String str;
        String str2;
        C1DXT c1dxtLIZ;
        JSONObject jSONObject = null;
        if (!(obj instanceof Aweme)) {
            return null;
        }
        C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
        if (c1dxtLIZ2 != null) {
            str = c1dxtLIZ2.LJIJI;
        } else {
            str = null;
        }
        C1DXT c1dxtLIZ3 = C1DXD.LIZ(this);
        if (c1dxtLIZ3 != null) {
            str2 = c1dxtLIZ3.LJIJJ;
        } else {
            str2 = null;
        }
        int i = 8;
        if (!TextUtils.isEmpty(str)) {
            Aweme aweme = (Aweme) obj;
            if (TextUtils.equals(str, aweme.getAid()) && !TextUtils.isEmpty(str2) && ((c1dxtLIZ = C1DXD.LIZ(this)) == null || !c1dxtLIZ.LJJIII(aweme))) {
                if (Intrinsics.areEqual(str2, "related_video")) {
                    ViewStub viewStub = this.LJI;
                    if (viewStub != null) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d2b52);
                    }
                    if (TextUtils.equals("related_video", str2)) {
                        HashMap map = new HashMap();
                        map.put("enter_from", "others_homepage");
                        map.put("to_user_id", aweme.getAuthorUid());
                        map.put("area", UGCMonitor.TYPE_VIDEO);
                        ProfileMobEvent.Name name = ProfileMobEvent.Name.search_related_anchor_show;
                        C1DXT c1dxtLIZ4 = C1DXD.LIZ(this);
                        if (c1dxtLIZ4 != null) {
                            jSONObject = c1dxtLIZ4.LJIJJLI;
                        }
                        ProfileMobEvent.LIZJ(name, map, jSONObject);
                    }
                    i = 0;
                }
                return new C961340b0z(i);
            }
        }
        return new C961340b0z(8);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJI = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vv6);
    }
}
