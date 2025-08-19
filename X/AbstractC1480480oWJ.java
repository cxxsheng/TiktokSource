package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0oWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1480480oWJ extends WidgetPresenter<InterfaceC1480510oWM> {
    public final CompositeDisposable c = new CompositeDisposable();
    public InterfaceC1480530oWO d;

    @Override // X.C06GX
    /* renamed from: LJJJJLL, reason: merged with bridge method [inline-methods] */
    public InterfaceC1480510oWM getViewInterface() {
        return (InterfaceC1480510oWM) super.getViewInterface();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public void detachView() {
        super.detachView();
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.d.LJJJJ("");
        this.d = null;
    }

    public final String LJJJJLI(int i) {
        String strLJJIII = C1621630sBy.LJJIII(i);
        if (TextUtils.isEmpty(strLJJIII)) {
            return "";
        }
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public void attachView(InterfaceC1480510oWM interfaceC1480510oWM) {
        super.attachView((AbstractC1480480oWJ) interfaceC1480510oWM);
        if (this.d == null) {
            this.d = (InterfaceC1480530oWO) C1486650ogG.LIZJ(InterfaceC1480530oWO.class);
        }
    }

    public final void LJJJJZ(String str) {
        if (this.d == null) {
            this.d = (InterfaceC1480530oWO) C1486650ogG.LIZJ(InterfaceC1480530oWO.class);
        }
        if (str == null) {
            this.d.LJJJJ("");
        } else {
            this.d.LJJJJ(str);
        }
    }
}
