package X;

import com.bytedance.android.livesdk.ktvimpl.ksong.base.view.KtvComponentFeedView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;

/* renamed from: X.0PYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651040PYt implements InterfaceC661600PqV {
    public int LIZ = -1;
    public final /* synthetic */ KtvComponentFeedView LIZIZ;

    @Override // X.InterfaceC661600PqV
    public final boolean LIZ() {
        if (LJ() == 1 || LJ() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC661600PqV
    public final boolean LIZIZ() {
        if (LJ() == 1 || LJ() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC661600PqV
    public final boolean LIZJ() {
        if (LJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC661600PqV
    public final boolean LIZLLL() {
        if (LJ() == 1 || LJ() == 3) {
            return true;
        }
        return false;
    }

    public final int LJ() throws NumberFormatException {
        Map<String, String> anchorABMap;
        String str;
        int i = this.LIZ;
        if (i == -1) {
            int iLJJJLZIJ = C0Q6W.LJJJLZIJ();
            int iLJJJLZIJ2 = 0;
            if (iLJJJLZIJ != 0) {
                if (iLJJJLZIJ != 4) {
                    iLJJJLZIJ2 = C0Q6W.LJJJLZIJ();
                }
            } else {
                IRoom iRoom = this.LIZIZ.h;
                if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null && (str = anchorABMap.get("ktv_component_new_midi")) != null) {
                    iLJJJLZIJ2 = Integer.parseInt(str);
                }
            }
            this.LIZ = iLJJJLZIJ2;
            return iLJJJLZIJ2;
        }
        return i;
    }

    public C651040PYt(KtvComponentFeedView ktvComponentFeedView) {
        this.LIZIZ = ktvComponentFeedView;
    }
}
