package X;

import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.config.LIVE_SCALE_XY_RATIO_ON_MOBILE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZLZ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZLZ {
    public final InterfaceC902280ZLb LIZ;
    public boolean LIZIZ;
    public final IRenderView LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public C902410ZLo LJIIIIZZ;
    public String LJIIIZ;

    public static boolean LJ() {
        if (((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getMultiAnchorService().LJ().getDeviceType() == DeviceType.NORMAL_MOBILE) {
            return true;
        }
        return false;
    }

    public final Pair<Integer, Integer> LIZIZ() {
        return new Pair<>(Integer.valueOf(this.LJI), Integer.valueOf(this.LJII));
    }

    public final boolean LIZLLL() throws JSONException {
        JSONObject jSONObject;
        try {
            String str = this.LJIIIZ;
            if (str == null || (jSONObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)) == null) {
                jSONObject = new JSONObject(this.LJIIIZ);
            }
            if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                Object obj = jSONObject.get("info");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObject = (JSONObject) obj;
            }
            if (!jSONObject.has("app_data")) {
                return false;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObject, "app_data");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iOptInt = new JSONObject(new Regex("\\\\").replace(string, "")).optInt(MicroConstants.Key.VERSION);
            if (iOptInt != 2 && iOptInt != 6) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.vid65", "isint4", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public C0ZLZ(C0ZKV cropCallback, IRenderView renderView) {
        Intrinsics.checkNotNullParameter(cropCallback, "cropCallback");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.LIZ = cropCallback;
        this.LIZIZ = true;
        this.LIZJ = renderView;
        this.LIZLLL = "VideoViewCropper";
        Float value = C0PCR.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJ = value.floatValue() + 0.17f;
    }

    public final void LIZ(boolean z, boolean z2) {
        if (z2) {
            this.LJIIIIZZ = null;
        }
        if (!this.LJFF) {
            return;
        }
        if (LIVE_SCALE_XY_RATIO_ON_MOBILE.INSTANCE.getValue().booleanValue() && LJ()) {
            Object obj = this.LIZJ;
            if (obj instanceof View) {
                this.LJFF = false;
                ((View) obj).setScaleX(1.0f);
                ((View) this.LIZJ).setScaleY(1.0f);
                this.LIZ.LIZIZ(false);
                if (z) {
                    this.LIZ.LIZ(0, 0, false);
                    return;
                }
                return;
            }
        }
        Object obj2 = this.LIZJ;
        if (obj2 instanceof TextureRenderView) {
            this.LJFF = false;
            ((TextureView) obj2).setTransform(null);
            this.LIZ.LIZIZ(false);
            if (!z) {
                return;
            }
            this.LIZ.LIZ(0, 0, false);
            return;
        }
        if (!(obj2 instanceof SurfaceView)) {
            return;
        }
        this.LJFF = false;
        ((View) obj2).setScaleX(1.0f);
        ((View) this.LIZJ).setScaleY(1.0f);
        this.LIZ.LIZIZ(false);
        if (!z) {
            return;
        }
        this.LIZ.LIZ(0, 0, false);
    }

    public final void LJFF(String seiStr, boolean z) {
        Intrinsics.checkNotNullParameter(seiStr, "seiStr");
        IRenderView iRenderView = this.LIZJ;
        if (((iRenderView instanceof TextureRenderView) || (iRenderView instanceof SurfaceView)) && this.LIZIZ) {
            LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
            if (!liveSeiUtil.checkSeiValid(seiStr) && new SSettingKey<Boolean>() { // from class: X.0ZLa
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null) && new SSettingKey<Boolean>() { // from class: X.0ZLa
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return;
            }
            try {
                this.LJIIIZ = seiStr;
                JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(seiStr);
                if (rawSeiJsonObject == null) {
                    rawSeiJsonObject = new JSONObject(this.LJIIIZ);
                }
                if (!rawSeiJsonObject.has("live_crop")) {
                    LIZ(true, true);
                    return;
                }
                C902410ZLo c902410ZLoLIZIZ = C902410ZLo.LIZIZ(rawSeiJsonObject.optJSONObject("live_crop"));
                if (c902410ZLoLIZIZ == null) {
                    LIZ(true, true);
                    return;
                }
                if (!this.LIZ.LIZJ()) {
                    LIZ(true, false);
                    if (!new SSettingKey<Boolean>() { // from class: X.0Oka
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        this.LJIIIIZZ = c902410ZLoLIZIZ;
                        return;
                    }
                    return;
                }
                float f = c902410ZLoLIZIZ.LIZIZ / c902410ZLoLIZIZ.LJFF;
                if (!C0ZLY.LIZ.getValue().booleanValue()) {
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    if (Intrinsics.areEqual(str, String.valueOf(this.LJ))) {
                        LIZ(true, true);
                        return;
                    }
                }
                IRenderView iRenderView2 = this.LIZJ;
                if (iRenderView2 instanceof SurfaceRenderView) {
                    LIZJ(c902410ZLoLIZIZ, rawSeiJsonObject, z);
                    ALogger.e(this.LIZLLL, "onVideoFrameMetaData, render view is surfaceRenderView");
                } else {
                    if (iRenderView2 instanceof TextureRenderView) {
                        LIZJ(c902410ZLoLIZIZ, rawSeiJsonObject, z);
                        return;
                    }
                    ALogger.e(this.LIZLLL, "onVideoFrameMetaData, illegal renderView:" + this.LIZJ);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.vid65", "oseiu", "org/json/JSONException", ProfileManager.VERSION);
                LIZ(true, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C902410ZLo r12, org.json.JSONObject r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZLZ.LIZJ(X.0ZLo, org.json.JSONObject, boolean):void");
    }
}
