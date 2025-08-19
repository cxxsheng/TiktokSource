package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0L9F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9F {
    public static Map LIZ(InteractStickerStruct interactStickerStruct) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_share_to_story", ProfileManager.VERSION);
        linkedHashMap.put("is_from_share", ProfileManager.VERSION);
        Object obj = null;
        try {
            VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
            if (videoShareInfoStruct != null) {
                str2 = videoShareInfoStruct.extra;
            } else {
                str2 = null;
            }
            objCreateFailure = new JSONObject(str2).optString("share_from_open");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.sha53", "isshfoppla1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (Intrinsics.areEqual(objCreateFailure, "open_platform")) {
            linkedHashMap.put("from_third_app", ProfileManager.VERSION);
            try {
                VideoShareInfoStruct videoShareInfoStruct2 = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct2 != null) {
                    str = videoShareInfoStruct2.extra;
                } else {
                    str = null;
                }
                objCreateFailure2 = new JSONObject(str).optString("open_platform_client_key");
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.uti.sha53", "oppla1k", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            String str3 = (String) obj;
            if (!TextUtils.isEmpty(str3)) {
                if (str3 == null) {
                    str3 = "";
                }
                linkedHashMap.put("open_platform_client_key", str3);
            }
            return linkedHashMap;
        }
        linkedHashMap.put("from_third_app", "0");
        return linkedHashMap;
    }
}
