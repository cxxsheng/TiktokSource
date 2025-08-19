package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;

/* renamed from: X.0fUW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133410fUW extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final C1126400fJD a;
    public volatile boolean b;
    public final MutableLiveData<Boolean> c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b = true;
    }

    public final void Zk1() {
        InterfaceC1133400fUV interfaceC1133400fUVLJJ = this.a.LJJ(InterfaceC1133570fUm.class);
        if (interfaceC1133400fUVLJJ != null) {
            interfaceC1133400fUVLJJ.hide();
        }
    }

    public C1133410fUW() {
        new MutableLiveData();
        this.a = new C1126400fJD();
        this.c = new MutableLiveData<>();
    }

    public final void bl1() {
        int i;
        InterfaceC1128180fM5 interfaceC1128180fM5 = (InterfaceC1128180fM5) this.a.query(InterfaceC1128180fM5.class);
        if (interfaceC1128180fM5 != null && interfaceC1128180fM5.getRealStayOnRight()) {
            i = 8388613;
        } else {
            i = 8388611;
        }
        InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.a.query(InterfaceC1133860fVF.class);
        if (interfaceC1133860fVF != null) {
            interfaceC1133860fVF.LIZIZ(i);
        }
        InterfaceC1133570fUm interfaceC1133570fUm = (InterfaceC1133570fUm) this.a.LJJ(InterfaceC1133570fUm.class);
        if (interfaceC1133570fUm != null) {
            interfaceC1133570fUm.LIZIZ(i);
        }
    }

    public final void Yk1(String str) {
        InterfaceC1133990fVS interfaceC1133990fVS = (InterfaceC1133990fVS) this.a.query(InterfaceC1133990fVS.class);
        if (interfaceC1133990fVS != null) {
            interfaceC1133990fVS.LJIJI(null);
        }
    }

    public final void al1(FragmentActivity fragmentActivity) {
        if (!this.b) {
            this.b = true;
            C1128160fM3 c1128160fM3 = new C1128160fM3(fragmentActivity);
            this.a.LJJIJL(InterfaceC1128180fM5.class, c1128160fM3);
            this.a.LJJIJL(InterfaceC1126420fJF.class, c1128160fM3);
            this.a.LJJIJL(InterfaceC1133860fVF.class, new NormalizedExtendComponent(this.a, "playlet_tab_pendant_extend"));
            C1126400fJD c1126400fJD = this.a;
            c1126400fJD.LJJIJL(InterfaceC1133990fVS.class, new C1132840fTb(c1126400fJD, "playlet_tab_pendant_capsule"));
            C1126400fJD c1126400fJD2 = this.a;
            c1126400fJD2.LJJIJL(InterfaceC1133300fUL.class, new C1135020fX7(c1126400fJD2));
            InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.a.query(InterfaceC1133860fVF.class);
            if (interfaceC1133860fVF != null) {
                interfaceC1133860fVF.enable();
            }
            InterfaceC1133990fVS interfaceC1133990fVS = (InterfaceC1133990fVS) this.a.query(InterfaceC1133990fVS.class);
            if (interfaceC1133990fVS != null) {
                interfaceC1133990fVS.enable();
            }
        }
    }
}
