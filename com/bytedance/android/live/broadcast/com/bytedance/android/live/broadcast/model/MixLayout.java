package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MixLayout {
    public final List<AudioLayout> audio;
    public final List<VideoLayout> video;

    private Object[] getObjects() {
        return new Object[]{this.video, this.audio};
    }

    public final MixLayout copy(List<VideoLayout> video, List<AudioLayout> audio) {
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(audio, "audio");
        return new MixLayout(video, audio);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MixLayout) {
            return CheckNpe.checkEqual(((MixLayout) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MixLayout:%s,%s", getObjects());
    }

    public final List<AudioLayout> getAudio() {
        return this.audio;
    }

    public final List<VideoLayout> getVideo() {
        return this.video;
    }

    public MixLayout(List<VideoLayout> video, List<AudioLayout> audio) {
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.video = video;
        this.audio = audio;
    }
}
