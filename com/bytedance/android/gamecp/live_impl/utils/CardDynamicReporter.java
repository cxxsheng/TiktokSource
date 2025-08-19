package com.bytedance.android.gamecp.live_impl.utils;

import X.C19699211vX;
import X.InterfaceC1162204Zt;
import android.os.SystemClock;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS47S2000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CardDynamicReporter {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;

    public final void LIZ(HashMap<String, String> pParams) {
        String str;
        long j;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        Intrinsics.checkNotNullParameter(pParams, "pParams");
        HashMap map = new HashMap();
        RoomContext roomContext = (RoomContext) this.LIZIZ.getValue();
        if (roomContext != null && (interfaceC1162204ZtHl1 = roomContext.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_introducing", str);
        map.putAll(pParams);
        CharSequence charSequence = (CharSequence) map.get("from");
        if (charSequence == null || charSequence.length() == 0) {
            map.put("from", "android");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C19699211vX c19699211vX = (C19699211vX) this.LIZ.getValue();
        if (c19699211vX != null) {
            j = c19699211vX.L0;
        } else {
            j = 0;
        }
        map.put("duration", String.valueOf(jElapsedRealtime - j));
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJJII("dygame_tech_explain_full_link_event", map);
    }

    public CardDynamicReporter(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS47S2000000_39(roomId, uniqueKey, 4));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS47S2000000_39(roomId, uniqueKey, 5));
    }
}
