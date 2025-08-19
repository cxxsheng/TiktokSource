package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;

/* renamed from: X.0CcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321490CcC extends C321480CcB {
    public final /* synthetic */ VideoHolderBuilder LIZJ;
    public final /* synthetic */ C321570CcK LIZLLL;

    @Override // X.C321480CcB, X.C0CSY
    public final void LIZ(int i) {
        Activity activity;
        C318170CSm c318170CSm;
        VideoHolderBuilder videoHolderBuilder = this.LIZJ;
        C321570CcK c321570CcK = this.LIZLLL;
        videoHolderBuilder.getClass();
        if (c321570CcK != null && c321570CcK.LJIIIIZZ && c321570CcK.LJIIIZ != null && !c321570CcK.LJIIJJI) {
            Context context = this.LIZJ.b;
            String str = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                C321570CcK c321570CcK2 = this.LIZLLL;
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                if (c321570CcK2 != null && (c318170CSm = c321570CcK2.LJIIIZ) != null) {
                    str = c318170CSm.LIZIZ;
                }
                eCRouterService.openAllSchema(str, activity);
                return;
            }
            return;
        }
        super.LIZ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321490CcC(Integer num, VideoHolderBuilder videoHolderBuilder, C321570CcK c321570CcK, InterfaceC321340Cbx interfaceC321340Cbx) {
        super(interfaceC321340Cbx, num);
        this.LIZJ = videoHolderBuilder;
        this.LIZLLL = c321570CcK;
    }
}
