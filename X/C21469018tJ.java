package X;

import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21469018tJ {
    public static final /* synthetic */ int LIZ = 0;

    public static VideoAd LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (LiveAd.Companion.isLiveAdType(ExtensionsKt.getAdType(jsonObject))) {
            return new LiveAd(jsonObject);
        }
        return new VideoAd(jsonObject);
    }
}
