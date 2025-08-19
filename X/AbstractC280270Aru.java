package X;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import com.bytedance.android.livelite.room.LiveLiteRoomListProvider;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC280270Aru extends AbstractC280300Arx {
    public final AbstractC279990ArS a;
    public final C280280Arv b;
    public final RenamedArrayMap c;

    public abstract void LJJI(Room room, int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((LiveLiteRoomListProvider) this.a).LJ.size();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Arv, java.lang.Object] */
    public AbstractC280270Aru(AbstractC279990ArS roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        this.a = roomList;
        ?? r1 = new InterfaceC279980ArR() { // from class: X.0Arv
            @Override // X.InterfaceC279980ArR
            public final void onChange() {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // X.InterfaceC279980ArR
            public final void LIZ(Room room, int i) {
                Intrinsics.checkNotNullParameter(room, "room");
                this.LIZ.LJJI(room, i);
            }
        };
        this.b = r1;
        ((HashSet) roomList.LIZ).add(r1);
        this.c = new RenamedArrayMap();
    }

    @Override // X.AbstractC280300Arx, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            super.finishUpdate(container);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv745", "fin1u", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.LIZIZ().e("LiveLitePagerAdapter", e);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof LiveLiteCoverView) {
            AbstractC279990ArS abstractC279990ArS = this.a;
            Bundle roomArgs = ((LiveLiteCoverView) obj).getExtra();
            LiveLiteRoomListProvider liveLiteRoomListProvider = (LiveLiteRoomListProvider) abstractC279990ArS;
            liveLiteRoomListProvider.getClass();
            Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
            int iLJFF = liveLiteRoomListProvider.LJFF(roomArgs.getLong("live.intent.extra.ROOM_ID", -1L));
            if (iLJFF >= 0) {
                return iLJFF;
            }
        }
        return -2;
    }

    @Override // X.AbstractC280300Arx, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        RenamedArrayMap renamedArrayMap = this.c;
        Bundle bundle = ((LiveLiteRoomListProvider) this.a).LJ.get(i);
        Intrinsics.checkNotNullExpressionValue(bundle, "get(...)");
        String strLIZ = C277250An2.LIZ(bundle);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type com.bytedance.android.livelite.view.LiveLiteCoverView");
        renamedArrayMap.put(strLIZ, objInstantiateItem);
        return objInstantiateItem;
    }

    @Override // X.AbstractC280300Arx, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof LiveLiteCoverView) {
            LiveLiteCoverView liveLiteCoverView = (LiveLiteCoverView) obj;
            liveLiteCoverView.LJIIIZ();
            this.c.remove(C277250An2.LIZ(liveLiteCoverView.getExtra()));
        }
        super.destroyItem(container, i, obj);
    }
}
