package com.bytedance.android.livelite.room;

import X.AbstractC279990ArS;
import X.C0B2E;
import X.C538401wZ;
import X.InterfaceC279980ArR;
import android.os.Bundle;
import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveLiteRoomListProvider extends AbstractC279990ArS {
    public final Bundle LIZIZ;
    public final C538401wZ LIZJ;
    public final ArrayList<Room> LIZLLL;
    public final ArrayList<Bundle> LJ;
    public final ArrayList<FeedItem> LJFF;
    public FeedExtra LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public boolean LJIIJJI;
    public final Map<String, Object> LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Bundle LJIILL;

    @Override // X.AbstractC279990ArS
    public final void LIZ() {
        super.LIZ();
        this.LJ.clear();
        this.LIZLLL.clear();
        this.LJIIJJI = false;
    }

    public final void LJI() {
        String str;
        FeedExtra feedExtra = this.LJI;
        if ((feedExtra != null && !feedExtra.hasMore) || this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 544);
        final ALambdaS890S0100000_6 aLambdaS890S0100000_62 = new ALambdaS890S0100000_6(this, 543);
        final C538401wZ c538401wZ = this.LIZJ;
        String enterFromMerge = this.LJIILIIL;
        String enterMethod = this.LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIIJ);
        FeedExtra feedExtra2 = this.LJI;
        if (feedExtra2 != null && feedExtra2.g != 0) {
            str = "_loadmore";
        } else {
            str = "_refresh";
        }
        sb.append(str);
        String reqFrom = StringBuilderCache.release(sb);
        String anchorId = this.LJIIIIZZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIIIZ);
        sb2.append("&is_draw=1");
        String url = StringBuilderCache.release(sb2);
        Map<String, Object> extras = this.LJIIL;
        c538401wZ.getClass();
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extras, "extras");
        new Function1<Pair<List<? extends FeedItem>, FeedExtra>, Unit>() { // from class: com.bytedance.android.livelite.room.DrawRoomListModel$getRoomList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<List<? extends FeedItem>, FeedExtra> pair) {
                final Pair<List<? extends FeedItem>, FeedExtra> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                TransmitHandler transmitHandler = c538401wZ.LIZ;
                final Function1<Pair<List<? extends FeedItem>, FeedExtra>, Unit> function1 = aLambdaS890S0100000_6;
                transmitHandler.post(new Runnable() { // from class: X.01wc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function1.invoke(it);
                    }
                });
                return Unit.INSTANCE;
            }
        };
        new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livelite.room.DrawRoomListModel$getRoomList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                final Throwable th2 = th;
                TransmitHandler transmitHandler = c538401wZ.LIZ;
                final Function1<Throwable, Unit> function1 = aLambdaS890S0100000_62;
                transmitHandler.post(new Runnable() { // from class: X.01UV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function1.invoke(th2);
                    }
                });
                return Unit.INSTANCE;
            }
        };
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(enterFromMerge);
        sb3.append('-');
        sb3.append(enterMethod);
        StringBuilderCache.release(sb3);
    }

    public static void LJ(FeedItem feedItem) {
        int i = feedItem.type;
        if (i == 1 || i == 2) {
            C0B2E c0b2e = feedItem.item;
            if (c0b2e instanceof Room) {
                Intrinsics.checkNotNull(c0b2e, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                Room room = (Room) c0b2e;
                room.setLog_pb(feedItem.logPb);
                room.setRequestId(feedItem.resId);
                room.isFromRecommendCard = feedItem.isRecommendCard;
                room.liveReason = feedItem.liveReason;
                room.adRawString = feedItem.adRawString;
            }
        }
    }

    public final int LJFF(long j) {
        Iterator<Bundle> it = this.LJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            Bundle next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (next.getLong("live.intent.extra.ROOM_ID", 0L) == j) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // X.AbstractC279990ArS
    public final int LIZIZ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        long roomId = room.getRoomId();
        int iLJFF = LJFF(roomId);
        if (iLJFF < 0) {
            return -1;
        }
        this.LIZLLL.remove(iLJFF);
        this.LJ.remove(iLJFF);
        this.LJFF.remove(iLJFF);
        if (roomId == this.LJII) {
            LIZJ(room);
        }
        LIZLLL(room, iLJFF);
        Iterator it = ((HashSet) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279980ArR) it.next()).LIZ(room, iLJFF);
        }
        return LJFF(roomId);
    }

    public final void LIZJ(Room room) {
        String string = this.LIZIZ.getString("anchor_id", "");
        if (string != null && string.length() != 0) {
            room.setOwnerUserIdString(string);
        }
        long j = this.LIZIZ.getLong("anchor_aid", 0L);
        if (j != 0) {
            room.appId = j;
        }
        if (StringUtils.isEmpty(this.LIZIZ.getString("live.intent.extra.LOG_PB", ""))) {
            Bundle bundle = this.LIZIZ;
            bundle.putString("live.intent.extra.LOG_PB", bundle.getString("log_pb", ""));
        }
        String string2 = this.LIZIZ.getString("live.intent.extra.LOG_PB", "");
        if (string2 != null && string2.length() != 0) {
            room.setLog_pb(string2);
        }
        Bundle bundle2 = this.LIZIZ;
        Bundle bundle3 = this.LJIILL;
        String string3 = bundle2.getString("live.intent.extra.REQUEST_ID", "");
        Intrinsics.checkNotNull(string3);
        if (string3.length() <= 0) {
            string3 = bundle2.getString("request_id", "");
            Intrinsics.checkNotNull(string3);
            if (string3.length() > 0) {
                if (string3 == null) {
                    return;
                }
            } else {
                if (bundle3 == null) {
                    return;
                }
                string3 = bundle3.getString("live.intent.extra.REQUEST_ID", "");
                Intrinsics.checkNotNull(string3);
                if (string3.length() <= 0) {
                    string3 = bundle3.getString("request_id", "");
                    Intrinsics.checkNotNull(string3);
                    if (string3.length() <= 0) {
                        return;
                    }
                }
            }
        }
        if (string3.length() != 0) {
            room.setRequestId(string3);
        }
    }

    public final void LIZLLL(Room room, int i) {
        this.LIZLLL.add(i, room);
        Intrinsics.checkNotNullParameter(room, "room");
        Bundle bundle = new Bundle();
        bundle.putLong("live.intent.extra.ROOM_ID", room.getId());
        bundle.putString("action_type", "click");
        this.LJ.add(i, bundle);
        FeedItem feedItem = new FeedItem();
        feedItem.setRoom(room);
        this.LJFF.add(i, feedItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveLiteRoomListProvider(android.os.Bundle r13, java.lang.String r14, java.lang.String r15, com.bytedance.android.livesdkapi.depend.model.live.Room r16, kotlin.Pair<java.lang.String, java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.room.LiveLiteRoomListProvider.<init>(android.os.Bundle, java.lang.String, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room, kotlin.Pair):void");
    }
}
