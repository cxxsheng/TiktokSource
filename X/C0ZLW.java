package X;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZLW, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZLW {
    public final InterfaceC902170ZKq LIZ;
    public DataCenter LIZIZ;
    public boolean LIZJ;
    public C0ZKL LIZLLL;
    public Configuration LJ;
    public JSONObject LJFF;
    public AbsLivePlayerView LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public final float LJIILL;
    public final float LJIILLIIL;
    public final float LJIIZILJ;
    public final float LJIJ;
    public final float LJIJI;
    public final Float LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public LivePlayScope LJJ;

    public final int LJ() {
        Integer num;
        int iIntValue;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
        if (FoldScreenUtils.LJFF()) {
            Context contextLJI = C1621630sBy.LJI();
            Configuration configuration = this.LJ;
            if (configuration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("latestConfig");
                configuration = null;
            }
            if (FoldScreenUtils.LIZIZ(contextLJI, configuration) == 0) {
                DataCenter dataCenter = this.LIZIZ;
                if (dataCenter == null || (num = (Integer) dataCenter.get("data_pk_renderview_width", (String) 0)) == null || (iIntValue = num.intValue()) <= 0) {
                    return (int) (C1621630sBy.LJIL() * 0.5625f);
                }
                return iIntValue;
            }
            return iCoerceAtMost;
        }
        return iCoerceAtMost;
    }

    public final void LJII() {
        FrameLayout.LayoutParams layoutParams;
        AbsLivePlayerView absLivePlayerView = this.LJI;
        if (absLivePlayerView != null) {
            ViewGroup.LayoutParams layoutParams2 = absLivePlayerView.getRenderView().getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.topMargin = 0;
                layoutParams.gravity = 17;
                if (PadConfigUtils.LIZJ()) {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    absLivePlayerView.getRenderView().setScaleType(2);
                }
                this.LJIIIIZZ = layoutParams.topMargin;
                absLivePlayerView.getRenderView().setLayoutParams(layoutParams);
            }
            ILivePlayerClient client = absLivePlayerView.getClient();
            if (client != null) {
                client.clipRenderViewVertical(0, 0);
            }
            this.LIZ.f1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x049d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZLW.LIZIZ():void");
    }

    public C0ZLW(InterfaceC902170ZKq callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LJIILIIL = 52.0f;
        this.LJIILJJIL = 134.0f;
        this.LJIILL = 366.0f;
        this.LJIILLIIL = 244.0f;
        this.LJIIZILJ = 114.0f;
        this.LJIJ = 280.0f;
        this.LJIJI = 155.0f;
        this.LJIJJ = C0ZMW.LIZ.getValue();
        this.LJIJJLI = "SAMSUNG";
        this.LJIL = "ttlive_pk_player";
    }

    public static boolean LJFF(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Windows")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LIZJ(C902410ZLo c902410ZLo) {
        if (C0ZLY.LIZ.getValue().booleanValue()) {
            return true;
        }
        String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c902410ZLo.LIZIZ / c902410ZLo.LJFF)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (!Intrinsics.areEqual(str, this.LJIJJ.toString())) {
            return true;
        }
        return false;
    }

    public static JSONObject LIZLLL(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    Object obj = rawSeiJsonObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return rawSeiJsonObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pks", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public final boolean LJI(JSONObject jSONObject) {
        JSONArray jSONArray;
        boolean z;
        boolean z2;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject2 = new JSONObject(new Regex("\\\\").replace(string, ""));
                    if (jSONObject2.has("grids")) {
                        jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "grids");
                        if (jSONArray != null && jSONArray.length() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.LJIIJJI = z2;
                    } else {
                        jSONArray = null;
                    }
                    if (jSONObject2.has("game_type")) {
                        if (jSONObject2.optInt("game_type") != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJIIL = z;
                    }
                    if (!jSONObject2.has(MicroConstants.Key.VERSION) || jSONObject2.optInt(MicroConstants.Key.VERSION) != 2 || jSONArray == null) {
                        return false;
                    }
                    if (jSONArray.length() <= 0) {
                        return false;
                    }
                    return true;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pks", "isinpkmod1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r22, com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r23, X.C0ZKL r24, android.content.res.Configuration r25) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZLW.LIZ(java.lang.String, com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView, X.0ZKL, android.content.res.Configuration):void");
    }
}
