package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736800vBj extends C1744380vNx {
    public static final C1736800vBj LJFF = new C1736800vBj();

    public final void LJ(String filePath, Message msg, ShareLocationContent locationContent) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(locationContent, "locationContent");
        C1737090vCC c1737090vCC = new C1737090vCC(msg, locationContent);
        c1737090vCC.h = filePath;
        c1737090vCC.e = System.currentTimeMillis();
        LIZ(c1737090vCC);
    }
}
