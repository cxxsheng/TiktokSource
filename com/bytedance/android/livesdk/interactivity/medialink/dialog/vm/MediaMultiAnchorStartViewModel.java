package com.bytedance.android.livesdk.interactivity.medialink.dialog.vm;

import X.C04YG;
import X.C0CPA;
import X.C0CPB;
import X.C17I7;
import X.C17JI;
import X.C17JY;
import X.C20933116p4;
import X.C21051717Jo;
import X.C306510Bt8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC21048517Ii;
import X.InterfaceC306520Bt9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiAnchorStartViewModel extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public final InterfaceC21048517Ii a;
    public final C17JI b;
    public final IMessageManager c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData g;
    public final Lazy h;
    public final C17JY i;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C17JI c17ji = this.b;
        if (c17ji != null) {
            c17ji.LIZLLL(this.i);
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.a;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LIZIZ((C17I7) this.h.getValue());
        }
    }

    public final List<User> Yk1() {
        List<AnchorLinkUser> onlineUserList;
        C17JI c17ji = this.b;
        if (c17ji != null && (onlineUserList = c17ji.getOnlineUserList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
            Iterator<T> it = onlineUserList.iterator();
            while (it.hasNext()) {
                User user = ((AnchorLinkUser) it.next()).getUser();
                Intrinsics.checkNotNull(user, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
                arrayList.add(user);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.17JX, X.17JY] */
    public MediaMultiAnchorStartViewModel() {
        C20933116p4 c20933116p4LJLJLJ;
        C17JI linkUserCenter;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Room> room;
        C04YG c04yg = RoomContext.R9;
        IMessageManager value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            room.getValue();
        }
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null) {
            c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ();
        } else {
            c20933116p4LJLJLJ = null;
        }
        this.a = c20933116p4LJLJLJ;
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null) {
            linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter();
        } else {
            linkUserCenter = 0;
        }
        this.b = linkUserCenter;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL2.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        }
        this.c = value;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 89));
        this.h = lazy;
        ?? r1 = new C21051717Jo() { // from class: X.17JY
            @Override // X.C21051717Jo, X.C17JX
            public final void LIZJ(int i, List<AnchorLinkUser> list) {
                this.a.f.postValue(Boolean.TRUE);
            }
        };
        this.i = r1;
        if (c20933116p4LJLJLJ != null) {
            c20933116p4LJLJLJ.LJ((C17I7) lazy.getValue());
        }
        if (linkUserCenter != 0) {
            linkUserCenter.LJ(r1);
        }
    }
}
