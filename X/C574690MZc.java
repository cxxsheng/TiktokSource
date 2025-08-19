package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MicroAppInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;

/* renamed from: X.0MZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574690MZc {
    public static void LIZ(ShareWebContent shareWebContent) {
        String schema;
        MicroAppInfo microAppInfo = shareWebContent.getMicroAppInfo();
        if (microAppInfo != null) {
            schema = microAppInfo.getSchema();
        } else {
            schema = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(schema)) {
            InterfaceC1721890ung miniApp = PlatformAbility.LIZIZ.getMiniApp();
            if (schema == null) {
                schema = "";
            }
            miniApp.preloadMiniApp(schema);
        }
    }
}
