package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768960TzH {
    public final VideoFrameCache LIZ;
    public final JediPairEvent<NLETrackSlot, Integer> LIZIZ;
    public final int LIZJ;
    public final JediIntEvent LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C768960TzH)) {
            return false;
        }
        C768960TzH c768960TzH = (C768960TzH) obj;
        return Intrinsics.areEqual(this.LIZ, c768960TzH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c768960TzH.LIZIZ) && this.LIZJ == c768960TzH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c768960TzH.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JediPairEvent<NLETrackSlot, Integer> jediPairEvent = this.LIZIZ;
        return ((((iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyAdjustRangeState(videoFrameCache=");
        sb.append(this.LIZ);
        sb.append(", slotPair=");
        sb.append(this.LIZIZ);
        sb.append(", currentPlayTime=");
        sb.append(this.LIZJ);
        sb.append(", startTimeInTrack=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C768960TzH(VideoFrameCache videoFrameCache, JediPairEvent<NLETrackSlot, Integer> jediPairEvent, int i, JediIntEvent startTimeInTrack) {
        Intrinsics.checkNotNullParameter(videoFrameCache, "videoFrameCache");
        Intrinsics.checkNotNullParameter(startTimeInTrack, "startTimeInTrack");
        this.LIZ = videoFrameCache;
        this.LIZIZ = jediPairEvent;
        this.LIZJ = i;
        this.LIZLLL = startTimeInTrack;
    }

    public static C768960TzH LIZ(C768960TzH c768960TzH, JediPairEvent jediPairEvent, int i, JediIntEvent startTimeInTrack, int i2) {
        VideoFrameCache videoFrameCache;
        if ((i2 & 1) != 0) {
            videoFrameCache = c768960TzH.LIZ;
        } else {
            videoFrameCache = null;
        }
        if ((i2 & 2) != 0) {
            jediPairEvent = c768960TzH.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i = c768960TzH.LIZJ;
        }
        if ((i2 & 8) != 0) {
            startTimeInTrack = c768960TzH.LIZLLL;
        }
        c768960TzH.getClass();
        Intrinsics.checkNotNullParameter(videoFrameCache, "videoFrameCache");
        Intrinsics.checkNotNullParameter(startTimeInTrack, "startTimeInTrack");
        return new C768960TzH(videoFrameCache, jediPairEvent, i, startTimeInTrack);
    }
}
