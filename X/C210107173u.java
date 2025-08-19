package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210107173u extends ViewModel implements AnonymousClass1741 {
    public final NextLiveData<PlayMode> a;
    public final PublishSubject<String> b;
    public final PublishSubject<String> c;
    public final MutableLiveData<C210112173z> d;
    public final MutableLiveData<C210115174c> e;
    public final MutableLiveData<Integer> f;
    public final CompletableSubject g;
    public boolean h;
    public boolean i;
    public String j;
    public IBattleConfigSetting k;
    public final C210108173v l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f4349m;
    public List<? extends IAnchorLinkUser> n;

    public final void dismiss() {
        this.g.onComplete();
    }

    @Override // X.AnonymousClass1741
    public final void Mb() {
        C210115174c value = this.e.getValue();
        if (value != null) {
            this.e.setValue(value);
        }
    }

    public final List<IAnchorLinkUser> eB0() {
        List list = this.n;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void Yk1() {
        PlayMode value = this.a.getValue();
        if (value == PlayMode.PERSONAL_PK) {
            this.b.onNext("");
        } else {
            if (value != PlayMode.TEAM_PK) {
                return;
            }
            this.c.onNext("");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f4349m.dispose();
        C210108173v c210108173v = this.l;
        C173N c173n = c210108173v.LIZ;
        InterfaceC20941316qO interfaceC20941316qO = c173n.LIZIZ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(c173n.LIZLLL);
        }
        InterfaceC20941316qO interfaceC20941316qO2 = c173n.LIZJ;
        if (interfaceC20941316qO2 != null) {
            interfaceC20941316qO2.LJII(c173n.LJ);
        }
        c173n.LJFF = null;
        C173B c173b = c210108173v.LIZIZ;
        Disposable disposable = c173b.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        c173b.LIZJ = null;
        c173b.LIZIZ = null;
        AnonymousClass1745 anonymousClass1745 = c210108173v.LIZJ;
        Disposable disposable2 = anonymousClass1745.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        anonymousClass1745.LIZLLL = null;
        anonymousClass1745.LIZJ = null;
        C173A c173a = c210108173v.LIZLLL;
        c173a.LIZJ = null;
        c173a.LIZIZ.clear();
        c210108173v.LJIIJJI = null;
    }

    public C210107173u() {
        IRoom iRoomK6;
        NextLiveData<PlayMode> nextLiveData = new NextLiveData<>();
        this.a = nextLiveData;
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        PublishSubject<String> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.c = publishSubjectCreate2;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new CompletableSubject();
        C210108173v c210108173v = new C210108173v();
        this.l = c210108173v;
        this.f4349m = new CompositeDisposable();
        nextLiveData.setValue(null);
        c210108173v.LJIIJJI = this;
        C173N c173n = c210108173v.LIZ;
        c173n.getClass();
        c173n.LJFF = c210108173v;
        InterfaceC20941316qO interfaceC20941316qO = c173n.LIZIZ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(c173n.LIZLLL);
        }
        C173B c173b = c210108173v.LIZIZ;
        c173b.getClass();
        c173b.LIZIZ = c210108173v;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        c173b.LIZLLL = iRoomK6;
        AnonymousClass1745 anonymousClass1745 = c210108173v.LIZJ;
        anonymousClass1745.getClass();
        anonymousClass1745.LIZJ = c210108173v;
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        anonymousClass1745.LIZIZ = interfaceC1642330sjM2 != null ? interfaceC1642330sjM2.k6() : null;
        c210108173v.LIZLLL.LIZ(c210108173v);
    }

    @Override // X.AnonymousClass1741
    public final void d3(int i) {
        this.f.setValue(Integer.valueOf(i));
    }

    public final void Zk1(List<? extends IAnchorLinkUser> list) {
        Iterator<T> it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            if (((IAnchorLinkUser) it.next()).getRoleType() == 4) {
                z = true;
            } else {
                z2 = true;
            }
        }
        this.h = z;
        this.i = z2;
    }

    @Override // X.AnonymousClass1741
    public final void ZQ(String str, List inviteeList) {
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        PlayMode value = this.a.getValue();
        if (value != null && value == PlayMode.TEAM_PK) {
            C210115174c value2 = this.e.getValue();
            if (value2 != null) {
                value2.LJII(str, inviteeList);
            }
            this.e.setValue(value2);
        }
    }

    @Override // X.AnonymousClass1741
    public final void qf0(List anchorList, List waitingList, List inviteeList) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        PlayMode value = this.a.getValue();
        PlayMode playMode = PlayMode.PERSONAL_PK;
        this.a.setValue(playMode);
        this.n = anchorList;
        Zk1(waitingList);
        this.d.setValue(new C210112173z(anchorList));
        if (playMode != value) {
            Yk1();
        }
    }

    @Override // X.AnonymousClass1741
    public final void S21(List<? extends IAnchorLinkUser> anchorList, List<? extends IAnchorLinkUser> waitingList, List<? extends IBaseUser> inviteeList, String str, Map<String, Long> userIdToTeamId, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        PlayMode value = this.a.getValue();
        PlayMode playMode = PlayMode.TEAM_PK;
        if (playMode != value) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.setValue(playMode);
        this.n = anchorList;
        Zk1(waitingList);
        if (!z2 && !z) {
            C210115174c value2 = this.e.getValue();
            if (value2 == null) {
                return;
            }
            value2.LJI(str, anchorList, inviteeList, userIdToTeamId);
            this.e.setValue(value2);
            return;
        }
        this.e.setValue(new C210115174c(str, anchorList, inviteeList, userIdToTeamId));
        if (z2) {
            Yk1();
        }
    }
}
