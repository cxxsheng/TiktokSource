package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTabComponent$listener$1;
import java.util.List;
import java.util.Set;

/* renamed from: X.0Aqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC279550Aqk {
    void LIZIZ(List<Room> list);

    void LIZJ(int i);

    void LJ();

    String LJFF();

    long LJI();

    void LJII(LiveHomeTabComponent$listener$1 liveHomeTabComponent$listener$1);

    void LJIIIIZZ(boolean z);

    void LJIIIZ(String str);

    void LJIIJ();

    void LJIIJJI();

    void LJIIL(LiveHomeTabComponent$listener$1 liveHomeTabComponent$listener$1);

    void LJIILJJIL(List<Room> list);

    int getContentCategory();

    MutableLiveData<Integer> getDataUpdate();

    List<Room> getPrecessRoomList();

    List<Room> getRoomList();

    boolean isLandscape();

    void markPositionChange(int i, long j);

    void onRestoreItem();

    void onStoreItem(Set<String> set);

    void positionChange();

    void removeRoom(long j);

    void setDraw(int i);

    void setDrawRoomId(long j);

    void setLandscape(boolean z);

    void triggerLoadMore(int i);
}
