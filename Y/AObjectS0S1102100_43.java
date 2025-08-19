package Y;

import X.C20867316eS;
import X.C20902916kC;
import X.C20939316q4;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS0S1102100_43 implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1102100_43 aObjectS0S1102100_43, Object obj) throws JSONException {
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = (AnchorLinkUserCenterV2) aObjectS0S1102100_43.l1;
        String str = aObjectS0S1102100_43.s0;
        long j = aObjectS0S1102100_43.j4;
        int i = aObjectS0S1102100_43.i2;
        int i2 = aObjectS0S1102100_43.i3;
        ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = (ExtraResponse) obj;
        Intrinsics.checkNotNull(extraResponse);
        anchorLinkUserCenterV2.LJJIJLIJ(str, extraResponse, C20867316eS.LIZ(j), i, i2, false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1102100_43 aObjectS0S1102100_43, Object obj) {
        C20902916kC c20902916kCLJJIII;
        ApiException apiException;
        MultiEnterRoomTracer multiEnterRoomTracerB0;
        long j = aObjectS0S1102100_43.j4;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = (AnchorLinkUserCenterV2) aObjectS0S1102100_43.l1;
        String str = aObjectS0S1102100_43.s0;
        int i = aObjectS0S1102100_43.i2;
        int i2 = aObjectS0S1102100_43.i3;
        Throwable th = (Throwable) obj;
        long jLIZ = C20867316eS.LIZ(j);
        InterfaceC20901816k1 interfaceC20901816k1 = anchorLinkUserCenterV2.LIZJ;
        if (interfaceC20901816k1 != null && (multiEnterRoomTracerB0 = interfaceC20901816k1.B0()) != null) {
            multiEnterRoomTracerB0.LIZIZ(jLIZ, str, anchorLinkUserCenterV2.LJIILLIIL);
        }
        C20939316q4 c20939316q4LJJIJIIJI = anchorLinkUserCenterV2.LJJIJIIJI();
        if (c20939316q4LJJIJIIJI != null) {
            c20939316q4LJJIJIIJI.LJJIIZ(i, anchorLinkUserCenterV2.LJJIIJZLJL(), jLIZ, str, th);
        }
        anchorLinkUserCenterV2.LJIILIIL = null;
        if ((Intrinsics.areEqual(str, "multi_anchor_link_widget_create") || Intrinsics.areEqual(str, "enter_room_preload")) && (c20902916kCLJJIII = anchorLinkUserCenterV2.LJJIII()) != null) {
            anchorLinkUserCenterV2.LJJIJ();
            if (c20902916kCLJJIII.LJFF() && (!(th instanceof ApiServerException) || (apiException = (ApiException) th) == null || apiException.getErrorCode() != 31001)) {
                anchorLinkUserCenterV2.LIZJ(i2, "request_failed_retry");
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1102100_43(int i, int i2, long j, AnchorLinkUserCenterV2 anchorLinkUserCenterV2, String str, int i3) {
        this.$t = i3;
        if (i3 != 0) {
            this.j4 = j;
            this.l1 = anchorLinkUserCenterV2;
            this.s0 = str;
            this.i2 = i;
            this.i3 = i2;
            return;
        }
        this.l1 = anchorLinkUserCenterV2;
        this.s0 = str;
        this.j4 = j;
        this.i2 = i;
        this.i3 = i2;
    }
}
