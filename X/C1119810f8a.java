package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119810f8a implements InterfaceC20079613ah {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    @Override // X.InterfaceC20079613ah
    public final int LIZ() {
        return 0;
    }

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
    public final long getSize() {
        return 0L;
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ void getUri() {
    }

    @Override // X.InterfaceC20079613ah
    public final /* synthetic */ int getWidth() {
        return 0;
    }

    @Override // X.InterfaceC20079613ah
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20079613ah
    public final String getKey() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20079613ah
    public final List<String> getUrls() {
        return this.LIZJ;
    }

    public C1119810f8a(String templateId, String videoUri, List<String> urlList) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        this.LIZ = templateId;
        this.LIZIZ = videoUri;
        this.LIZJ = urlList;
    }
}
