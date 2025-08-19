package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModelKt;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402220mU5 implements InterfaceC1400870mRu {
    public final IMomentPublishModel LIZ;

    @Override // X.InterfaceC1400870mRu
    public final InterfaceC1400570mRQ LIZ() {
        return C1400560mRP.LIZ;
    }

    public C1402220mU5(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = publishModel;
    }

    @Override // X.InterfaceC1400870mRu
    public final Uri LJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strFrontFilePath = IMomentPublishModelKt.frontFilePath(this.LIZ);
        if (strFrontFilePath == null) {
            strFrontFilePath = "";
        }
        Uri uriFromFile = Uri.fromFile(new File(strFrontFilePath));
        if (uriFromFile == null) {
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        return uriFromFile;
    }
}
