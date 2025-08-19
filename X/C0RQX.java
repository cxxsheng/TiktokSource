package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.sticker.AudioGraph;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0RQX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RQX {
    public C0RQX() {
        throw new IllegalStateException("Utility class for StickerUtil");
    }

    public static boolean LJJ(String str) {
        return "green_screen".equals(str);
    }

    public static boolean LJIJI(Effect effect) {
        if (effect != null && effect.getSource() == 10001) {
            return true;
        }
        return false;
    }

    public static boolean LJJII(Effect effect) {
        if (effect != null && effect.getEffectType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJIIJ(Effect effect) {
        if (!C699860RQn.LIZJ(effect.getExtra(), "is_note_image_template_sticker", false)) {
            return false;
        }
        return true;
    }

    public static boolean LJJIIJZLJL(Effect effect) {
        if (effect != null && effect.getEffectType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJIIZI(Effect effect) {
        EffectSdkInfo effectSdkInfoLIZIZ = C701270RVy.LIZIZ(effect, true);
        if (effectSdkInfoLIZIZ != null && effectSdkInfoLIZIZ.LIZ) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJIIJI(Effect effect) {
        if (effect != null && effect.getEffectType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Effect effect) {
        if (effect == null) {
            return false;
        }
        return Boolean.parseBoolean(C699860RQn.LIZLLL(C699860RQn.LJIIIIZZ(effect, "tool_music"), "always_disable_mic_by_default"));
    }

    public static String LIZLLL(Effect effect) {
        if (!IExternalService.Companion.getOrDefault().abTestService().isAIGCSupportLivePhoto() || effect == null) {
            return null;
        }
        return C699860RQn.LJII(effect.getExtra(), "lora_resource_type");
    }

    public static boolean LJI(Effect effect) {
        if (effect != null && effect.getParentId() != null && !effect.getParentId().isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Effect effect) {
        if (effect != null && "true".equals(C699860RQn.LJIIIIZZ(effect, "hideUploadBar"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(Effect effect) {
        if (effect != null && "aisuite".equals(C699860RQn.LJIIIIZZ(effect, "AIType"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJJI(Effect effect) {
        if (effect != null && "aidance".equals(C699860RQn.LJIIIIZZ(effect, "AIType"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL(Effect effect) {
        if (!LJIIL(effect) && !LJJIL(effect) && !LJIIIIZZ(effect)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILJJIL(effect.getSdkExtra(), "need_effect_async");
        }
        return false;
    }

    public static boolean LJIJ(Effect effect) {
        if (!LJJIJIL(effect, "BackgroundVideo") && !C699860RQn.LJIILIIL(effect, "BackgroundVideo")) {
            return false;
        }
        return true;
    }

    public static boolean LJIJJ(FaceStickerBean faceStickerBean) {
        if (faceStickerBean != null && !TextUtils.isEmpty(faceStickerBean.getExtra())) {
            return C699860RQn.LJIILJJIL(faceStickerBean.getExtra(), "half_customized");
        }
        return false;
    }

    public static boolean LJIJJLI(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getExtra())) {
            return C699860RQn.LJIILJJIL(effect.getExtra(), "half_customized");
        }
        return false;
    }

    public static boolean LJIL(Effect effect) {
        if (effect == null) {
            return false;
        }
        return C699860RQn.LJIILJJIL(C699860RQn.LIZLLL(effect.getSdkExtra(), "pl"), "realtime");
    }

    public static boolean LJJI(NewFaceStickerBean newFaceStickerBean) {
        if (newFaceStickerBean != null && "lora_ai_ugc".equals(C699860RQn.LJII(newFaceStickerBean.extra, "aigc_type"))) {
            return true;
        }
        return false;
    }

    public static boolean LJJIFFI(Effect effect) {
        if (LJIJ(effect) && LJJIJIL(effect, "MultiScanBgVideo")) {
            return true;
        }
        return false;
    }

    public static boolean LJJIII(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILJJIL(effect.getSdkExtra(), "support_new_aigc_pipeline");
        }
        return false;
    }

    public static boolean LJJIIZ(Effect effect) {
        if (effect != null && C699860RQn.LJIILJJIL(effect.getExtra(), "photosensitive")) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJIIJIL(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILJJIL(effect.getSdkExtra(), "triggered_slow_motion");
        }
        return false;
    }

    public static boolean LJJIJLIJ(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILJJIL(effect.getSdkExtra(), "time_consuming_generate_prop");
        }
        return false;
    }

    public static boolean LJJIZ(Effect effect) {
        if (effect != null && effect.getTypes() != null) {
            return effect.getTypes().contains("TouchGes");
        }
        return false;
    }

    public static boolean LJJJ(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            return C699860RQn.LJIILJJIL(effect.getSdkExtra(), "time_consuming_generate_prop_unified");
        }
        return false;
    }

    public static boolean LJJJI(Effect effect) {
        if (!LJJIJIL(effect, "voice_recognization")) {
            if (LJIILLIIL(effect) && !LIZ(effect)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJJJIL(Effect effect) {
        if (effect == null) {
            return false;
        }
        if ((!LJJIJLIJ(effect) && !LJJIII(effect)) || !C699860RQn.LJIILJJIL(effect.getSdkExtra(), "time_consuming_generate_prop_block_zoom")) {
            return false;
        }
        return true;
    }

    public static boolean LJJJJ(Effect effect) {
        if (LJJIL(effect) || (effect != null && effect.getTags() != null && effect.getTags().contains("textInShoot"))) {
            return true;
        }
        return false;
    }

    public static boolean LJJJJI(Effect effect) {
        if (effect != null && Objects.equals(C699860RQn.LJII(effect.getSdkExtra(), "effect_support_output_resource"), UGCMonitor.TYPE_VIDEO)) {
            return true;
        }
        return false;
    }

    public static ArrayList<String> LJ(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public static boolean LJIIIIZZ(Effect effect) {
        if (effect != null) {
            if ((effect.getTags() != null && effect.getTags().contains("text2d")) || effect.getTypes().contains("Text2D") || effect.getTypes().contains("Text2DV2")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(Effect effect) {
        if (effect == null) {
            return false;
        }
        if (C699860RQn.LJ(0, effect.getSdkExtra(), "AIGCPicNum") <= 0 && !C699860RQn.LIZJ(effect.getExtra(), "isAI", false) && !LJIIJJI(effect)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIL(Effect effect) {
        if (effect != null) {
            if (effect.getTypes() != null && effect.getTypes().contains("AR")) {
                return true;
            }
            if (effect.getRequirements() != null && effect.getRequirements().contains("AR")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILLIIL(Effect effect) {
        String sdkExtra;
        AudioGraph audioGraph;
        if (effect != null) {
            sdkExtra = effect.getSdkExtra();
        } else {
            sdkExtra = null;
        }
        String strLIZLLL = C699860RQn.LIZLLL(sdkExtra, "audio_graph");
        if (strLIZLLL != null && (audioGraph = (AudioGraph) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), strLIZLLL, AudioGraph.class)) != null && audioGraph.enableMic()) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJ(Effect effect) {
        boolean zOptBoolean = false;
        if (effect == null) {
            return false;
        }
        String extra = effect.getExtra();
        if (!TextUtils.isEmpty(extra)) {
            try {
                zOptBoolean = new JSONObject(extra).optBoolean("need_effect_to_capture_image", false);
                return zOptBoolean;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ut.sti6", "issaphsti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return zOptBoolean;
    }

    public static boolean LJJIL(Effect effect) {
        if (effect != null) {
            if ((effect.getTags() != null && effect.getTags().contains("TextEdit")) || effect.getTypes().contains("TextEdit")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJJJIZL(Effect effect) {
        if (effect == null || LJJIJIIJI(effect) || C699860RQn.LJIIJJI(effect) || LJIJ(effect) || LJJIIZI(effect) || LJJII(effect)) {
            return true;
        }
        return false;
    }

    public static String LIZJ(Effect effect) {
        String str;
        if (effect != null && effect.getTags() != null && !effect.getTags().isEmpty()) {
            Iterator<String> it = effect.getTags().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (next != null && next.contains("challenge") && next.contains(Constants.COLON_SEPARATOR)) {
                    String[] strArrSplit = next.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length > 1 && (str = strArrSplit[1]) != null && !str.isEmpty() && strArrSplit[1].matches("[0-9]+")) {
                        return strArrSplit[1];
                    }
                }
            }
        }
        return null;
    }

    public static boolean LJIILJJIL(Effect effect) {
        if (effect == null || LJJJI(effect) || LJIJ(effect) || C699860RQn.LJIIIZ(effect) || C699860RQn.LJIJJ(effect) || C699860RQn.LJIJJLI(effect) || LJJIJIIJIL(effect) || C699860RQn.LJIILJJIL(effect.getExtra(), "lite_record_support_gold") || C699860RQn.LJIIJJI(effect) || LJIIIZ(effect) || LJJIJLIJ(effect)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ(Effect effect) {
        if (LJI(effect) || LJJII(effect) || ((effect != null && effect.getTypes().contains("Adaptive")) || LJIJ(effect) || C701270RVy.LIZJ(effect) || ((effect != null && ((effect.getTypes() != null && effect.getTypes().contains("Composer")) || C699860RQn.LJIILJJIL(effect.getExtra(), "is_avatar") || C699860RQn.LJIILJJIL(effect.getSdkExtra(), "is_avatar"))) || LJIJJLI(effect) || LJIJI(effect)))) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJIL(Effect effect, String str) {
        if (effect == null || C410370FwG.LIZ(effect.getTags()) || !effect.getTags().contains(str)) {
            return false;
        }
        return true;
    }

    public static boolean LJJIJL(String str, FaceStickerBean faceStickerBean) {
        if (faceStickerBean != null && faceStickerBean != FaceStickerBean.NONE && !C410370FwG.LIZ(faceStickerBean.getTags()) && faceStickerBean.getTags().contains(str)) {
            return true;
        }
        return false;
    }

    public static List<String> LJFF(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static List<C0RQZ> LIZIZ(String str, ResourceListModel resourceListModel) {
        ArrayList arrayList = new ArrayList();
        if (resourceListModel == null) {
            return arrayList;
        }
        for (ResourceListModel.ResourceListBean resourceListBean : resourceListModel.getResourceList()) {
            C0RQZ c0rqz = new C0RQZ();
            c0rqz.LJI(resourceListBean.getName());
            c0rqz.LJIIIZ(resourceListBean.getValue());
            ToolsUrlModel toolsUrlModel = new ToolsUrlModel();
            toolsUrlModel.LIZLLL(LJFF(resourceListBean.getResourceUrl(), resourceListModel.getUrlPrefix()));
            c0rqz.LJII(toolsUrlModel);
            c0rqz.LJIIIIZZ(str);
            c0rqz.LJFF(resourceListBean.getResourceUrl());
            arrayList.add(c0rqz);
        }
        return arrayList;
    }
}
