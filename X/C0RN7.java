package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import defpackage.SearchVisionAutoZoomExp;
import defpackage.SearchVisionSmallQrcodeDetectExp;
import defpackage.ShootScanQrCodeResolution;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RN7, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RN7 implements C0RN9 {
    public static final C0RN7 LIZ = new C0RN7();

    @Override // X.C0RN9
    public final void LIZIZ() {
    }

    @Override // X.C0RN9
    public final void LIZJ() {
    }

    @Override // X.C0RN9
    public final void LJII() {
    }

    public final boolean LJIJJ() {
        return SearchMultiQRCodeExp.INSTANCE.isOpen();
    }

    @Override // X.C0RN9
    public final int LIZLLL() {
        return SettingsManager.getInstance().getIntValue("shoot_scan_object_max_cnt", 4);
    }

    @Override // X.C0RN9
    public final float LJ() {
        return SettingsManager.getInstance().getFloatValue("shoot_scan_qrcode_square_limit", 0.5f);
    }

    @Override // X.C0RN9
    public final float LJFF() {
        return SettingsManager.getInstance().getFloatValue("shoot_scan_qrcode_height_limit", 0.33f);
    }

    @Override // X.C0RN9
    public final float LJIIIIZZ() {
        return SettingsManager.getInstance().getFloatValue("shoot_scan_qrcode_surface_ratio", 0.2f);
    }

    @Override // X.C0RN9
    public final int LJIIIZ() {
        return SettingsManager.getInstance().getIntValue("tools_creative_scan_shaking_stability_calNum", 15);
    }

    @Override // X.C0RN9
    public final boolean LJIIJ() {
        return SettingsManager.getInstance().getBooleanValue("shoot_scan_qrcode_need_zoom", true);
    }

    @Override // X.C0RN9
    public final int LJIIJJI() {
        return SettingsManager.getInstance().getIntValue("shoot_scan_qrcode_fps", 3);
    }

    public final boolean LJIIL() {
        return ((Boolean) SearchVisionAutoZoomExp.LIZ.getValue()).booleanValue();
    }

    public final boolean LJIILJJIL() {
        return SettingsManager.getInstance().getBooleanValue("shoot_scan_realtime_async", true);
    }

    public final long LJIILLIIL() {
        return SettingsManager.getInstance().getLongValue("shoot_scan_dark_detect_interval", 1000L);
    }

    public final int LJIIZILJ() {
        return SettingsManager.getInstance().getIntValue("shoot_scan_history_count", 30);
    }

    public final int LJIJ() {
        return SettingsManager.getInstance().getIntValue("shoot_scan_picture_qrcode_resolution_limit", 1920);
    }

    static {
        new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
    }

    @Override // X.C0RN9
    public final float LIZ() {
        return SettingsManager.getInstance().getIntValue("tools_creative_scan_shaking_hight_stability", 800) / 1000.0f;
    }

    @Override // X.C0RN9
    public final float LJI() {
        return SettingsManager.getInstance().getIntValue("tools_creative_scan_shaking_low_stability", 700) / 1000.0f;
    }

    public final String LJIILL() {
        String stringValue = SettingsManager.getInstance().getStringValue("shoot_scan_befview_sticker_id", "4204844");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public final Pair<Integer, Integer> LJIJJLI() {
        int[] iArr = (int[]) ShootScanQrCodeResolution.LIZ.getValue();
        Lazy lazy = ShootScanQrCodeResolution.LIZJ;
        return new Pair<>(Integer.valueOf(iArr[((Number) lazy.getValue()).intValue()]), Integer.valueOf(((int[]) ShootScanQrCodeResolution.LIZIZ.getValue())[((Number) lazy.getValue()).intValue()]));
    }

    public final String LJIJI() {
        String strLIZIZ = C0HJ8.LIZIZ(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scan_history_");
        sb.append(strLIZIZ);
        File file = new File(fileProvider.LJ(StringBuilderCache.release(sb)));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public final boolean LJIILIIL() throws JSONException {
        if (SearchVisionSmallQrcodeDetectExp.LIZ()) {
            List modelsName = CollectionsKt__CollectionsJVMKt.listOf("enigma_detect");
            Intrinsics.checkNotNullParameter(modelsName, "modelsName");
            EffectPlatformExtension.LIZIZ(C765500Tth.LIZIZ(), true, null).getEffectManager();
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setName("stub.ScanParams");
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = modelsName.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("models", jSONArray);
            effect.setModelNames(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            AlgorithmResourceManager companion = AlgorithmResourceManager.Companion.getInstance();
            companion.getClass();
            if (companion.LJFF.LIZ(effect)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
