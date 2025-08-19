package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Te2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755790Te2 {
    public final IMStoryPublisher LIZ;
    public final Runnable LIZIZ;
    public final IImPublishShareService.IPublishShareCallBack<Boolean> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C755790Te2)) {
            return false;
        }
        C755790Te2 c755790Te2 = (C755790Te2) obj;
        return Intrinsics.areEqual(this.LIZ, c755790Te2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c755790Te2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c755790Te2.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Runnable runnable = this.LIZIZ;
        int iHashCode2 = (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31;
        IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack = this.LIZJ;
        return iHashCode2 + (iPublishShareCallBack != null ? iPublishShareCallBack.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompilerData(iMStoryPublisher=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(", publishShareCallBack=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C755790Te2(IMStoryPublisher iMStoryPublisher, RunnableC755820Te5 runnableC755820Te5, IImPublishShareService.IPublishShareCallBack iPublishShareCallBack) {
        Intrinsics.checkNotNullParameter(iMStoryPublisher, "iMStoryPublisher");
        this.LIZ = iMStoryPublisher;
        this.LIZIZ = runnableC755820Te5;
        this.LIZJ = iPublishShareCallBack;
    }
}
