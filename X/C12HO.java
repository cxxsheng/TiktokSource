package X;

import android.app.Activity;
import com.bytedance.ies.outertest.cn.UpdateDialogScene;

/* renamed from: X.12HO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HO implements InterfaceC1244304n8 {
    public final /* synthetic */ UpdateDialogScene LIZ;
    public final /* synthetic */ Activity LIZIZ;

    @Override // X.InterfaceC1244304n8
    public final void onCancelClick() {
        C19769412Gj.LIZIZ("test_invitation_popup", "click", "cancel", this.LIZ.LIZJ, null, 16);
        this.LIZ.getClass();
        this.LIZIZ.finish();
    }

    @Override // X.InterfaceC1244304n8
    public final void onConfirmClick() {
        C19769412Gj.LIZIZ("test_invitation_popup", "click", "agree", this.LIZ.LIZJ, null, 16);
        UpdateDialogScene updateDialogScene = this.LIZ;
        String str = updateDialogScene.LJI;
        if (str != null && str.length() != 0) {
            C19769412Gj.LIZIZ("outertest_call_host_func", "download", null, null, String.valueOf(updateDialogScene.LJI), 12);
            InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
            if (interfaceC19768712GcLIZ != null) {
                String str2 = updateDialogScene.LJI;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = updateDialogScene.LIZLLL;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = updateDialogScene.LIZJ;
                if (str5 != null) {
                    str3 = str5;
                }
                interfaceC19768712GcLIZ.LIZIZ(new C197270120b(str2, str4, str3, updateDialogScene.LJII));
            }
        }
        updateDialogScene.LIZIZ.finish();
    }

    public C12HO(UpdateDialogScene updateDialogScene, Activity activity) {
        this.LIZ = updateDialogScene;
        this.LIZIZ = activity;
    }
}
