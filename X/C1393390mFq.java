package X;

import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393390mFq implements InterfaceC1393600mGB {
    public final InterfaceC1393240mFb LIZ;
    public final InterfaceC1393400mFr LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC1393600mGB
    public final boolean LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1393600mGB
    public final InterfaceC1393240mFb z5() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1393600mGB
    public final boolean LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1393600mGB
    public final void td() {
        this.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC1393600mGB
    public final SafeMutableLiveData<List<BeautyComposerInfo>> getDownloadedNodes() {
        if (!this.LIZJ) {
            return new SafeMutableLiveData<>();
        }
        return this.LIZ.LJJJJJL();
    }

    @Override // X.InterfaceC1393600mGB
    public final SafeMutableLiveData<List<BeautyComposerInfo>> getInitComposerNodes() {
        if (!this.LIZJ) {
            return new SafeMutableLiveData<>();
        }
        return this.LIZ.getInitComposerNodes();
    }

    public final void LIZ(String panel, InterfaceC1392940mF7 interfaceC1392940mF7) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZJ = true;
        this.LIZ.LJJIJIIJI(panel, interfaceC1392940mF7);
    }

    @Override // X.InterfaceC1393600mGB
    public final void LJFF(boolean z, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (!this.LIZJ) {
            return;
        }
        if (this.LIZIZ.getDetectFemaleCount() >= 3) {
            gender = BeautyCategoryGender.FEMALE;
        }
        if (gender != BeautyCategoryGender.CUR) {
            this.LIZ.LJJJJ(z, gender);
        } else {
            InterfaceC1393240mFb interfaceC1393240mFb = this.LIZ;
            interfaceC1393240mFb.LJJJJ(z, interfaceC1393240mFb.getCurGender());
        }
    }

    public C1393390mFq(String key, InterfaceC1393240mFb beautySource, InterfaceC1393400mFr beautyPersistenceManager) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(beautySource, "beautySource");
        Intrinsics.checkNotNullParameter(beautyPersistenceManager, "beautyPersistenceManager");
        this.LIZ = beautySource;
        this.LIZIZ = beautyPersistenceManager;
        this.LIZLLL = key;
    }
}
