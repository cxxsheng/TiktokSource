package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.CompletableSubject;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.173x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210110173x extends ViewModel {
    public String b;
    public final InterfaceC1641580si9 e;
    public final InterfaceC20941316qO f;
    public final C210111173y g;
    public final MutableLiveData<C210112173z> a = new MutableLiveData<>();
    public final CompletableSubject c = new CompletableSubject();
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d.dispose();
        InterfaceC20941316qO interfaceC20941316qO = this.f;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.173y] */
    public C210110173x() {
        InterfaceC15980067j.LJJLIL.getClass();
        this.e = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.f = C20982016wx.LIZ();
        this.g = new C20868316ec() { // from class: X.173y
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
                List<IAnchorLinkUser> onlineUserList;
                if (list == null) {
                    return;
                }
                InterfaceC20941316qO interfaceC20941316qO = this.a.f;
                if (interfaceC20941316qO != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null && onlineUserList.size() > 2) {
                    this.a.a.setValue(new C210112173z(CollectionsKt___CollectionsKt.toList(list)));
                } else {
                    this.a.c.onComplete();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.livesdk.link.model.IAnchorLinkUser> eB0() {
        /*
            r1 = this;
            boolean r0 = X.C20982016wx.LIZLLL()
            if (r0 == 0) goto L17
            X.172i r0 = X.C20901916k2.LJJIZ()
            if (r0 == 0) goto L12
            java.util.List r0 = r0.eB0()
        L10:
            if (r0 != 0) goto L16
        L12:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L16:
            return r0
        L17:
            X.16qO r0 = r1.f
            if (r0 == 0) goto L12
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L12
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210110173x.eB0():java.util.List");
    }
}
