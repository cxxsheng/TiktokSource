package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841940xvJ {
    public static final String LIZIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        return sharePackage.getExtras().getString("enter_from");
    }

    public static final BaseContent LIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("share_cur_content");
        if (serializable instanceof BaseContent) {
            return (BaseContent) serializable;
        }
        return null;
    }

    public static final void LIZJ(SharePackage sharePackage, Serializable serializable) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        if (serializable == null) {
            return;
        }
        sharePackage.getExtras().putSerializable("share_cur_content", serializable);
    }
}
