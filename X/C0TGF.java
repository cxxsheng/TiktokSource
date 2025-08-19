package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.ProductPriceInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGF {
    public static final EventMapBuilder LIZIZ(PublishData publishData) {
        boolean z;
        EditAwemeModel editAwemeModelLJIIIIZZ;
        boolean z2;
        long jLongValue;
        long jLongValue2;
        Object obj;
        long j;
        EntertainmentProductStruct productInfo;
        ProductPriceInfo productPriceInfo;
        Long trialTime;
        Long trialStartTime;
        long j2;
        long j3;
        long j4;
        ContentChargeStruct chargeContentInfo;
        PreviewConfig previewConfig;
        ContentChargeStruct chargeContentInfo2;
        PreviewConfig previewConfig2;
        Object objValueOf;
        String id;
        String title;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", publishData.getMobData().getEditReportModel().getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("creation_id", publishData.getCreationId());
        eventMapBuilderNewBuilder.appendParam("is_reedit", ProfileManager.VERSION);
        ReeditData reeditData = publishData.getReeditData();
        if (reeditData != null && (str2 = reeditData.a) != null && str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Map<? extends String, ? extends String> extra = null;
        if (z) {
            ReeditData reeditData2 = publishData.getReeditData();
            if (reeditData2 != null) {
                str = reeditData2.a;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
        }
        ReeditData reeditData3 = publishData.getReeditData();
        if (reeditData3 != null && (editAwemeModelLJIIIIZZ = C0TEN.LJIIIIZZ(reeditData3)) != null) {
            if (editAwemeModelLJIIIIZZ.isTitleChanged(C718210Rzc.LIZ(publishData))) {
                eventMapBuilderNewBuilder.appendParam("is_title_edited", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_title_edited", 0);
            }
            if (editAwemeModelLJIIIIZZ.isTextChanged(C718210Rzc.LIZ(publishData))) {
                eventMapBuilderNewBuilder.appendParam("is_caption_edited", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_caption_edited", 0);
            }
            if (editAwemeModelLJIIIIZZ.isCoverChanged()) {
                eventMapBuilderNewBuilder.appendParam("is_cover_edited", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_cover_edited", 0);
            }
            if (editAwemeModelLJIIIIZZ.isPermissionChanged(C718210Rzc.LIZ(publishData))) {
                eventMapBuilderNewBuilder.appendParam("is_privacy_setting_edited", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_privacy_setting_edited", 0);
            }
            if (editAwemeModelLJIIIIZZ.isPoiChanged(C718210Rzc.LIZ(publishData))) {
                eventMapBuilderNewBuilder.appendParam("is_poi_edited", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_poi_edited", 0);
            }
            if (editAwemeModelLJIIIIZZ.isAnchorChanged(C718210Rzc.LIZ(publishData))) {
                eventMapBuilderNewBuilder.appendParam("is_anchor_edited", 1);
                Anchor anchor = publishData.getCommerceModel().getAnchor();
                if (anchor != null) {
                    objValueOf = Integer.valueOf(anchor.getType());
                } else {
                    objValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("edited_anchor_type", objValueOf);
                Anchor anchor2 = publishData.getCommerceModel().getAnchor();
                if (anchor2 != null) {
                    id = anchor2.getId();
                } else {
                    id = null;
                }
                eventMapBuilderNewBuilder.appendParam("edited_anchor_id", id);
                Anchor anchor3 = publishData.getCommerceModel().getAnchor();
                if (anchor3 != null) {
                    title = anchor3.getTitle();
                } else {
                    title = null;
                }
                eventMapBuilderNewBuilder.appendParam("edited_anchor_title", title);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_anchor_edited", 0);
            }
            eventMapBuilderNewBuilder.appendParam("is_music_edited", editAwemeModelLJIIIIZZ.isMusicChanged(C718210Rzc.LIZ(publishData)) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_picture_deleted", editAwemeModelLJIIIIZZ.isImageDeleted(C718210Rzc.LIZ(publishData)) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_picture_position_edited", editAwemeModelLJIIIIZZ.isImagePositionEdited(C718210Rzc.LIZ(publishData)) ? 1 : 0);
            PaymentReeditData paidVideoInfo = editAwemeModelLJIIIIZZ.getPaidVideoInfo();
            if (paidVideoInfo != null && paidVideoInfo.isPaidVideo()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                eventMapBuilderNewBuilder.appendParam("is_paidvideo", 1);
                PaymentReeditData paidVideoInfo2 = editAwemeModelLJIIIIZZ.getPaidVideoInfo();
                if (paidVideoInfo2 != null) {
                    extra = paidVideoInfo2.getExtra();
                }
                eventMapBuilderNewBuilder.appendParam(extra);
                if (editAwemeModelLJIIIIZZ.isPaidPreviewConfigChanged(C718210Rzc.LIZ(publishData))) {
                    PaymentReeditData paidVideoInfo3 = editAwemeModelLJIIIIZZ.getPaidVideoInfo();
                    if (paidVideoInfo3 != null && (chargeContentInfo2 = paidVideoInfo3.getChargeContentInfo()) != null && (previewConfig2 = chargeContentInfo2.previewConfig) != null) {
                        j2 = previewConfig2.startTime;
                    } else {
                        j2 = 0;
                    }
                    long j5 = 1000;
                    long j6 = j2 / j5;
                    PaymentReeditData paidVideoInfo4 = editAwemeModelLJIIIIZZ.getPaidVideoInfo();
                    if (paidVideoInfo4 != null && (chargeContentInfo = paidVideoInfo4.getChargeContentInfo()) != null && (previewConfig = chargeContentInfo.previewConfig) != null) {
                        j3 = previewConfig.endTime;
                    } else {
                        j3 = 0;
                    }
                    long j7 = j3 / j5;
                    eventMapBuilderNewBuilder.appendParam("is_trytime_change", 1);
                    if (PreviewTimeConfigStyle.LIZ()) {
                        j4 = j7 - j6;
                    } else {
                        j4 = j7;
                    }
                    eventMapBuilderNewBuilder.appendParam("try_time", j4);
                    eventMapBuilderNewBuilder.appendParam("try_starttime", j6);
                    eventMapBuilderNewBuilder.appendParam("try_endtime", j7);
                } else {
                    ChargeContentModel chargeInfo = publishData.getPublishModel().getChargeInfo();
                    if (chargeInfo != null && (trialStartTime = chargeInfo.getTrialStartTime()) != null) {
                        jLongValue = trialStartTime.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j8 = 1000;
                    long j9 = jLongValue / j8;
                    ChargeContentModel chargeInfo2 = publishData.getPublishModel().getChargeInfo();
                    if (chargeInfo2 != null && (trialTime = chargeInfo2.getTrialTime()) != null) {
                        jLongValue2 = trialTime.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    long j10 = jLongValue2 / j8;
                    eventMapBuilderNewBuilder.appendParam("is_trytime_change", 0);
                    eventMapBuilderNewBuilder.appendParam("is_title_change", "0");
                    eventMapBuilderNewBuilder.appendParam("is_cover_change", "0");
                    PaymentReeditData paidVideoInfo5 = editAwemeModelLJIIIIZZ.getPaidVideoInfo();
                    if (paidVideoInfo5 == null || (productInfo = paidVideoInfo5.getProductInfo()) == null || (productPriceInfo = productInfo.priceInfo) == null || (obj = productPriceInfo.currentPrice) == null) {
                        obj = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("price", obj);
                    if (PreviewTimeConfigStyle.LIZ()) {
                        j = j10 - j9;
                    } else {
                        j = j10;
                    }
                    eventMapBuilderNewBuilder.appendParam("try_time", j);
                    eventMapBuilderNewBuilder.appendParam("try_starttime", j9);
                    eventMapBuilderNewBuilder.appendParam("try_endtime", j10);
                    return eventMapBuilderNewBuilder;
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("is_paidvideo", 0);
                return eventMapBuilderNewBuilder;
            }
        }
        return eventMapBuilderNewBuilder;
    }

    public static final EventMapBuilder LIZ(VideoPublishEditModel model, EditAwemeModel editAwemeModel) {
        boolean z;
        Map<String, String> extra;
        Object obj;
        Long trialTime;
        EntertainmentProductStruct productInfo;
        ProductPriceInfo productPriceInfo;
        ContentChargeStruct chargeContentInfo;
        PreviewConfig previewConfig;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editAwemeModel, "editAwemeModel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", model.getEditReportModel().getEnterFrom());
        String str = model.awemeId;
        if (str != null && str.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("group_id", model.awemeId);
        }
        if (editAwemeModel.isTextChanged(model)) {
            eventMapBuilderNewBuilder.appendParam("is_title_edited", 1);
            eventMapBuilderNewBuilder.appendParam("is_caption_edited", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_title_edited", 0);
            eventMapBuilderNewBuilder.appendParam("is_caption_edited", 0);
        }
        if (editAwemeModel.isCoverChanged()) {
            eventMapBuilderNewBuilder.appendParam("is_cover_edited", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_cover_edited", 0);
        }
        if (editAwemeModel.isPermissionChanged(model)) {
            eventMapBuilderNewBuilder.appendParam("is_privacy_setting_edited", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_privacy_setting_edited", 0);
        }
        if (editAwemeModel.isPoiChanged(model)) {
            eventMapBuilderNewBuilder.appendParam("is_poi_edited", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_poi_edited", 0);
        }
        PaymentReeditData paidVideoInfo = editAwemeModel.getPaidVideoInfo();
        if (paidVideoInfo != null && paidVideoInfo.isPaidVideo()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("is_paidvideo", 1);
            PaymentReeditData paidVideoInfo2 = editAwemeModel.getPaidVideoInfo();
            if (paidVideoInfo2 != null) {
                extra = paidVideoInfo2.getExtra();
            } else {
                extra = null;
            }
            eventMapBuilderNewBuilder.appendParam(extra);
            long jLongValue = 0;
            if (editAwemeModel.isPaidPreviewConfigChanged(model)) {
                eventMapBuilderNewBuilder.appendParam("is_trytime_change", 1);
                PaymentReeditData paidVideoInfo3 = editAwemeModel.getPaidVideoInfo();
                if (paidVideoInfo3 != null && (chargeContentInfo = paidVideoInfo3.getChargeContentInfo()) != null && (previewConfig = chargeContentInfo.previewConfig) != null) {
                    jLongValue = previewConfig.endTime;
                }
                eventMapBuilderNewBuilder.appendParam("try_time", jLongValue);
                return eventMapBuilderNewBuilder;
            }
            eventMapBuilderNewBuilder.appendParam("is_trytime_change", 0);
            eventMapBuilderNewBuilder.appendParam("is_title_change", "0");
            eventMapBuilderNewBuilder.appendParam("is_cover_change", "0");
            PaymentReeditData paidVideoInfo4 = editAwemeModel.getPaidVideoInfo();
            if (paidVideoInfo4 == null || (productInfo = paidVideoInfo4.getProductInfo()) == null || (productPriceInfo = productInfo.priceInfo) == null || (obj = productPriceInfo.currentPrice) == null) {
                obj = 0;
            }
            eventMapBuilderNewBuilder.appendParam("price", obj);
            ChargeContentModel chargeInfo = model.getPublishModel().getChargeInfo();
            if (chargeInfo != null && (trialTime = chargeInfo.getTrialTime()) != null) {
                jLongValue = trialTime.longValue();
            }
            eventMapBuilderNewBuilder.appendParam("try_time", jLongValue);
            return eventMapBuilderNewBuilder;
        }
        eventMapBuilderNewBuilder.appendParam("is_paidvideo", 0);
        return eventMapBuilderNewBuilder;
    }
}
