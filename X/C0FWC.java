package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0FWC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWC {

    @SerializedName("subtitle")
    public String LIZIZ;

    @SerializedName("mob_event_when_show")
    public DialogMobEventModel LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "";

    @SerializedName("buttons")
    public List<C0FWD> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    public final List<C0FWD> LIZIZ() {
        return this.LIZJ;
    }

    public final DialogMobEventModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final C0FWD LIZ(int i) {
        List<C0FWD> list = this.LIZJ;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0FWD) next).LIZJ() == i) {
                obj = next;
                break;
            }
        }
        return (C0FWD) obj;
    }
}
