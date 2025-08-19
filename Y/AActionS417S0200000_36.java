package Y;

import X.C1831510xeU;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.widget.SendMsgProgressDialog;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import io.reactivex.functions.Action;

/* loaded from: classes31.dex */
public class AActionS417S0200000_36 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS417S0200000_36 aActionS417S0200000_36) {
        ((ApiObserver) aActionS417S0200000_36.l0).onComplete();
        RequestControl requestControl = (RequestControl) aActionS417S0200000_36.l1;
        if (requestControl != null) {
            C1831510xeU.LIZ.remove(requestControl.LIZ);
        }
    }

    public static final void run$0(AActionS417S0200000_36 aActionS417S0200000_36) {
        ((SendMsgProgressDialog) aActionS417S0200000_36.l0).dismiss();
        Callback<RelationPanelData> callback = ((RelationSelectShareDelegate) aActionS417S0200000_36.l1).b;
        if (callback != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            relationPanelData.setShareStatus(1);
            callback.run(relationPanelData);
        }
        KeyboardUtils.dismissKeyboard(((RelationSelectShareDelegate) aActionS417S0200000_36.l1).k);
        if (!((RelationSelectShareDelegate) aActionS417S0200000_36.l1).LIZJ(null)) {
            ((RelationSelectShareDelegate) aActionS417S0200000_36.l1).a.finish();
        }
    }

    public AActionS417S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
