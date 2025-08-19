package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;

/* renamed from: X.0Uv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791820Uv3 implements InterfaceC818090VwK {
    public ViewGroup LIZ = null;
    public View LIZIZ = null;
    public QModel LIZJ = null;
    public QUIManager LIZLLL = null;

    @Override // X.InterfaceC818090VwK
    public final QUIManager LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC818090VwK
    public final QModel LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC818090VwK
    public final ViewGroup getRootView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC818090VwK
    public final View getView() {
        return this.LIZIZ;
    }
}
