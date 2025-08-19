package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInviteMessageItem;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShareResource;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0r7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1580530r7g {
    public static boolean d;
    public static boolean e;
    public final RoomContext a;
    public Disposable b;
    public Disposable c;

    public AbstractC1580530r7g(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.a = roomContext;
    }

    public static void LIZIZ(InterfaceC1579000r5D chatManager, InterfaceC1579180r5V channel, List list) {
        long jLongValue;
        int i;
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (list == null) {
            return;
        }
        List<C1585380rFV> listTake = CollectionsKt___CollectionsKt.take(list, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (C1585380rFV c1585380rFV : listTake) {
            ChannelInviteMessageItem channelInviteMessageItem = new ChannelInviteMessageItem();
            String str = c1585380rFV.LJII;
            Intrinsics.checkNotNullExpressionValue(str, "getUidString(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            channelInviteMessageItem.id = jLongValue;
            channelInviteMessageItem.name = c1585380rFV.LJFF;
            if (c1585380rFV.LIZLLL) {
                i = 1;
            } else {
                i = 2;
            }
            channelInviteMessageItem.type = i;
            arrayList.add(channelInviteMessageItem);
        }
        chatManager.rm0(channel.getChannelId(), CollectionsKt___CollectionsKt.toList(arrayList));
    }

    public final ShareParams LIZ(int i, long j, String shareText) {
        AbstractC1816306xC abstractC1816306xC;
        Map<String, String> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        Room value = this.a.getRoom().getValue();
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(value);
        c20675715oeBuildUponRoom.LJIJJ = false;
        c20675715oeBuildUponRoom.LJJIJ = j;
        if (shareText.length() > 0) {
            c20675715oeBuildUponRoom.LJIIZILJ = shareText;
        }
        c20675715oeBuildUponRoom.LJJIJL = ShareScene.LIVE;
        c20675715oeBuildUponRoom.LIZIZ = value.getId();
        HashMap<String, String> map3 = new HashMap<>();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(ILiveChatChannelLogger.class);
        if (filter != null && (map2 = filter.getMap()) != null) {
            map3.putAll(map2);
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        ImageModel toastBackground = null;
        if ((filter2 instanceof C921690Zz2) && (abstractC1816306xC = (AbstractC1816306xC) filter2) != null && (map = abstractC1816306xC.LIZ) != null) {
            map3.putAll(map);
        }
        c20675715oeBuildUponRoom.LJJJJI = map3;
        C1617670s5a c1617670s5a = new C1617670s5a();
        ShareResource shareResource = value.getShareResource();
        if (shareResource != null) {
            toastBackground = shareResource.getToastBackground();
        }
        c1617670s5a.LIZJ = toastBackground;
        c20675715oeBuildUponRoom.LJJJJIZL = c1617670s5a;
        c20675715oeBuildUponRoom.LJJIZ = "18109";
        HashMap<String, String> map4 = new HashMap<>();
        map4.put("room_type", String.valueOf(i));
        c20675715oeBuildUponRoom.LJJJ = map4;
        c20675715oeBuildUponRoom.LJJIJIIJI = true;
        c20675715oeBuildUponRoom.LIZIZ().putInt("aweType", 2104);
        ShareParams shareParamsLIZ = c20675715oeBuildUponRoom.LIZ();
        Intrinsics.checkNotNullExpressionValue(shareParamsLIZ, "build(...)");
        return shareParamsLIZ;
    }
}
