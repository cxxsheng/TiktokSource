package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0S1S, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1S {
    public static final String LIZ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        return LJFF(stickerItemModel, null);
    }

    public static final String LIZIZ(StickerItemModel stickerItemModel) throws JSONException {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("alpha", 1.0d);
            jSONObject2.put("visible", true);
            jSONObject2.put("flip_x", false);
            jSONObject2.put("flip_y", false);
            jSONObject.put("info_sticker_default_params", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf36", "buistiexjfonle", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final String LIZLLL(float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pos_x", 0.0d);
            jSONObject2.put("pos_y", 0.0d);
            jSONObject2.put("scale", Float.valueOf(f));
            jSONObject2.put("rotate", 0.0d);
            jSONObject2.put("alpha", 1.0d);
            jSONObject2.put("visible", true);
            jSONObject2.put("flip_x", false);
            jSONObject2.put("flip_y", false);
            jSONObject.put("info_sticker_default_params", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf36", "ginijfosca1poi", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final void LIZJ(StickerItemModel stickerItemModel, C713810RsW stickerParams) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        Intrinsics.checkNotNullParameter(stickerParams, "stickerParams");
        stickerParams.LJFF = stickerItemModel.currentOffsetX;
        stickerParams.LJI = stickerItemModel.currentOffsetY;
        stickerParams.LJIIIZ = stickerItemModel.scale;
        stickerParams.LJII = -stickerItemModel.rotateAngle;
    }

    public static final void LJ(String fontType, InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(infoStickerModel, "<this>");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        infoStickerModel.mFontType = fontType;
        C0T36.LJIIIIZZ().getClass();
        C1371380lgL c1371380lgLLJ = C0T36.LJ(fontType);
        if (c1371380lgLLJ != null) {
            infoStickerModel.mFontId = c1371380lgLLJ.LJIILIIL.getEffectId();
            infoStickerModel.mFontPath = c1371380lgLLJ.LJIILIIL.getUnzipPath();
        } else {
            infoStickerModel.mFontId = "";
            infoStickerModel.mFontPath = "";
        }
    }

    public static final String LJFF(StickerItemModel stickerItemModel, Float f) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            float f2 = 2;
            float f3 = 1;
            jSONObject2.put("pos_x", (stickerItemModel.currentOffsetX * f2) - f3);
            jSONObject2.put("pos_y", -((stickerItemModel.currentOffsetY * f2) - f3));
            Object objValueOf = f;
            if (f == null) {
                objValueOf = Double.valueOf(stickerItemModel.scale);
            }
            jSONObject2.put("scale", objValueOf);
            jSONObject2.put("rotate", -stickerItemModel.rotateAngle);
            jSONObject2.put("alpha", 1.0d);
            jSONObject2.put("visible", true);
            jSONObject2.put("flip_x", false);
            jSONObject2.put("flip_y", false);
            float f4 = stickerItemModel.normalizedWidth;
            if (f4 > 0.0f) {
                jSONObject2.put("normalized_width", Float.valueOf(f4));
            }
            float f5 = stickerItemModel.normalizedHeight;
            if (f5 > 0.0f) {
                jSONObject2.put("normalized_height", Float.valueOf(f5));
            }
            jSONObject.put("info_sticker_default_params", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf36", "tistiexj", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
