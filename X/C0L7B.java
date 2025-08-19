package X;

import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.JumpType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7B {
    public static final void LIZ(CommonData commonData) {
        Intrinsics.checkNotNullParameter(commonData, "<this>");
        if (commonData.getInitialScene() != InitialScene.INITIALSCENE_INVALID) {
            return;
        }
        int type = commonData.getType();
        if (type != JumpType.JUMPTYPE_DUET_VIDEO.getValue() && type != JumpType.JUMPTYPE_USE_STICKER.getValue() && type != JumpType.JUMPTYPE_USE_CHALLENGE.getValue() && type != JumpType.JUMPTYPE_NORMAL.getValue() && type != JumpType.JUMPTYPE_DEFAULT.getValue()) {
            if (type != JumpType.JUMPTYPE_DOWNLOAD_VIDEO.getValue() && type != JumpType.JUMPTYPE_IMAGES.getValue()) {
                if (type == JumpType.JUMPTYPE_ALBUM.getValue()) {
                    commonData.setInitialScene(InitialScene.INITIALSCENE_ALBUM);
                    return;
                }
                return;
            }
            commonData.setInitialScene(InitialScene.INITIALSCENE_EDITOR);
            return;
        }
        commonData.setInitialScene(InitialScene.INITIALSCENE_CAMERA);
    }
}
