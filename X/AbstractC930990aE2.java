package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.livesdk.profile.model.VSProfileHeadInfoData;
import com.bytedance.livesdk.profile.model.VSProfileHeadInfoResponse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC930990aE2 {
    public final C931000aE3 LIZ;
    public final HashMap<Integer, InterfaceC931120aEF> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public abstract boolean LIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public final void LJI() {
        C931000aE3 c931000aE3 = this.LIZ;
        if (c931000aE3.LIZIZ != null) {
            c931000aE3.LIZ.LJFF();
        }
    }

    public final void LIZIZ() {
        LJI();
        Iterator<Map.Entry<Integer, InterfaceC931120aEF>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ();
        }
        this.LIZJ = true;
    }

    public final void LJFF() {
        Iterator<Map.Entry<Integer, InterfaceC931120aEF>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
        this.LJ = true;
    }

    public AbstractC930990aE2(C931000aE3 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = new HashMap<>();
        this.LIZLLL = true;
    }

    public final void LJ(VSProfileHeadInfoResponse vSProfileHeadInfoResponse) {
        String str;
        VSProfileHeadInfoData data;
        AlbumItem profileCard;
        IRoom iRoom;
        VSProfileHeadInfoData data2;
        AlbumItem profileCard2;
        Episode episode;
        String idStr = null;
        if (vSProfileHeadInfoResponse != null && (data2 = vSProfileHeadInfoResponse.getData()) != null && (profileCard2 = data2.getProfileCard()) != null && (episode = profileCard2.episode) != null) {
            str = episode.idStr;
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, String.valueOf(this.LIZ.LIZJ));
        this.LIZLLL = zAreEqual;
        if (!zAreEqual) {
            if (vSProfileHeadInfoResponse != null && (data = vSProfileHeadInfoResponse.getData()) != null && (profileCard = data.getProfileCard()) != null && (iRoom = profileCard.room) != null) {
                idStr = iRoom.getIdStr();
            }
            this.LIZLLL = Intrinsics.areEqual(idStr, String.valueOf(this.LIZ.LIZJ));
        }
    }
}
