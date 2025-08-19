package com.bytedance.android.livesdk.interactivity.medialink.ui.window;

import X.C068O;
import X.C17IO;
import X.C17JI;
import X.C17JM;
import X.C17JR;
import X.C20893716ii;
import X.C267270ASs;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1702406ep;
import Y.AConsumerS130S0100000_43;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.network.LinkCrossRoomApi;
import com.bytedance.android.livesdk.interactivity.medialink.widget.mixer.WindowsPosition;
import com.bytedance.android.livesdk.message.model.AnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiEnlargeWidget extends C068O implements C17IO, OnMessageListener {
    public final C17JI b;
    public final long c;
    public final CompositeDisposable d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public boolean i;

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onCreate();
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onDestroy();
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.d.clear();
    }

    public final boolean Ig() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h > new SSettingKey<Integer>() { // from class: X.0UnH
        }.getValue().intValue() * 1000) {
            this.h = jCurrentTimeMillis;
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a61d);
        return false;
    }

    @Override // X.C17IO
    public final String Sa() {
        String idString;
        String idString2;
        AnchorLinkUser anchorLinkUser;
        C17JI c17ji = this.b;
        List<AnchorLinkUser> onlineUserList = c17ji.getOnlineUserList();
        Intrinsics.checkNotNullExpressionValue(onlineUserList, "getOnlineUserList(...)");
        Iterator<T> it = onlineUserList.iterator();
        do {
            idString = null;
            if (it.hasNext()) {
                anchorLinkUser = (AnchorLinkUser) it.next();
                User user = anchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
            } else {
                List<AnchorLinkUser> listLIZ = c17ji.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ, "getWaitingList(...)");
                Iterator<T> it2 = listLIZ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) it2.next();
                    User user2 = anchorLinkUser2.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, this.e)) {
                        String interactId = anchorLinkUser2.getInteractId();
                        if (interactId != null) {
                            return interactId;
                        }
                    }
                }
                return "";
            }
        } while (!Intrinsics.areEqual(idString, this.e));
        String interactId2 = anchorLinkUser.getInteractId();
        if (interactId2 == null) {
            return "";
        }
        return interactId2;
    }

    @Override // X.C17IO
    public final boolean LLLLJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (LLLIL(uid) && !this.g) {
            return true;
        }
        return false;
    }

    @Override // X.C17IO
    public final boolean LLLIL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (uid.length() != 0 && !Intrinsics.areEqual("0", uid)) {
            return Intrinsics.areEqual(this.e, uid);
        }
        if (!Intrinsics.areEqual(this.e, "")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        AnchorUpdateLayoutContent anchorUpdateLayoutContent;
        boolean z;
        boolean z2;
        if (iMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            if (linkerMessage.mScene == 17 && linkerMessage.mType == 51) {
                MediaMultiAnchorLinkContext.o.getClass();
                MediaMultiAnchorLinkContext mediaMultiAnchorLinkContextLIZIZ = C20893716ii.LIZIZ();
                if (mediaMultiAnchorLinkContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) mediaMultiAnchorLinkContextLIZIZ.f.LIZ(mediaMultiAnchorLinkContextLIZIZ, MediaMultiAnchorLinkContext.p[4])) != null && ((Number) interfaceC1162304Zu.getValue()).intValue() >= 4 && (anchorUpdateLayoutContent = linkerMessage.anchorUpdateLayoutContent) != null) {
                    int i = anchorUpdateLayoutContent.anchorLayoutRange;
                    if (i < AnchorUpdateLayoutContent.AnchorLayoutRange.values().length && i >= 0) {
                        AnchorUpdateLayoutContent.AnchorLayoutRange.values();
                    }
                    int i2 = anchorUpdateLayoutContent.updateLayoutType;
                    if (i2 < AnchorUpdateLayoutContent.UpdateAnchorLayoutType.values().length && i2 >= 0) {
                        AnchorUpdateLayoutContent.UpdateAnchorLayoutType.values();
                    }
                    if (anchorUpdateLayoutContent.anchorUILayout == AnchorUpdateLayoutContent.AnchorUILayout.AnchorUILayout1V3.ordinal()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String updateUserID = anchorUpdateLayoutContent.getUpdateUserID();
                    if (anchorUpdateLayoutContent.anchorLayoutRange == AnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom.ordinal()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Jg(updateUserID, "update_layout_message", z, z2, true);
                }
            }
        }
    }

    @Override // X.C17IO
    public final Map<String, WindowsPosition> g2(List<String> linkIdList) {
        boolean z;
        List listListOf;
        final String interactId;
        String idString;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(linkIdList, "linkIdList");
        if (this.e.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (!z) {
            ArrayList arrayList = (ArrayList) linkIdList;
            if (arrayList.size() >= 2 && this.f) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size != 3) {
                            if (size != 4) {
                                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new WindowsPosition[]{WindowsPosition.FOUR_LEFT_TOP, WindowsPosition.FOUR_RIGHT_TOP, WindowsPosition.FOUR_RIGHT_BOTTOM, WindowsPosition.FOUR_LEFT_BOTTOM});
                            } else {
                                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new WindowsPosition[]{WindowsPosition.FOUR_LEFT_TOP, WindowsPosition.FOUR_RIGHT_TOP, WindowsPosition.FOUR_RIGHT_BOTTOM, WindowsPosition.FOUR_LEFT_BOTTOM});
                            }
                        } else {
                            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new WindowsPosition[]{WindowsPosition.THREE_LEFT, WindowsPosition.THREE_RIGHT_TOP, WindowsPosition.THREE_RIGHT_BOTTOM});
                        }
                    } else {
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new WindowsPosition[]{WindowsPosition.TWO_LEFT, WindowsPosition.TWO_RIGHT});
                    }
                } else {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(WindowsPosition.SINGLE);
                }
                AnchorLinkUser guestInfo = this.b.getGuestInfo(this.e, null);
                if (guestInfo == null || (interactId = guestInfo.getInteractId()) == null) {
                    interactId = "";
                }
                MediaMultiAnchorLinkContext.o.getClass();
                final String strLIZJ = C20893716ii.LIZJ();
                if (strLIZJ == null) {
                    List<AnchorLinkUser> onlineUserList = this.b.getOnlineUserList();
                    Intrinsics.checkNotNullExpressionValue(onlineUserList, "getOnlineUserList(...)");
                    Iterator<T> it = onlineUserList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        User user = ((AnchorLinkUser) next).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        RoomContext roomContext = this.a;
                        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                            ownerUserIdString = value.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                            obj = next;
                            break;
                        }
                    }
                    AnchorLinkUser anchorLinkUser = (AnchorLinkUser) obj;
                    if (anchorLinkUser == null || (strLIZJ = anchorLinkUser.getInteractId()) == null) {
                        strLIZJ = "0";
                    }
                }
                if (guestInfo == null && Intrinsics.areEqual(this.e, C267270ASs.LIZIZ()) && interactId.length() == 0) {
                    interactId = strLIZJ;
                }
                for (String str : CollectionsKt___CollectionsKt.sortedWith(linkIdList, new Comparator<String>(strLIZJ, interactId) { // from class: X.17Jh
                    public final String a;
                    public final String b;

                    {
                        Intrinsics.checkNotNullParameter(strLIZJ, "selfLinkerID");
                        Intrinsics.checkNotNullParameter(interactId, "enlargeLinkerID");
                        this.a = strLIZJ;
                        this.b = interactId;
                    }

                    @Override // java.util.Comparator
                    public final int compare(String str2, String str3) {
                        String str4 = str2;
                        String str5 = str3;
                        if (TextUtils.equals(this.b, str4)) {
                            return -1;
                        }
                        if (!TextUtils.equals(this.b, str5)) {
                            if (TextUtils.equals(this.a, str4)) {
                                return -1;
                            }
                            if (!TextUtils.equals(this.a, str5)) {
                                return 0;
                            }
                            return 1;
                        }
                        return 1;
                    }
                })) {
                    if (TextUtils.equals(str, interactId)) {
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(listListOf, 0);
                        if (orNull == null) {
                            orNull = WindowsPosition.IGNORE;
                        }
                        linkedHashMap.put(str, orNull);
                    } else if (TextUtils.equals(str, strLIZJ)) {
                        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(listListOf, 1);
                        if (orNull2 == null) {
                            orNull2 = WindowsPosition.IGNORE;
                        }
                        linkedHashMap.put(str, orNull2);
                    } else {
                        Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(listListOf, linkedHashMap.size());
                        if (orNull3 == null) {
                            orNull3 = WindowsPosition.IGNORE;
                        }
                        linkedHashMap.put(str, orNull3);
                    }
                }
                return linkedHashMap;
            }
        }
        return null;
    }

    public MediaMultiEnlargeWidget(C17JI userCenter, long j) {
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.b = userCenter;
        this.c = j;
        this.d = new CompositeDisposable();
        this.e = "";
        AnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = AnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        AnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown;
        C267270ASs.LIZIZ();
    }

    @Override // X.C17IO
    public final void LLLLII(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!Ig()) {
            return;
        }
        Kg(uid, z, false);
    }

    @Override // X.C17IO
    public final void LLLLLILLIL(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!Ig()) {
            return;
        }
        Kg(uid, z, true);
    }

    public final void Kg(String str, boolean z, boolean z2) {
        AnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType;
        if (this.i) {
            return;
        }
        this.i = true;
        System.currentTimeMillis();
        if (z) {
            if (z2) {
                updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeMyStream;
            } else {
                updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeAllStream;
            }
        } else if (z2) {
            updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeMyStream;
        } else {
            updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeAllStream;
        }
        LinkCrossRoomApi linkCrossRoomApi = (LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class);
        int iOrdinal = updateAnchorLayoutType.ordinal();
        long j = this.c;
        MediaMultiAnchorLinkContext.o.getClass();
        RxUtilKt.LIZIZ(((InterfaceC1419010mvA) linkCrossRoomApi.updateAnchorLayout(iOrdinal, j, C20893716ii.LIZ(), str).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 385), 214), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 386), 214)), this.d);
    }

    public final void Jg(String str, String str2, boolean z, boolean z2, boolean z3) {
        UILayout uILayout;
        this.f = z;
        if (!z) {
            str = "";
        }
        this.e = str;
        this.g = z2;
        if (z) {
            uILayout = UILayout.Enlarge;
        } else {
            uILayout = UILayout.Normal;
        }
        C17JR.a4.getClass();
        C17JR c17jrLIZ = C17JM.LIZ();
        if (c17jrLIZ != null) {
            c17jrLIZ.E3(uILayout, str2, z3);
        }
    }
}
