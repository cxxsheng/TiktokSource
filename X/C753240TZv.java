package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;

/* renamed from: X.0TZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753240TZv {
    public static final String LIZ(BaseShortVideoContext baseShortVideoContext) {
        EditContextModel editContextModel;
        String creationId;
        if (baseShortVideoContext == null || (editContextModel = baseShortVideoContext.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
            return "";
        }
        return creationId;
    }
}
