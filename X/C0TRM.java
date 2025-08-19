package X;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.vesdk.VESDK;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0TRM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRM {
    public static String LIZ = "";

    @JvmStatic
    public static final boolean LJII() {
        return C2397761Imx.LIZIZ.isExifPermissionSwitchOn();
    }

    @JvmStatic
    public static final boolean LJIJI() {
        return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }

    @JvmStatic
    public static final boolean LJI() {
        if (C2268221DjV.LIZ().LJIJJLI().getEnablePreUploadByUser(true) && CreativeLoginDSLKt.LJFF()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Map<String, Object> LJFF() {
        String str;
        Map<String, Object> mapBuildEditorInfoJson = VESDK.buildEditorInfoJson();
        if (mapBuildEditorInfoJson == null) {
            mapBuildEditorInfoJson = new LinkedHashMap<>();
        }
        Object obj = mapBuildEditorInfoJson.get("te_camera_api");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            LIZ = str;
        } else if (LIZ.length() > 0) {
            mapBuildEditorInfoJson.put("te_camera_api", LIZ);
            return mapBuildEditorInfoJson;
        }
        return mapBuildEditorInfoJson;
    }

    @JvmStatic
    public static final void LJIIIIZZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (TextUtils.isEmpty(intent.getStringExtra("creation_id"))) {
            intent.putExtra("creation_id", UUID.randomUUID().toString());
        }
    }

    @JvmStatic
    public static final float LJIIIZ(float f) {
        return new BigDecimal(f).setScale(4, 1).floatValue();
    }

    @JvmStatic
    public static final String LJIIJ(VideoPublishEditModel args) {
        String uploadId;
        AudioEffectParam audioEffectParam;
        String uploadId2;
        Intrinsics.checkNotNullParameter(args, "args");
        AudioEffectParam audioEffectParam2 = args.veAudioEffectParam;
        if (audioEffectParam2 != null) {
            uploadId = audioEffectParam2.getUploadId();
        } else {
            uploadId = null;
        }
        if (uploadId == null || (audioEffectParam = args.veAudioEffectParam) == null || (uploadId2 = audioEffectParam.getUploadId()) == null) {
            return "";
        }
        return uploadId2;
    }

    @JvmStatic
    public static final boolean LJIIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        return LJIILIIL(C2268221DjV.LIZ().LJIIJJI().LIZIZ(videoPublishEditModel, null));
    }

    @JvmStatic
    public static final CommerceModel LIZIZ(BaseShortVideoContext model) {
        Anchor nonCommerceAnchor;
        Anchor anchor;
        Intrinsics.checkNotNullParameter(model, "model");
        CommerceModel commerceModel = model.getCommerceModel();
        if ((commerceModel.getAnchor() != null && ((anchor = commerceModel.getAnchor()) == null || anchor.getType() != -1)) || model.getEditReportModel().getNonCommerceAnchor() == null || ((nonCommerceAnchor = model.getEditReportModel().getNonCommerceAnchor()) != null && nonCommerceAnchor.getType() == -1)) {
            return commerceModel;
        }
        commerceModel.setAnchor(model.getEditReportModel().getNonCommerceAnchor());
        return commerceModel;
    }

    @JvmStatic
    public static final int LJIIJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        if (videoPublishEditModel.isMvThemeVideoType()) {
            if (videoPublishEditModel.getEditContextModel().isPhotoMvMode() && videoPublishEditModel.getOriginal() == 1 && !videoPublishEditModel.mvCreateVideoData.isUploadSticker) {
                return 1;
            }
            return 0;
        }
        if (LJIIL(videoPublishEditModel) || videoPublishEditModel.isMvThemeVideoType()) {
            return 0;
        }
        if (videoPublishEditModel.isCutSameVideoType()) {
            MusicModel momentMusic = videoPublishEditModel.getMomentMusic();
            if (momentMusic != null && !Intrinsics.areEqual(momentMusic.getMusicId(), videoPublishEditModel.musicId)) {
                return 1;
            }
            return 0;
        }
        return videoPublishEditModel.getOriginal();
    }

    @JvmStatic
    public static final boolean LJIILIIL(InterfaceC744940T3x provider) {
        ArrayList<TimeSpeedModelExtension> arrayListLJLLL;
        Intrinsics.checkNotNullParameter(provider, "provider");
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn = provider.Jn();
        if (multiEditVideoStatusRecordDataJn != null) {
            arrayListLJLLL = multiEditVideoStatusRecordDataJn.editCutSegments;
        } else {
            arrayListLJLLL = null;
        }
        if (C676810QZw.LIZ(arrayListLJLLL)) {
            arrayListLJLLL = ShortVideoContext.LJLLL(provider.ko());
        }
        if (C676810QZw.LIZ(arrayListLJLLL)) {
            return false;
        }
        Intrinsics.checkNotNull(arrayListLJLLL);
        Iterator<TimeSpeedModelExtension> it = arrayListLJLLL.iterator();
        while (it.hasNext()) {
            if (it.next().isUploadTypeSticker()) {
                return true;
            }
        }
        return false;
    }

    public static void LJIJ(EventMapBuilder eventMapBuilder) {
        String strValueOf;
        List<Integer> lastRangeStatus;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C2268221DjV.LIZ().getSmartHarService().getClass();
        C1219100hij c1219100hij = SmartHARService.Companion;
        c1219100hij.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable()) {
            C2268221DjV.LIZ().getSmartHarService().getClass();
            c1219100hij.getClass();
            if (iSmartHARService.enable() && (lastRangeStatus = iSmartHARService.getLastRangeStatus(3, true)) != null) {
                strValueOf = String.valueOf(lastRangeStatus);
            } else {
                strValueOf = "";
            }
            eventMapBuilder.appendParam("har_record_list", strValueOf);
        }
    }

    @JvmStatic
    public static final void LIZ(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isFromDraftRemindDialog) {
            eventMapBuilder.appendParam("is_from_draft_remind_toast", 1);
        } else {
            eventMapBuilder.appendParam("is_from_draft_remind_toast", 0);
        }
    }

    @JvmStatic
    public static final void LJIILL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        eventMapBuilder.appendParam("music_publish_from", str);
    }

    @JvmStatic
    public static final void LJIILLIIL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C2268221DjV.LIZ().getSmartHarService().getClass();
        SmartHARService.Companion.getClass();
        if (!C135L.LIZ.enable()) {
            return;
        }
        if (str == null) {
            str = "tools";
        }
        eventMapBuilder.appendParam("har_record", ((C756100TeX) C2268221DjV.LIZ().getSmartHarService()).LIZ(str));
    }

    public static String LIZJ(String str, ArrayList arrayList) {
        boolean z;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList2.add(((TimeSpeedModelExtension) it.next()).recordExtras.get(str));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next != null) {
                sb.append(next);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            return StringsKt__StringsKt.removeRange(sb, sb.length() - 1, sb.length()).toString();
        }
        return sb.toString();
    }

    @JvmStatic
    public static final void LIZLLL(EventMapBuilder eventMapBuilder, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (multiEditVideoStatusRecordData != null) {
            String strLIZJ = LIZJ("record_location", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                eventMapBuilder.appendParam("record_location", strLIZJ);
            }
            String strLIZJ2 = LIZJ("count_down_type", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ2 != null && !StringsKt__StringsKt.isBlank(strLIZJ2)) {
                eventMapBuilder.appendParam("count_down_type", strLIZJ2);
            }
            String strLIZJ3 = LIZJ("count_down_by_hand", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ3 != null && !StringsKt__StringsKt.isBlank(strLIZJ3)) {
                eventMapBuilder.appendParam("count_down_by_hand", strLIZJ3);
            }
        }
    }

    @JvmStatic
    public static final void LJ(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (videoPublishEditModel != null && (multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData) != null) {
            String strLIZJ = LIZJ("record_location", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                eventMapBuilder.appendParam("record_location", strLIZJ);
            }
            String strLIZJ2 = LIZJ("count_down_type", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ2 != null && !StringsKt__StringsKt.isBlank(strLIZJ2)) {
                eventMapBuilder.appendParam("count_down_type", strLIZJ2);
            }
            String strLIZJ3 = LIZJ("count_down_by_hand", multiEditVideoStatusRecordData.originalSegments);
            if (strLIZJ3 != null && !StringsKt__StringsKt.isBlank(strLIZJ3)) {
                eventMapBuilder.appendParam("count_down_by_hand", strLIZJ3);
            }
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (str != null && str.length() != 0) {
            try {
                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        eventMapBuilder.appendParam(str2, (String) value);
                    } else {
                        eventMapBuilder.appendParam(str2, value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.edi24", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
