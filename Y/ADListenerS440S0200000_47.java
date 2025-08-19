package Y;

import android.content.DialogInterface;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.AbsReaderMenuDialog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes43.dex */
public class ADListenerS440S0200000_47 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS440S0200000_47 aDListenerS440S0200000_47, DialogInterface dialogInterface) {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = ((AbstractDialog) aDListenerS440S0200000_47.l0).windowGridConfigObserver;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS440S0200000_47.l1;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$1(ADListenerS440S0200000_47 aDListenerS440S0200000_47, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = ((AbsReaderMenuDialog) aDListenerS440S0200000_47.l1).dismissListenerDelegate;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        ((ReaderClient) aDListenerS440S0200000_47.l0).getConfigObservable().unregister(((AbsReaderMenuDialog) aDListenerS440S0200000_47.l1).configChangedListener);
        AbsReaderMenuDialog.INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener((AbsReaderMenuDialog) aDListenerS440S0200000_47.l1, null);
    }

    public ADListenerS440S0200000_47(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
