package com.bytedance.android.livesdk.live.feedpersonalized;

import X.AbstractC272200Aet;
import X.C2359291HGy;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.utils.personalfeed.PersonalizedFeedUtils;
import com.bytedance.android.livesdkapi.feed.IPersonalizedContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class DrawRoomPersonalizedContext implements IPersonalizedContext {
    public static final /* synthetic */ int LJIIJ = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public long[] LJFF;
    public final HashMap<String, HashSet<Long>> LJI;
    public DrawRoomListModel LJII;
    public long LJIIIIZZ;
    public final long LJIIIZ;

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final void configCurrentContentCategory(Activity activity, int i) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final void configPreviewLandscapeEnter(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final long LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final Map<String, String> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_feed_time", String.valueOf(this.LJIIIZ));
        linkedHashMap.put("leave_feed_time", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("total_page_count", String.valueOf(this.LJ));
        return linkedHashMap;
    }

    public final void LJ() {
        if (this.LJIIIIZZ > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIIIZZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("status", ProfileManager.VERSION);
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "webcast_feed_cache");
            linkedHashMap.put("request_scene", "cache_preload");
            linkedHashMap.put("cost_time", String.valueOf(jElapsedRealtime));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_api", linkedHashMap, new Object[0]);
        }
    }

    public final void LIZLLL(long[] jArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jArr);
        sb.append(" visibleArray: [");
        sb.append(ArraysKt___ArraysKt.joinToString$default(this.LJFF, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        sb.append("]}");
        PersonalizedFeedUtils.logD("DrawRoomPersonalizedContext", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.feed.IPersonalizedContext
    public final void onItemShow(int i) {
        if (i < 0) {
            return;
        }
        while (true) {
            long[] jArr = this.LJFF;
            if (i < jArr.length) {
                break;
            }
            long[] jArr2 = new long[jArr.length * 2];
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            this.LJFF = jArr2;
        }
        do {
            long[] jArr3 = this.LJFF;
            if (jArr3[i] == 0) {
                jArr3[i] = System.currentTimeMillis() / 1000;
            }
            i--;
        } while (i >= 0);
    }

    public final void LJI(String realKey, ArrayList<Long> arrayList) {
        Observable observableLIZIZ;
        Intrinsics.checkNotNullParameter(realKey, "realKey");
        if (arrayList.isEmpty()) {
            return;
        }
        if (this.LJII == null) {
            this.LJII = new DrawRoomListModel();
        }
        if (this.LJII != null && (observableLIZIZ = DrawRoomListModel.LIZIZ(this.LIZ, arrayList, this.LIZIZ, realKey)) != null) {
            observableLIZIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS57S1000000_6(realKey, 9), 398), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(108), 398));
        }
    }

    public final void LJFF(HashSet<Long> readRoomSet, Function1<? super HashMap<String, HashSet<Long>>, Unit> function1) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(readRoomSet, "readRoomSet");
        HashMap<String, HashSet<Long>> map = this.LJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, HashSet<Long>> entry : map.entrySet()) {
            entry.getValue().removeAll(readRoomSet);
            if (entry.getValue().size() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            try {
                strSubstring = ((String) entry2.getKey()).substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) entry2.getKey(), "_", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.l.fee106.dra29", "upunr", "java/lang/Exception", ProfileManager.VERSION);
                strSubstring = (String) entry2.getKey();
            }
            LJI(strSubstring, new ArrayList<>((Collection) entry2.getValue()));
            function1.invoke(this.LJI);
        }
        this.LJI.clear();
    }

    public DrawRoomPersonalizedContext(long j, String enterAnchorId, Bundle roomArgs, AbstractC272200Aet abstractC272200Aet) {
        Intrinsics.checkNotNullParameter(enterAnchorId, "enterAnchorId");
        Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
        this.LIZ = j;
        this.LIZIZ = enterAnchorId;
        this.LIZJ = roomArgs;
        this.LJFF = new long[16];
        this.LJI = new HashMap<>();
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = System.currentTimeMillis();
    }
}
