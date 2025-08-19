package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0L9E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9E {
    public static final boolean LIZ(Aweme aweme) {
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs != null && (!(interactStickerStructs instanceof Collection) || !interactStickerStructs.isEmpty())) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                Intrinsics.checkNotNull(interactStickerStruct);
                Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
                VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct != null && (str = videoShareInfoStruct.extra) != null) {
                    try {
                        objCreateFailure = new JSONObject(str).optString("share_from_open");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.ut.com79", "isshfoppla1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    if (Intrinsics.areEqual(objCreateFailure, "open_platform")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final String LIZIZ(Aweme aweme) {
        String str;
        String str2;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs == null) {
            return null;
        }
        String str3 = null;
        for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
            Intrinsics.checkNotNull(interactStickerStruct);
            Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
            VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
            if (videoShareInfoStruct != null && (str2 = videoShareInfoStruct.extra) != null) {
                try {
                    objCreateFailure = new JSONObject(str2).optString("open_platform_client_key");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.ut.com79", "oppla1k", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                str = (String) objCreateFailure;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                str3 = str;
            }
        }
        return str3;
    }
}
