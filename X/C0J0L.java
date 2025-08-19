package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J0L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0L implements ICnCall<C476450IfY, Object> {
    public final /* synthetic */ C0J0H LIZ;

    public C0J0L(C0J0H c0j0h) {
        this.LIZ = c0j0h;
    }

    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final Object call(C476450IfY c476450IfY, Flow flow) {
        final C476450IfY c476450IfY2 = c476450IfY;
        this.LIZ.b = c476450IfY2;
        BdpPool.runOnMain(new Runnable() { // from class: X.0J0M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (c476450IfY2.LIZ) {
                    this.b.LIZ.a.setVisibility(0);
                    ((MenuDialogService) this.b.LIZ.getAppContext().getService(MenuDialogService.class)).getMenuDialog(this.b.LIZ.isReady).notifyDataSetChanged();
                    C0J0H c0j0h = this.b.LIZ;
                    c0j0h.addEvent(c0j0h.a, "mp_more_selected_btn_show", MenuItemEventType.DIAMOND_PAY_SETTING.getTypeName());
                    return;
                }
                this.b.LIZ.a.setVisibility(8);
                ((MenuDialogService) this.b.LIZ.getAppContext().getService(MenuDialogService.class)).getMenuDialog(this.b.LIZ.isReady).notifyDataSetChanged();
            }
        });
        return null;
    }
}
