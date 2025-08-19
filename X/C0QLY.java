package X;

import android.view.View;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QLY, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QLY implements C0QXV {
    public final InterfaceC672950QLa LIZ;

    @Override // X.C0QXV
    public boolean LIZJ(MyMediaModel myMediaModel) {
        return true;
    }

    @Override // X.C0QXV
    public void LJIIIZ(MyMediaModel myMediaModel, LivePhotoMode livePhotoMode) {
    }

    @Override // X.C0QXV
    public void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
    }

    @Override // X.C0QXV
    public void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
    }

    @Override // X.C0QXV
    public boolean LJIILIIL() {
        return false;
    }

    @Override // X.C0QXV
    public boolean LJIILJJIL() {
        return false;
    }

    @Override // X.C0QXV
    public void LJIILLIIL(MyMediaModel myMediaModel, View view) {
    }

    public final InterfaceC672920QKx LJIIZILJ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0QXV
    public final boolean LIZ() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null && listLJIIL.size() >= this.LIZ.getAvAlbumModel().M) {
            return true;
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LJIIL() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null && (!listLJIIL.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LJFF() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null && (!(listLJIIL instanceof Collection) || !listLJIIL.isEmpty())) {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                if (((MediaModel) it.next()).getType() != 4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LJII() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null && (!(listLJIIL instanceof Collection) || !listLJIIL.isEmpty())) {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                if (((MediaModel) it.next()).isVideoType()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LJIIIIZZ() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null && (!listLJIIL.isEmpty()) && listLJIIL.size() >= this.LIZ.getAvAlbumModel().Q) {
            return true;
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LIZLLL() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        ArrayList arrayList = null;
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJIIL) {
                if (!((MediaModel) obj).isVideoType()) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && (!arrayList.isEmpty()) && arrayList != null && arrayList.size() >= this.LIZ.getAvAlbumModel().f8566O) {
            return true;
        }
        return false;
    }

    @Override // X.C0QXV
    public final boolean LJIILL() {
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        ArrayList arrayList = null;
        if (interfaceC672920QKxLJIIZILJ != null && (listLJIIL = interfaceC672920QKxLJIIZILJ.LJIIL()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJIIL) {
                if (((MediaModel) obj).isVideoType()) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && (!arrayList.isEmpty()) && arrayList != null && arrayList.size() >= this.LIZ.getAvAlbumModel().W) {
            return true;
        }
        return false;
    }

    public C0QLY(InterfaceC672950QLa dependency) {
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LIZ = dependency;
    }

    @Override // X.C0QXV
    public final boolean LIZIZ(MyMediaModel myMediaModel) {
        InterfaceC672920QKx interfaceC672920QKxLJIIZILJ = LJIIZILJ();
        if (interfaceC672920QKxLJIIZILJ != null) {
            return interfaceC672920QKxLJIIZILJ.LIZIZ(myMediaModel);
        }
        return true;
    }
}
