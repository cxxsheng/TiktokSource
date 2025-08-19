package com.bytedance.android.livesdk.chatroom.relateinsert;

import X.AbstractC272200Aet;
import X.InterfaceC1117404In;
import X.InterfaceC1121404Kb;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RelateLiveInsertPresenter implements InterfaceC1121404Kb {
    public static final Long LJIIIIZZ = new SSettingKey<Long>() { // from class: X.04Sm
    }.getValue();
    public final InterfaceC1117404In LIZ;
    public final Bundle LIZIZ;
    public final AbstractC272200Aet LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public Room LJI;
    public final ArrayList<Long> LJII;

    @Override // X.InterfaceC1121404Kb
    public final void dispose() {
        ALogger.d("RelateLiveInsertPresenter_", "dispose");
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LJFF;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.LJFF = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    @Override // X.InterfaceC1121404Kb
    public final boolean LIZ(long j) {
        long id;
        if (!this.LJII.contains(Long.valueOf(j))) {
            Room room = this.LJI;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            if (id != j) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r4
      0x002e: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:9:0x002c, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1121404Kb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r7, io.reactivex.disposables.Disposable r8) {
        /*
            r6 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "disposable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.dispose()
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            java.lang.String r5 = ""
            if (r2 == 0) goto L2b
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L2e
        L2b:
            r4 = r5
            if (r2 == 0) goto L3f
        L2e:
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L3f
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3f
            r5 = r0
        L3f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startTiming  enterFromMerge = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "   enterMethod = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RelateLiveInsertPresenter_"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto La4
            java.lang.String r0 = "live_cell"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L74
            java.lang.String r0 = "video_head"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto La4
        L74:
            r6.LJFF = r8
            r6.LJI = r7
            java.lang.Long r1 = com.bytedance.android.livesdk.chatroom.relateinsert.RelateLiveInsertPresenter.LJIIIIZZ
            java.lang.String r0 = "DELAY_TIME"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            long r1 = r1.longValue()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r1 = io.reactivex.Observable.timer(r1, r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.subscribeOn(r0)
            kotlin.jvm.internal.ALambdaS29S2100000_2 r2 = new kotlin.jvm.internal.ALambdaS29S2100000_2
            r0 = 0
            r2.<init>(r6, r4, r5, r0)
            Y.AConsumerS90S0100000_2 r1 = new Y.AConsumerS90S0100000_2
            r0 = 48
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r6.LIZLLL = r0
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.relateinsert.RelateLiveInsertPresenter.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room, io.reactivex.disposables.Disposable):void");
    }

    public RelateLiveInsertPresenter(InterfaceC1117404In liveRoomListener, Bundle roomArgs, AbstractC272200Aet abstractC272200Aet) {
        Intrinsics.checkNotNullParameter(liveRoomListener, "liveRoomListener");
        Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
        this.LIZ = liveRoomListener;
        this.LIZIZ = roomArgs;
        this.LIZJ = abstractC272200Aet;
        this.LJII = new ArrayList<>();
    }
}
