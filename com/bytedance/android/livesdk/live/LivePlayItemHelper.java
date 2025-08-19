package com.bytedance.android.livesdk.live;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.utils.personalfeed.PersonalizedFeedUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LivePlayItemHelper {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LIZJ = "";
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(88));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(87));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(89));

    public final void LIZLLL(String str) {
        String str2;
        this.LIZIZ = true;
        this.LJ = true;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.LIZJ = str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartRoom roomId:");
        sb.append(str);
        sb.append(", isPersonalRoom:");
        sb.append(this.LIZLLL);
        sb.append(", ");
        ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb));
    }

    public final void LJ(String str) {
        this.LIZIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopRoom roomId:");
        sb.append(str);
        sb.append(", isPersonalRoom:");
        sb.append(this.LIZLLL);
        sb.append(", isConsumed:");
        sb.append(this.LJ);
        ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb));
    }

    public final boolean LIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dumpStopRoomOpt roomId:");
        sb.append(this.LIZJ);
        sb.append(", isInRoom:");
        sb.append(this.LIZIZ);
        sb.append(", optStopRoom:");
        sb.append(this.LJFF.getValue());
        sb.append(", act:");
        sb.append(activity);
        ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb));
        if (activity == null || !LIZJ(activity)) {
            return true;
        }
        return this.LIZIZ;
    }

    public final boolean LIZIZ(Activity activity) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canInterceptRoomStop roomId:");
        sb.append(this.LIZJ);
        sb.append(", isInRoom:");
        sb.append(this.LIZIZ);
        sb.append(", optStopRoom:");
        sb.append(this.LJFF.getValue());
        sb.append(", act:");
        sb.append(activity);
        ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb));
        if (this.LIZ || activity == null) {
            return false;
        }
        if (!LIZJ(activity)) {
            if (((Boolean) this.LJI.getValue()).booleanValue() && Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.detail.ui.DetailActivity")) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isDetailActivityMode, isDetailPreview:");
            sb2.append(z);
            ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb2));
            if (!z) {
                return false;
            }
        }
        return !this.LIZIZ;
    }

    public final boolean LIZJ(Activity activity) {
        boolean z = false;
        if (((Boolean) this.LJFF.getValue()).booleanValue() && (Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivity") || Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivityV2"))) {
            PersonalizedFeedUtils.LIZ.getClass();
            if (!PersonalizedFeedUtils.LIZ().LJII() || ((this.LIZLLL && !this.LJ) || (((Boolean) this.LJII.getValue()).booleanValue() && !this.LJ))) {
                z = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLiveActivityMode, liveMode:");
        sb.append(z);
        sb.append(", isPersonalRoom:");
        sb.append(this.LIZLLL);
        sb.append(", isConsumed:");
        sb.append(this.LJ);
        ALogger.i("LivePlayItemHelper", StringBuilderCache.release(sb));
        return z;
    }

    public final void LJFF(Bundle bundle, RoomSession roomSession) {
        Long lValueOf;
        boolean z;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        this.LIZJ = String.valueOf(lValueOf);
        if (roomSession != null) {
            z = roomSession.LJJLIIIJL;
        } else {
            z = false;
        }
        this.LIZ = z;
        if (bundle != null) {
            this.LIZLLL = Intrinsics.areEqual(bundle.getString("extra_content_category", "0"), "6");
        }
    }
}
