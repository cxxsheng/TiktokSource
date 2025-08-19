package X;

import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0wf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793400wf1 {
    public final List<C1793390wf0> LIZ;

    public AbstractC1793400wf1() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(new C1793390wf0(MiniGamePermissions.RECORD_AUDIO.getPermissionId(), "microphone"));
        copyOnWriteArrayList.add(new C1793390wf0(MiniGamePermissions.LOCATION.getPermissionId(), "location"));
        this.LIZ = copyOnWriteArrayList;
    }
}
