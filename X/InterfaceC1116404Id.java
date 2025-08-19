package X;

import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import io.reactivex.functions.Consumer;

/* renamed from: X.04Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public interface InterfaceC1116404Id extends InterfaceC275220Ajl, C04KJ, ITrackData, InterfaceC1445020nb7 {
    void CD0();

    void Fg1(boolean z);

    void JD(C1118804Jb c1118804Jb);

    void Kr();

    void Np();

    AbsRoomEngine Oi0();

    void QO(WidgetLevel widgetLevel);

    void Rf0(C04JM c04jm);

    boolean Y7();

    void bindEngineWithPlayerClient();

    void checkBlackScreenBeforeLeave();

    RoomSession getRoomSession();

    Boolean isPrePullStream();

    boolean isVisible();

    void jB0();

    void mF();

    void notifyEndRoomByScroll();

    void re(boolean z);

    <T> void registerRxBus(Class<T> cls, Consumer<T> consumer);

    <T> void registerRxBusSync(Class<T> cls, Consumer<T> consumer);

    void we1();
}
