package X;

import com.ss.android.ugc.aweme.property.GeneralPostDownloadConfig;

/* renamed from: X.1FNK, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FNK {
    public static final C1FNJ LIZ;
    public static final C1FNJ LIZIZ;
    public static final C1FNJ LIZJ;
    public static final C1FNJ LIZLLL;
    public static final C1FNJ LJ;
    public static final C1FNJ LJFF;
    public static final C1FNJ LJI;

    static {
        C1FNJ c1fnjLIZ = C1FNI.LIZ.LIZ("cache", C1FNP.LIZ);
        LIZ = c1fnjLIZ;
        LIZIZ = c1fnjLIZ.LIZ("aigc/preload_effect_cover", new C1FNN(14));
        LIZJ = c1fnjLIZ.LIZ("generate_video_by_picture_cache", new C1FNN(7));
        LIZLLL = c1fnjLIZ.LIZ("extract_audio", new C1FNN(7));
        LJ = c1fnjLIZ.LIZ("general_post", new C1FNN(((C0LCH) GeneralPostDownloadConfig.LIZIZ.getValue()).LIZ()));
        LJFF = c1fnjLIZ.LIZ("poi_extract_frame", new C1FNN(3));
        LJI = c1fnjLIZ.LIZ("aigc/fusion", new C1FNN(7));
    }
}
