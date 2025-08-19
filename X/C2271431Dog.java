package X;

import com.bytedance.retrofit2.Call;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.visionsearch.model.data.AwemeRoom;
import com.ss.android.ugc.aweme.visionsearch.model.data.LiveUser;
import com.ss.android.ugc.aweme.visionsearch.model.data.Room;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271431Dog {
    public static final Map<Integer, C2268161DjP> LIZ = new LinkedHashMap();

    public static List LIZJ() {
        C2268161DjP c2268161DjP = (C2268161DjP) ((LinkedHashMap) LIZ).get(Integer.valueOf(VisionSearchSharedViewModel.g));
        if (c2268161DjP != null) {
            List list = (List) ((LinkedHashMap) c2268161DjP.LIZIZ).get(c2268161DjP.LIZ);
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }
        return new ArrayList();
    }

    public static void LIZIZ() {
        C2268161DjP c2268161DjP = (C2268161DjP) ((LinkedHashMap) LIZ).get(Integer.valueOf(VisionSearchSharedViewModel.g));
        if (c2268161DjP != null) {
            ((LinkedHashMap) c2268161DjP.LIZIZ).clear();
            ((LinkedHashMap) c2268161DjP.LIZIZ).clear();
            c2268161DjP.LIZ = "";
            Iterator it = ((ArrayList) c2268161DjP.LIZJ).iterator();
            while (it.hasNext()) {
                ((Call) it.next()).cancel();
            }
            ((ArrayList) c2268161DjP.LIZJ).clear();
        }
    }

    public static void LIZ(String str, List list) {
        Long lValueOf;
        Map<Integer, C2268161DjP> map = LIZ;
        C2268161DjP c2268161DjP = (C2268161DjP) ((LinkedHashMap) map).get(Integer.valueOf(VisionSearchSharedViewModel.g));
        if (c2268161DjP == null) {
            c2268161DjP = new C2268161DjP();
            map.put(Integer.valueOf(VisionSearchSharedViewModel.g), c2268161DjP);
        }
        if (str != null) {
            c2268161DjP.LIZ = str;
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Room room = (Room) it.next();
                    AwemeRoom awemeRoom = new AwemeRoom();
                    awemeRoom.aid = String.valueOf(room.getId());
                    awemeRoom.awemeType = 101;
                    User user = new User();
                    LiveUser owner = room.getOwner();
                    if (owner != null) {
                        lValueOf = Long.valueOf(owner.getUid());
                    } else {
                        lValueOf = null;
                    }
                    user.setUid(String.valueOf(lValueOf));
                    user.roomId = room.getId();
                    user.roomCover = room.getCover();
                    awemeRoom.userInfo = user;
                    awemeRoom.room = room;
                    JsonObject jsonObjectLIZ = C554901zE.LIZ(awemeRoom);
                    if (jsonObjectLIZ != null) {
                        String string = jsonObjectLIZ.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        arrayList.add(string);
                    }
                }
            }
            List<String> arrayList2 = (List) ((LinkedHashMap) c2268161DjP.LIZIZ).get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                c2268161DjP.LIZIZ.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
        }
    }
}
