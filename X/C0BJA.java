package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BJA extends C1627510sLS {
    public static final /* synthetic */ int d = 0;
    public final Map<String, Boolean> b = new LinkedHashMap();
    public AbstractC272200Aet c;

    public final boolean Zk1(LiveEndInfo liveEndInfo, String str, int i) {
        String idStr;
        List<Room> listLJJIIJ;
        String idStr2;
        List<Room> listLIZJ;
        Room room;
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        if (str == null || !liveEndInfo.canShowTabliveGuideView() || Intrinsics.areEqual(((LinkedHashMap) this.b).get(str), Boolean.TRUE)) {
            return false;
        }
        C0B27 tabliveGuideData = liveEndInfo.getTabliveGuideData();
        if (tabliveGuideData == null || (listLIZJ = tabliveGuideData.LIZJ()) == null || (room = listLIZJ.get(0)) == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        AbstractC272200Aet abstractC272200Aet = this.c;
        if (abstractC272200Aet != null && (listLJJIIJ = abstractC272200Aet.LJJIIJ()) != null) {
            int i2 = i - 1;
            if (i2 < 0) {
                i2 = 0;
            }
            int size = i + 1;
            if (size >= listLJJIIJ.size()) {
                size = listLJJIIJ.size() - 1;
            }
            if (i2 <= size) {
                while (true) {
                    Room room2 = listLJJIIJ.get(i2);
                    if (room2 != null) {
                        idStr2 = room2.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    if (Intrinsics.areEqual(idStr2, idStr)) {
                        return false;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }
}
