package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.CompletableSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210106173t extends ViewModel {
    public IBattleConfigSetting b;
    public String c;
    public final IRoom f;
    public final InterfaceC1641580si9 g;
    public final InterfaceC20941316qO h;
    public final C210109173w i;
    public final MutableLiveData<C210115174c> a = new MutableLiveData<>();
    public final CompletableSubject d = new CompletableSubject();
    public final CompositeDisposable e = new CompositeDisposable();

    public final String Yk1() {
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO != null) {
            return interfaceC20941316qO.LJIJJLI();
        }
        return null;
    }

    public final List<IBaseUser> Zk1() {
        List<IBaseUser> listLLILII;
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO == null || (listLLILII = interfaceC20941316qO.LLILII()) == null) {
            return new ArrayList();
        }
        return listLLILII;
    }

    public final Map<String, Long> j0() {
        IMultiPKModeInfo iMultiPKModeInfoAl1 = al1();
        if (iMultiPKModeInfoAl1 != null) {
            return iMultiPKModeInfoAl1.getRevUserIdToTeamId();
        }
        return null;
    }

    public static IMultiPKModeInfo al1() {
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk1;
        AnonymousClass1730 value;
        C210076172p c210076172pLJJI = C20901916k2.LJJI();
        if (c210076172pLJJI != null && (interfaceC1162704ZyZk1 = c210076172pLJJI.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    public final List<IAnchorLinkUser> bl1() {
        List<IAnchorLinkUser> listLLILZIL;
        List<IAnchorLinkUser> list;
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO == null || (listLLILZIL = interfaceC20941316qO.LLILZIL()) == null || (list = CollectionsKt___CollectionsKt.toList(listLLILZIL)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.dispose();
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.i);
        }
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
            X.16qO r0 = r1.h
            if (r0 == 0) goto L12
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L12
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210106173t.eB0():java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.173w] */
    public C210106173t() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
        } else {
            room = null;
        }
        this.f = room;
        this.g = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.h = C20982016wx.LIZ();
        this.i = new C20868316ec() { // from class: X.173w
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJFF(String str) {
                C210115174c value = this.a.a.getValue();
                if (value != null) {
                    value.LJII(str, this.a.Zk1());
                }
                this.a.a.setValue(value);
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                C210115174c value = this.a.a.getValue();
                if (value != null) {
                    value.LJII(this.a.Yk1(), this.a.Zk1());
                }
                this.a.a.setValue(value);
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                if (copyOnWriteArrayList.size() <= 2) {
                    this.a.d.onComplete();
                }
                Map<String, Long> mapJ0 = this.a.j0();
                if (mapJ0 != null) {
                    C210106173t c210106173t = this.a;
                    C210115174c value = c210106173t.a.getValue();
                    if (value != null) {
                        value.LJI(c210106173t.Yk1(), copyOnWriteArrayList, c210106173t.Zk1(), mapJ0);
                    }
                    c210106173t.a.setValue(value);
                }
            }
        };
    }
}
