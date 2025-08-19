package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.0as7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC955840as7 {
    boolean LIZ();

    IRoom LIZIZ();

    boolean LLFZ();

    Long getAutoCover();

    long getId();

    String getLabels();

    IBaseUser getOwner();

    String getOwnerUserIdStr();

    String getRequestId();

    IRoomOthersData getRoomExtra();

    LiveMode getStreamType();

    boolean isMediaRoom();
}
