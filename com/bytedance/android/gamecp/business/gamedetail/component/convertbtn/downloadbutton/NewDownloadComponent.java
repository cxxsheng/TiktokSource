package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton;

import X.C19624611jV;
import X.C19626811jr;
import X.C19629711kK;
import X.C19664911q0;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public final class NewDownloadComponent extends GameDetailComponent<C19624611jV> {
    public NewDownloadComponent() {
        super("download_button_v4");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0101  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r26, int r27, org.json.JSONObject r28) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton.NewDownloadComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19624611jV> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19624611jV>, Unit> function1) {
        C19629711kK c19629711kK;
        boolean z = this.LJII instanceof C19626811jr;
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        NewDownloadWidget newDownloadWidget = new NewDownloadWidget(c19629711kK);
        newDownloadWidget.l = new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 129);
        return newDownloadWidget;
    }
}
