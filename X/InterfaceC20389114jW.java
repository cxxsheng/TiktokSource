package X;

import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.14jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20389114jW {
    boolean insertOrUpdateMemberRead(String str, Map<Long, ? extends ParticipantIndexInfo> map, NeedUpdateReadStateItem needUpdateReadStateItem);

    void insertOrUpdateMemberReadIndex(String str, Map<Long, ? extends ParticipantIndexInfo> map);

    HashMap<String, HashMap<Long, ParticipantIndexInfo>> loadConList(List<String> list);

    Map<Long, ParticipantIndexInfo> loadIndexInfoToMap(String str, Map<Long, ParticipantIndexInfo> map);

    void removeMember(String str, List<Long> list);
}
