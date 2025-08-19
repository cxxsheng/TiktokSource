package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.image.ImageAlbumUseTemplateAnchor;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342040kv1 {
    public static boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        if (newFaceStickerBean != null) {
            try {
                String str = newFaceStickerBean.extra;
                if (str != null) {
                    return new JSONObject(str).optBoolean("is_note_image_template_sticker");
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.w.ire", "isnot4sti", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static <Data> boolean LIZ(InterfaceC1342270kvO<Data> interfaceC1342270kvO, NewFaceStickerBean data, Bundle bundle) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!ImageAlbumUseTemplateAnchor.getEnable()) {
            return false;
        }
        if (!bundle.getBoolean("extra_is_image_template_sticker", false) && !interfaceC1342270kvO.LIZIZ(data)) {
            return false;
        }
        return true;
    }
}
