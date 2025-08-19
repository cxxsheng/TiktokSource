package X;

import android.graphics.drawable.Animatable;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884260z1Z implements InterfaceC1884280z1b {
    public String LIZ = "";
    public final /* synthetic */ InterfaceC1884280z1b LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ Map<String, String> LIZLLL;

    @Override // X.InterfaceC1884280z1b
    public final void onRelease(String str) {
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.onRelease(str);
        }
    }

    @Override // X.InterfaceC1884280z1b
    public final void LIZLLL(String str, ImageInfo imageInfo) {
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZLLL(str, imageInfo);
        }
    }

    @Override // X.InterfaceC1884280z1b
    public final void onIntermediateImageFailed(String str, Throwable th) {
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.onIntermediateImageFailed(str, th);
        }
    }

    public C1884260z1Z(InterfaceC1884280z1b interfaceC1884280z1b, String str, Map<String, String> map) {
        this.LIZIZ = interfaceC1884280z1b;
        this.LIZJ = str;
        this.LIZLLL = map;
    }

    @Override // X.InterfaceC1884280z1b
    public final void LIZ(Object obj, String str, boolean z, String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.LIZ = imageUrl;
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZ(obj, str, z, imageUrl);
        }
    }

    @Override // X.InterfaceC1884280z1b
    public final void LIZIZ(long j, String str, Throwable th, boolean z) {
        String message;
        String str2 = this.LIZJ;
        boolean z2 = C1884240z1X.LIZ;
        Map<String, String> map = this.LIZLLL;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C1884240z1X.LJFF(str2, false, j, z, map, message, this.LIZ);
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZIZ(j, str, th, z);
        }
    }

    @Override // X.InterfaceC1884280z1b
    public final void LIZJ(String str, ImageInfo imageInfo, Animatable animatable, long j, boolean z) {
        String str2 = this.LIZJ;
        boolean z2 = C1884240z1X.LIZ;
        C1884240z1X.LJFF(str2, true, j, z, this.LIZLLL, "", this.LIZ);
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZJ(str, imageInfo, animatable, j, z);
        }
    }
}
