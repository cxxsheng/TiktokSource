package X;

import com.bytedance.scene.Scene;
import com.bytedance.scene.group.GroupRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Du0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274731Du0 {
    public List<GroupRecord> LIZ = new ArrayList();
    public final Map<Scene, GroupRecord> LIZIZ = new HashMap();
    public final Map<String, GroupRecord> LIZJ = new HashMap();

    public final GroupRecord LIZ(Scene scene) {
        return (GroupRecord) ((HashMap) this.LIZIZ).get(scene);
    }
}
