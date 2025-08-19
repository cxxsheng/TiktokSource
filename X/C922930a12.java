package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveLifeModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922930a12 {
    public static final /* synthetic */ C922930a12 LIZ = new C922930a12();

    public static boolean LIZ(PreviewExtendArea previewExtendArea) {
        String str;
        LiveLifeModel liveLifeModel;
        String str2;
        LiveLifeModel liveLifeModel2;
        if (previewExtendArea != null && (liveLifeModel2 = previewExtendArea.getLiveLifeModel()) != null) {
            str = liveLifeModel2.a;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "3") || previewExtendArea == null || (liveLifeModel = previewExtendArea.getLiveLifeModel()) == null || (str2 = liveLifeModel.a) == null || str2.length() <= 0) {
            return false;
        }
        return true;
    }
}
