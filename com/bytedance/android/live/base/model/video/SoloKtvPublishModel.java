package com.bytedance.android.live.base.model.video;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SoloKtvPublishModel {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SoloKtvPublishModel) {
            return CheckNpe.checkEqual(((SoloKtvPublishModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoloKtvPublishModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public SoloKtvPublishModel(String videoPath, String shootWay, String title, List<String> challenges, String creationId, Map<String, String> anchorInfo, String songName, String enterFrom, String recordType, String templateType, String mvType, String mvId) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(mvType, "mvType");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        this.LIZ = videoPath;
        this.LIZIZ = shootWay;
        this.LIZJ = title;
        this.LIZLLL = challenges;
        this.LJ = creationId;
        this.LJFF = anchorInfo;
        this.LJI = songName;
        this.LJII = enterFrom;
        this.LJIIIIZZ = recordType;
        this.LJIIIZ = templateType;
        this.LJIIJ = mvType;
        this.LJIIJJI = mvId;
    }
}
