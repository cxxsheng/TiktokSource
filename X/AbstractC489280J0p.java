package X;

import android.content.Context;
import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;

/* renamed from: X.0J0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC489280J0p<T extends BdpAppContext> implements BdpMenuItem<T> {
    public Context applicationContext;
    public T mAppContext;
    public boolean isReady = true;
    public AbstractC489280J0p<T>.a attachStateChangeListener = new a();

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public BdpMenuItem.ItemCategory getCategory() {
        return null;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public float getOrderId() {
        return 99.0f;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public abstract C0JJY getView();

    public abstract void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle);

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return false;
    }

    public void onMenuDismiss() {
    }

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public void onMenuShow() {
    }

    public T getAppContext() {
        return this.mAppContext;
    }

    public void dismissMenuDialog() {
        AbsDialog menuDialog = ((MenuDialogService) getAppContext().getService(MenuDialogService.class)).getMenuDialog(this.isReady);
        if (menuDialog != null) {
            menuDialog.dismiss();
        }
    }

    /* renamed from: X.0J0p$a */
    public class a implements View.OnAttachStateChangeListener {
        public String a;
        public String b;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AbstractC489280J0p abstractC489280J0p = AbstractC489280J0p.this;
            C482310Ip0.LJJIIZ(abstractC489280J0p.mAppContext, this.a, this.b, abstractC489280J0p.isReady);
        }
    }

    public AbstractC489280J0p(T t2) {
        this.mAppContext = t2;
        this.applicationContext = t2.getApplicationContext();
    }

    public void addEvent(View view, String str, String str2) {
        AbstractC489280J0p<T>.a aVar = this.attachStateChangeListener;
        aVar.a = str;
        aVar.b = str2;
        view.addOnAttachStateChangeListener(aVar);
    }
}
