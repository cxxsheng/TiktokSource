package X;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveClearScreenHelper;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0OWO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWO implements InterfaceC2346131Gls {
    public final String LIZ;
    public final C0OV6 LIZIZ;

    @Override // X.InterfaceC2346131Gls
    public final boolean isLinkmic() {
        C0OWP c0owpLJJJI = C2344151Gig.LIZJ(this.LIZIZ, this.LIZ).LJJJI();
        if (c0owpLJJJI != null) {
            return c0owpLJJJI.isLinkmic();
        }
        return false;
    }

    @Override // X.InterfaceC2346131Gls
    public final void fullDialogHoverStateChange(int i) {
        String strLJJIIZI;
        String str = this.LIZ;
        C0OV6 c0ov6 = this.LIZIZ;
        if (c0ov6 != null) {
            strLJJIIZI = c0ov6.LJJIIZI();
        } else {
            strLJJIIZI = null;
        }
        ECLiveClearScreenHelper.LIZ(i, str, strLJJIIZI);
    }

    public C0OWO(String str, C0OV6 c0ov6) {
        this.LIZ = str;
        this.LIZIZ = c0ov6;
    }

    @Override // X.InterfaceC2346131Gls
    public final void LIZ(FragmentActivity fragmentActivity, String str, Window window) {
        C0OWP c0owpLJJJI = C2344151Gig.LIZJ(this.LIZIZ, this.LIZ).LJJJI();
        if (c0owpLJJJI != null) {
            c0owpLJJJI.detachWindow(fragmentActivity, str, window);
        }
    }

    @Override // X.InterfaceC2346131Gls
    public final void LIZIZ(FragmentActivity fragmentActivity, String str, Window window, Function2 function2) {
        C0OWP c0owpLJJJI = C2344151Gig.LIZJ(this.LIZIZ, this.LIZ).LJJJI();
        if (c0owpLJJJI != null) {
            c0owpLJJJI.attachWindow(fragmentActivity, str, window, function2);
        }
    }

    @Override // X.InterfaceC2346131Gls
    public final void notifyPanelEventByLiveList(boolean z, int i, long j, long j2, boolean z2) {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.notifyPanelEventByLiveList(z, i, j, j2, z2);
        }
    }
}
