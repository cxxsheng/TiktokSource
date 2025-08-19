package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791050Uto {

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZ;

    @SerializedName("latest_use_time")
    public long LIZIZ;

    @SerializedName("latest_use_count")
    public final ArrayList<C791080Utr> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C791050Uto)) {
            return false;
        }
        C791050Uto c791050Uto = (C791050Uto) obj;
        return Intrinsics.areEqual(this.LIZ, c791050Uto.LIZ) && this.LIZIZ == c791050Uto.LIZIZ && Intrinsics.areEqual(this.LIZJ, c791050Uto.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ArrayList<C791080Utr> arrayList = this.LIZJ;
        return i + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentEmoji(description=");
        sb.append(this.LIZ);
        sb.append(", latestUseTime=");
        sb.append(this.LIZIZ);
        sb.append(", latestUseCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final ArrayList<C791080Utr> LIZJ() {
        return this.LIZJ;
    }

    public C791050Uto() {
        this(null, 0L, new ArrayList());
    }

    public final long LIZLLL() {
        ArrayList<C791080Utr> arrayList = this.LIZJ;
        long jLIZ = 0;
        if (arrayList != null) {
            Iterator<C791080Utr> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C791080Utr next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                jLIZ += next.LIZ();
            }
        }
        return jLIZ;
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public C791050Uto(String str, long j, ArrayList<C791080Utr> arrayList) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = arrayList;
    }

    public final float LIZ(long j, int i, C791060Utp shortcutEmojiParams) {
        Intrinsics.checkNotNullParameter(shortcutEmojiParams, "shortcutEmojiParams");
        try {
            float fLIZ = shortcutEmojiParams.LIZ();
            float fLIZIZ = shortcutEmojiParams.LIZIZ();
            try {
                return (float) (Math.pow((fLIZ * ((float) ((0.4f + (0.6f * Math.exp(((((System.currentTimeMillis() - this.LIZIZ) / 1000.0f) / 3600.0f) / 24.0f) * (-0.5f)))) * ((LIZLLL() - 0.0f) / (j - 0.0f))))) + 1.0f, shortcutEmojiParams.LIZJ()) * Math.pow(1 + (fLIZIZ * (i / 100.0f)), shortcutEmojiParams.LIZLLL()));
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.se.em.rec19.rec132", "cal5sho8sco", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return 1.0f;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
