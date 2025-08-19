package X;

import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.List;

/* renamed from: X.13Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20057013Sz implements InterfaceC20079613ah {
    public final /* synthetic */ VideoUrlModel LIZ;

    @Override // X.InterfaceC20079613ah
    public final int getBitRate() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ String getGearName() {
        return "";
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ int getQualityType() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ void getUri() {
    }

    @Override // X.InterfaceC20079613ah
    public final int LIZ() {
        return this.LIZ.getCodecType();
    }

    @Override // X.InterfaceC20079613ah
    public final String LIZIZ() {
        return this.LIZ.getOriginUri();
    }

    @Override // X.InterfaceC20079613ah
    public final String getKey() {
        return this.LIZ.getUrlKey();
    }

    @Override // X.InterfaceC20079613ah
    public final long getSize() {
        return this.LIZ.getSize();
    }

    @Override // X.InterfaceC20079613ah
    public final List<String> getUrls() {
        return this.LIZ.getUrlList();
    }

    @Override // X.InterfaceC20079613ah
    public final int getHeight() {
        return this.LIZ.getHeight().intValue();
    }

    @Override // X.InterfaceC20079613ah
    public final int getWidth() {
        return this.LIZ.getWidth().intValue();
    }

    public C20057013Sz(VideoUrlModel videoUrlModel) {
        this.LIZ = videoUrlModel;
    }
}
