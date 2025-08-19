package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0oWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480460oWH {

    @IgnoreProtoFieldCheck
    @SerializedName("decoration_text")
    public List<? extends RoomDecoration> LIZ;

    @SerializedName("decoration")
    public List<? extends RoomDecoration> LIZIZ;

    @SerializedName("canEdit")
    public boolean LIZJ;

    @SerializedName("prompt")
    public String LIZLLL;

    @SerializedName("font_configs")
    public List<C262390A9y> LJ;

    @SerializedName("default_content")
    public String LJFF;

    @SerializedName("default_decoration_text")
    public RoomDecoration LJI;

    @SerializedName("default_decoration")
    public RoomDecoration LJII;

    @SerializedName("decoration_mod")
    public List<? extends RoomDecoration> LJIIIIZZ;

    public final List<RoomDecoration> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final RoomDecoration LIZLLL() {
        return this.LJII;
    }

    public final RoomDecoration LJ() {
        return this.LJI;
    }

    public final List<C262390A9y> LJFF() {
        return this.LJ;
    }

    public final List<RoomDecoration> LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final List<RoomDecoration> LJIIIIZZ() {
        return this.LIZ;
    }

    public final boolean LJIIIZ() {
        return this.LIZJ;
    }

    public final void LJIIJ(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIJJI(String str) {
        this.LIZLLL = str;
    }

    public final RoomDecoration LIZ(long j) {
        Object next;
        List<? extends RoomDecoration> list = this.LIZIZ;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((RoomDecoration) next).getId() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RoomDecoration roomDecoration = (RoomDecoration) next;
            if (roomDecoration != null) {
                return roomDecoration;
            }
        }
        List<? extends RoomDecoration> list2 = this.LIZ;
        if (list2 == null) {
            return null;
        }
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((RoomDecoration) next2).getId() == j) {
                obj = next2;
                break;
            }
        }
        return (RoomDecoration) obj;
    }
}
