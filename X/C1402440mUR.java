package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mUR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1402440mUR implements InterfaceC1400700mRd {
    public final IMomentPublishModel LIZ;

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return C1400580mRR.LIZIZ(this);
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        Integer canvasHeight = this.LIZ.getCanvasHeight();
        if (canvasHeight != null) {
            return canvasHeight.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        Integer canvasWidth = this.LIZ.getCanvasWidth();
        if (canvasWidth != null) {
            return canvasWidth.intValue();
        }
        return 0;
    }

    public C1402440mUR(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = publishModel;
    }

    @Override // X.InterfaceC1400700mRd
    public Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String filePath = this.LIZ.getFilePath();
        if (filePath == null) {
            filePath = "";
        }
        Uri uriFromFile = Uri.fromFile(new File(filePath));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return uriFromFile;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }
}
