package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NavigatorInfoStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027530cjk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        if (aweme == null || (specialImageStruct = aweme.specialImageInfo) == null || specialImageStruct.imageType != 1) {
            return null;
        }
        return "product";
    }

    public static String LIZIZ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        String str;
        JSONObject jSONObject;
        if (aweme == null || (specialImageStruct = aweme.specialImageInfo) == null || specialImageStruct.imageType != 1 || (str = specialImageStruct.extraInfo) == null) {
            return null;
        }
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ev.fee209", "tjsonobornu", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("post_type");
    }

    public static String LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        String str;
        NavigatorInfoStruct navigatorInfoStruct;
        if (!C896403Vn.LIZ(aweme)) {
            return null;
        }
        if (aweme == null || (list = aweme.images) == null) {
            return "";
        }
        boolean z = false;
        String strRelease = "";
        for (ImageUrlStruct imageUrlStruct : list) {
            ImageExtraStruct imageExtraStruct = imageUrlStruct.imageExtra;
            if (imageExtraStruct != null && imageExtraStruct.navigatorInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(',');
                ImageExtraStruct imageExtraStruct2 = imageUrlStruct.imageExtra;
                if (imageExtraStruct2 == null || (navigatorInfoStruct = imageExtraStruct2.navigatorInfo) == null || (str = navigatorInfoStruct.navigatorName) == null) {
                    str = "";
                }
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else if (!z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("商品图");
                strRelease = StringBuilderCache.release(sb2);
                z = true;
            }
        }
        return strRelease;
    }
}
