package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "deprecated", replaceWith = @ReplaceWith(expression = "BasicPanelDefaultHeader", imports = {}))
/* renamed from: X.0Wqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840160Wqp extends BasicPanelHeader {
    public final DuxNormalTitleBar LJII;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJII;
    }

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final String LIZJ() {
        return this.LJII.getTitleView().getText().toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C840160Wqp(Context context) {
        super(context, true, false, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxNormalTitleBar duxNormalTitleBar = new DuxNormalTitleBar(context, null, Boolean.TRUE);
        this.LJII = duxNormalTitleBar;
        C840170Wqq.LIZ(duxNormalTitleBar, context, true, AFLambdaS378S0000000_20.get$arr$(26));
        if (this.LIZLLL && !duxNormalTitleBar.c) {
            duxNormalTitleBar.c = true;
            duxNormalTitleBar.LJFF();
        }
    }
}
