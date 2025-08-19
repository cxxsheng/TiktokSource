package X;

import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Ilc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396931Ilc implements InterfaceC1401630mT8 {
    public final IMomentPublishModel LIZ;

    @Override // X.InterfaceC1401630mT8
    public final IMomentPublishModel getPublishModel() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean LJIILL() {
        return this.LIZ.isIdleOrFailed();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isPublishRunning() {
        return this.LIZ.isPublishRunning();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isValid() {
        String filePath = this.LIZ.getFilePath();
        if (filePath == null || StringsKt__StringsKt.isBlank(filePath)) {
            return false;
        }
        String filePath2 = this.LIZ.getFilePath();
        if (filePath2 == null) {
            filePath2 = "";
        }
        return new File(filePath2).exists();
    }

    public C2396931Ilc(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = publishModel;
    }
}
