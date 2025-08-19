package X;

import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13T0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13T0 implements InterfaceC20079613ah {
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
    public final /* synthetic */ int getHeight() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ int getQualityType() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ void getUri() {
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ int getWidth() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final long getSize() {
        return this.LIZ.getSize();
    }

    @Override // X.InterfaceC20079613ah
    public final int LIZ() {
        if (this.LIZ.getCodecType() == 1) {
            return 1;
        }
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final String LIZIZ() {
        String originUri = this.LIZ.getOriginUri();
        if (originUri == null) {
            return "";
        }
        return originUri;
    }

    @Override // X.InterfaceC20079613ah
    public final String getKey() {
        String urlKey = this.LIZ.getUrlKey();
        if (urlKey == null) {
            return "";
        }
        return urlKey;
    }

    @Override // X.InterfaceC20079613ah
    public final List<String> getUrls() {
        List<String> urlList = this.LIZ.getUrlList();
        if (urlList == null) {
            return new ArrayList();
        }
        return urlList;
    }

    public C13T0(VideoUrlModel videoUrlModel) {
        this.LIZ = videoUrlModel;
    }
}
