package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424370Gdk {
    public static final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        if (TextUtils.isEmpty(newFaceStickerBean.extra)) {
            return false;
        }
        try {
            String str = newFaceStickerBean.extra;
            if (str == null) {
                return false;
            }
            if (new JSONObject(str).optJSONArray("lora_ai_multi_person_template") == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mo.new50", "isMultiLora", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LIZLLL(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String str = newFaceStickerBean.extra;
        boolean zOptBoolean = false;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(newFaceStickerBean.extra, "{}")) {
            try {
                String str2 = newFaceStickerBean.extra;
                Intrinsics.checkNotNull(str2);
                zOptBoolean = new JSONObject(str2).optBoolean("is_note_image_template_sticker");
                return zOptBoolean;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mo.new50", "isNoteImageTemplateProp", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }

    public static final boolean LIZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String str = newFaceStickerBean.extra;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(newFaceStickerBean.extra, "{}")) {
            try {
                String str2 = newFaceStickerBean.extra;
                Intrinsics.checkNotNull(str2);
                String strOptString = new JSONObject(str2).optString("aigc_type");
                if (Intrinsics.areEqual(strOptString, "lora_ai")) {
                    return true;
                }
                if (Intrinsics.areEqual(strOptString, "lora_ai_ugc")) {
                    return true;
                }
                return false;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mo.new50", "isLoraEffect", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static final boolean LIZJ(AnchorInfo anchorInfo) {
        Intrinsics.checkNotNullParameter(anchorInfo, "<this>");
        String extra = anchorInfo.getExtra();
        if (extra != null && extra.length() != 0 && !Intrinsics.areEqual(anchorInfo.getExtra(), "{}")) {
            try {
                String extra2 = anchorInfo.getExtra();
                Intrinsics.checkNotNull(extra2);
                if (new JSONObject(extra2).optInt("has_image_sticker") == 1) {
                    return true;
                }
                return false;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mo.new50", "isNoteImageTemplateProp", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
