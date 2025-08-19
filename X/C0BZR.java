package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZR implements C0BZX {
    public final /* synthetic */ PreRequestManager LIZ;

    public C0BZR(PreRequestManager preRequestManager) {
        this.LIZ = preRequestManager;
    }

    @Override // X.C0BZX
    public final void LIZ(List<String> userIds) {
        IRoom value;
        Intrinsics.checkNotNullParameter(userIds, "userIds");
        this.LIZ.getClass();
        if (!PreRequestManager.LIZ()) {
            return;
        }
        InterfaceC1162204Zt<IRoom> room = this.LIZ.LIZ.getRoom();
        if ((room == null || (value = room.getValue()) == null || !value.isMergeVSRoom()) && C0BZV.LIZ.getValue().LIZJ()) {
            ((ArrayList) this.LIZ.LJI).clear();
            ((ArrayList) this.LIZ.LJI).addAll(userIds);
            PreRequestManager preRequestManager = this.LIZ;
            Iterator it = ((ArrayList) preRequestManager.LJI).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (((LinkedHashMap) preRequestManager.LIZJ).get(str) == null) {
                    preRequestManager.LJII(str, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreRequestManager onLinkAnchorsChanged, preRequest anchorId : ");
                    sb.append(str);
                    ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
                }
            }
        }
    }
}
