package X;

import com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.titlemenu.item.MenuItemAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ItJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC484980ItJ extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
    public final void dismissMenuDialog() {
        ((InteractMenuService) getAppContext().getService(InteractMenuService.class)).dismissDialog();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC484980ItJ(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
