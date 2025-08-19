package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;

/* renamed from: X.06ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1806706ve {
    public static final /* synthetic */ int LIZ = 0;

    public static C1807106vi LIZ(Object obj) {
        String content;
        IRoomAuthStatusStyle iRoomAuthStatusStyle;
        if (obj instanceof C1873007Fd) {
            C1873007Fd c1873007Fd = (C1873007Fd) obj;
            int i = c1873007Fd.LIZ;
            if (i != 3 || (iRoomAuthStatusStyle = c1873007Fd.LIZJ) == null || (content = iRoomAuthStatusStyle.getContent()) == null) {
                content = "";
            }
            return new C1807106vi(i, "ROOM_AUTH", content);
        }
        if (obj instanceof C1807106vi) {
            return (C1807106vi) obj;
        }
        return null;
    }
}
