package com.benchmark.port;

/* loaded from: classes36.dex */
public final class BTCFeature {
    public static final BTCFeature LIZJ;
    public static final BTCFeature LIZLLL;
    public static final BTCFeature LJ;
    public static final BTCFeature LJFF;
    public static final BTCFeature LJI;
    public static final BTCFeature LJII;
    public static final BTCFeature LJIIIIZZ;
    public static final BTCFeature LJIIIZ;
    public static final BTCFeature LJIIJ;
    public static final BTCFeature LJIIJJI;
    public static final BTCFeature LJIIL;
    public static final BTCFeature LJIILIIL;
    public final String LIZ;
    public final BTCFeatureKind LIZIZ;

    /* loaded from: classes21.dex */
    public enum BTCFeatureKind {
        UNKNOWN,
        FLOAT,
        STRING,
        BOOLEAN
    }

    static {
        BTCFeatureKind bTCFeatureKind = BTCFeatureKind.FLOAT;
        LIZJ = new BTCFeature("overall_score", bTCFeatureKind);
        LIZLLL = new BTCFeature("cpu_score", bTCFeatureKind);
        LJ = new BTCFeature("gpu_score", bTCFeatureKind);
        LJFF = new BTCFeature("memory_score", bTCFeatureKind);
        LJI = new BTCFeature("video_score", bTCFeatureKind);
        LJII = new BTCFeature("io_score", bTCFeatureKind);
        LJIIIIZZ = new BTCFeature("video_play_scene", bTCFeatureKind);
        LJIIIZ = new BTCFeature("app_launch_scene", bTCFeatureKind);
        LJIIJ = new BTCFeature("video_record_scene", bTCFeatureKind);
        LJIIJJI = new BTCFeature("temp", bTCFeatureKind);
        LJIIL = new BTCFeature("battery", bTCFeatureKind);
        LJIILIIL = new BTCFeature("remain_memory", bTCFeatureKind);
    }

    public BTCFeature(String str, BTCFeatureKind bTCFeatureKind) {
        this.LIZ = str;
        this.LIZIZ = bTCFeatureKind;
    }
}
