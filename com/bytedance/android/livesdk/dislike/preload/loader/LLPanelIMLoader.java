package com.bytedance.android.livesdk.dislike.preload.loader;

import X.AbstractC1891307Me;
import X.C04YG;
import X.C078C;
import X.C07MS;
import X.C1585380rFV;
import X.C1606010rmm;
import X.C1891507Mg;
import X.InterfaceC1162704Zy;
import X.InterfaceC1892007Ml;
import X.InterfaceC20610315e6;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.preload.loader.LLPanelIMLoader;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LLPanelIMLoader extends AbstractC1891307Me {
    public final String LIZLLL;
    public final CompositeDisposable LJ;
    public List<C07MS> LJFF;

    @Override // X.AbstractC1891307Me
    public final void LIZJ() {
        this.LJ.clear();
        this.LJFF.clear();
    }

    @Override // X.AbstractC1891307Me
    public final void LIZIZ() {
        RxUtilKt.LIZIZ(this.LIZ.LIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 758), 498)), this.LJ);
    }

    @Override // X.AbstractC1891307Me
    public final List<C07MS> LIZLLL() {
        final int showShare;
        IRoomAuthStatus roomAuthStatus;
        final ArrayList arrayList = new ArrayList();
        IRoom iRoom = this.LIZJ;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
            showShare = roomAuthStatus.getShowShare();
        } else {
            showShare = 0;
        }
        C1606010rmm.LIZIZ.user().loadRecentContact(25, new InterfaceC20610315e6() { // from class: X.07Ma
            @Override // X.InterfaceC20610315e6
            public final void onLoadError(Throwable th) {
                ALogger.e(this.LIZ.LIZLLL, th);
            }

            @Override // X.InterfaceC20610315e6
            public final void onLoadSuccess(List<C1585380rFV> list) {
                ActionsManager actionsManagerLIZIZ = this.LIZ.LIZ.LIZIZ();
                if (actionsManagerLIZIZ != null) {
                    LLPanelIMLoader lLPanelIMLoader = this.LIZ;
                    int i = showShare;
                    List<C07MS> list2 = arrayList;
                    if (list != null) {
                        boolean z = true;
                        if (!list.isEmpty()) {
                            if (lLPanelIMLoader.LJ(ItemIdentity.IM_MESSAGE.getKey())) {
                                for (C1585380rFV contact : list) {
                                    Intrinsics.checkNotNullParameter(contact, "contact");
                                    list2.add(new C1891507Mg(contact, new C06U3(actionsManagerLIZIZ, contact), ItemType.IM_MESSAGE));
                                }
                            }
                            if (i != 2 && lLPanelIMLoader.LJ(ItemIdentity.MORE_FRIENDS.getKey())) {
                                list2.add(actionsManagerLIZIZ.LJIILL());
                            }
                            List<C07MS> list3 = lLPanelIMLoader.LJFF;
                            lLPanelIMLoader.LJFF = list2;
                            if (list3.size() == list2.size()) {
                                int i2 = 0;
                                for (Object obj : list3) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    C07MS c07ms = (C07MS) obj;
                                    C07MS c07ms2 = list2.get(i2);
                                    if ((c07ms2 instanceof C1891507Mg) && (c07ms instanceof C1891507Mg) && !TextUtils.equals(((C1891507Mg) c07ms2).LIZJ.LJII, ((C1891507Mg) c07ms).LIZJ.LJII)) {
                                        z = false;
                                    }
                                    i2 = i3;
                                }
                                if (z) {
                                    return;
                                }
                            }
                            LivePanelsOptUtil.LIZJ("更新im数据");
                            lLPanelIMLoader.LJFF();
                            lLPanelIMLoader.LIZ.LJJJIL();
                        }
                    }
                }
            }
        });
        return this.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        Fragment fragment;
        List<C07MS> list;
        C1891507Mg c1891507Mg;
        if (((Boolean) this.LIZ.LIZ().d).booleanValue() && (fragment = this.LIZ.getFragment()) != null && (list = this.LJFF) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                C1585380rFV c1585380rFV = null;
                if (!it.hasNext()) {
                    break;
                }
                C07MS c07ms = (C07MS) it.next();
                if ((c07ms instanceof C1891507Mg) && (c1891507Mg = (C1891507Mg) c07ms) != null) {
                    c1585380rFV = c1891507Mg.LIZJ;
                }
                arrayList.add(c1585380rFV);
            }
            if (!arrayList.isEmpty()) {
                LivePanelsOptUtil.LIZJ("刷新IM状态");
                C1606010rmm.LIZIZ.user().fetchActiveStatusList(fragment, arrayList);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLPanelIMLoader(InterfaceC1892007Ml session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = "LLPanelIMLoader";
        this.LJ = new CompositeDisposable();
        this.LJFF = new ArrayList();
    }

    public final boolean LJ(String str) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZIZ, 0L, 2);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.LongPressPanel, str)) {
            return true;
        }
        return false;
    }
}
