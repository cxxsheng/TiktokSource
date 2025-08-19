package cn.ever.cloud.android.config;

/* loaded from: classes34.dex */
public enum SourceFrom {
    TUCHONG(2),
    EVERPHOTO(3),
    JIANYING(5),
    HERO(7),
    CARTERNET(8),
    TTVIDEO(9),
    DOUYIN(12);

    public final long sourceFromLong;

    public final long getSourceFromLong() {
        return this.sourceFromLong;
    }

    SourceFrom(long j) {
        this.sourceFromLong = j;
    }
}
