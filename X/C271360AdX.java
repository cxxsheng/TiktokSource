package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271360AdX implements InterfaceC269870Ab8 {
    public static final C271360AdX LIZ = new C271360AdX();

    @Override // X.InterfaceC269870Ab8
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC269870Ab8
    public final String LJIIJ() {
        return "ttlive_ktv";
    }

    @Override // X.InterfaceC269870Ab8
    public final boolean LJIIJJI() {
        return true;
    }

    @Override // X.InterfaceC269870Ab8
    public final KtvMode LIZLLL() {
        return KtvMode.LIVE_KTV;
    }

    @Override // X.InterfaceC269870Ab8
    public final boolean LIZJ() {
        Lazy lazy = KtvSettingHelper.LIZ;
        return KtvUtilsKt.LJII();
    }

    @Override // X.InterfaceC269870Ab8
    public final List<String> LJI() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().f6673J;
    }

    @Override // X.InterfaceC269870Ab8
    public final String LIZ() {
        KtvContext.L1.getClass();
        InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
        if (value != null) {
            return value.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC269870Ab8
    public final String LIZIZ() {
        KtvContext.L1.getClass();
        InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
        if (value != null) {
            return value.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC269870Ab8
    public final List<Long> LJIIIIZZ() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<List<Long>> mutableLiveData;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.l) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC269870Ab8
    public final void LJ(List<Long> newList) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<List<Long>> mutableLiveData;
        Intrinsics.checkNotNullParameter(newList, "newList");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.l) != null) {
            mutableLiveData.setValue(newList);
        }
    }

    @Override // X.InterfaceC269870Ab8
    public final boolean LJFF(long j) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<List<Long>> mutableLiveData;
        List<Long> value2;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.l) != null && (value2 = mutableLiveData.getValue()) != null) {
            for (Object obj : value2) {
                if (j == ((Number) obj).longValue()) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC269870Ab8
    public final void LJIIIZ(long j, String musicTitle) {
        Intrinsics.checkNotNullParameter(musicTitle, "musicTitle");
        KtvContext.L1.getClass();
        C0PWP.LIZIZ(j, musicTitle);
    }
}
