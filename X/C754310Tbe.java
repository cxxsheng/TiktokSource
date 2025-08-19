package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageEditInfo;
import com.ss.android.ugc.aweme.images.ImageOriginInfo;
import com.ss.android.ugc.aweme.images.ImagePublishInfo;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Tbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754310Tbe {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(VideoPublishEditModel videoPublishEditModel, List imagePaths) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        if (videoPublishEditModel == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("did", TeaAgent.getServerDeviceId());
            jSONObject2.put("uid", C2317371Fga.LJIJI.getCurrentUserID());
            jSONObject2.put("os", 1);
            jSONObject2.put("system", O.C("Android ", Build.VERSION.RELEASE));
            jSONObject2.put("effect_version", "1960282_sourcecode_9d7a0ae8c6d");
            jSONObject2.put("ve_version", "19.6.0.282");
            jSONObject2.put("device", Build.MODEL);
            jSONObject.put("common", jSONObject2);
            jSONObject.put("multiMedia", LIZIZ(videoPublishEditModel, imagePaths));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.met3.ima97", "gmet1d", "java/lang/Exception", ProfileManager.VERSION);
            C771600U8l.LIZJ.LJ(O.C("image quality error : ", e.getMessage()));
            return "";
        }
    }

    public static JSONArray LIZIZ(VideoPublishEditModel videoPublishEditModel, List list) throws JSONException {
        ImageAlbumData imageAlbumData;
        List<ImageEditBean> imageAlbumItems;
        String path;
        String fontType;
        JSONArray jSONArray = new JSONArray();
        if (videoPublishEditModel != null && (imageAlbumData = videoPublishEditModel.getImageAlbumData()) != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            for (ImageEditBean imageEditBean : imageAlbumItems) {
                ImageQualityInfo imageQualityInfo = imageEditBean.getImageQualityInfo();
                if (imageQualityInfo != null) {
                    ImagePublishInfo imagePublishInfo = imageQualityInfo.getImagePublishInfo();
                    if (imagePublishInfo != null) {
                        path = imagePublishInfo.getPath();
                    } else {
                        path = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(list, path)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("source_count", imageAlbumItems.size());
                        ImageOriginInfo imageOriginInfo = imageQualityInfo.getImageOriginInfo();
                        String str = "";
                        if (imageOriginInfo != null) {
                            String sourceBitDepth = imageOriginInfo.getSourceBitDepth();
                            if (sourceBitDepth == null) {
                                sourceBitDepth = "";
                            }
                            jSONObject.put("source_bit_depth", sourceBitDepth);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(imageOriginInfo.getSourceWidth());
                            sb.append('x');
                            sb.append(imageOriginInfo.getSourceHeight());
                            jSONObject.put("source_resolution", StringBuilderCache.release(sb));
                            String sourceEncodeType = imageOriginInfo.getSourceEncodeType();
                            if (sourceEncodeType == null) {
                                sourceEncodeType = "";
                            }
                            jSONObject.put("source_encode_type", sourceEncodeType);
                            jSONObject.put("source_file_size", imageOriginInfo.getSourceFileSize());
                            String sourceColorFormat = imageOriginInfo.getSourceColorFormat();
                            if (sourceColorFormat == null) {
                                sourceColorFormat = "";
                            }
                            jSONObject.put("source_color_format", sourceColorFormat);
                            String sourceColorSpace = imageOriginInfo.getSourceColorSpace();
                            if (sourceColorSpace == null) {
                                sourceColorSpace = "";
                            }
                            jSONObject.put("source_color_space", sourceColorSpace);
                        }
                        ImageEditInfo imageEditInfo = imageQualityInfo.getImageEditInfo();
                        String str2 = "bt709";
                        if (imageEditInfo != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(imageEditInfo.getResizeWidth());
                            sb2.append('x');
                            sb2.append(imageEditInfo.getResizeHeight());
                            jSONObject.put("resize_resolution", StringBuilderCache.release(sb2));
                            String resizeFormat = imageEditInfo.getResizeFormat();
                            if (resizeFormat == null) {
                                resizeFormat = "";
                            }
                            jSONObject.put("resize_format", resizeFormat);
                            String resizeDecodeType = imageEditInfo.getResizeDecodeType();
                            if (resizeDecodeType == null) {
                                resizeDecodeType = "";
                            }
                            jSONObject.put("resize_decode_type", resizeDecodeType);
                            String resizeMode = imageEditInfo.getResizeMode();
                            if (resizeMode == null) {
                                resizeMode = "";
                            }
                            jSONObject.put("resize_mode", resizeMode);
                            String displayColorSpace = imageEditInfo.getDisplayColorSpace();
                            if (displayColorSpace == null) {
                                displayColorSpace = "bt709";
                            }
                            jSONObject.put("display_colorspace", displayColorSpace);
                            String displayFormat = imageEditInfo.getDisplayFormat();
                            if (displayFormat == null) {
                                displayFormat = "";
                            }
                            jSONObject.put("display_format", displayFormat);
                            String displayDepth = imageEditInfo.getDisplayDepth();
                            if (displayDepth == null) {
                                displayDepth = "";
                            }
                            jSONObject.put("display_depth", displayDepth);
                        }
                        ImagePublishInfo imagePublishInfo2 = imageQualityInfo.getImagePublishInfo();
                        if (imagePublishInfo2 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(imagePublishInfo2.getWidth());
                            sb3.append('x');
                            sb3.append(imagePublishInfo2.getHeight());
                            jSONObject.put("encode_resolution", StringBuilderCache.release(sb3));
                            String encodeType = imagePublishInfo2.getEncodeType();
                            if (encodeType == null) {
                                encodeType = "";
                            }
                            jSONObject.put("encode_type", encodeType);
                            jSONObject.put("encode_size", imagePublishInfo2.getFileSize());
                            String encodeDepth = imagePublishInfo2.getEncodeDepth();
                            if (encodeDepth == null) {
                                encodeDepth = "";
                            }
                            jSONObject.put("encode_depth", encodeDepth);
                            String encodeColorSpace = imagePublishInfo2.getEncodeColorSpace();
                            if (encodeColorSpace != null) {
                                str2 = encodeColorSpace;
                            }
                            jSONObject.put("encode_colorspace", str2);
                            String encodeApi = imagePublishInfo2.getEncodeApi();
                            if (encodeApi != null) {
                                str = encodeApi;
                            }
                            jSONObject.put("encode_api", str);
                            jSONObject.put("encode_isreencode", imagePublishInfo2.getIsreencode());
                        }
                        int i = 0;
                        jSONObject.put("publish_type", 0);
                        jSONObject.put("fast_import", 0);
                        jSONObject.put("source_count", videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size());
                        jSONObject.put("resize_format", "raw");
                        jSONObject.put("edit_enhance", videoPublishEditModel.autoEnhanceOn ? 1 : 0);
                        LIZJ("edit_filter_id", imageEditBean.getFilterInfo().getFilterId(), jSONObject);
                        LIZJ("edit_filter_name", imageEditBean.getFilterInfo().getFilterName(), jSONObject);
                        StringBuilder sb4 = new StringBuilder();
                        StringBuilder sb5 = new StringBuilder();
                        Iterator<ImageStickerItemModel> it = imageEditBean.getStickerInfo().getStickers().iterator();
                        while (it.hasNext()) {
                            ImageStickerItemModel next = it.next();
                            if (!next.getHasTextSticker()) {
                                if (sb4.length() > 0) {
                                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb4.append(next.getStickerId());
                            } else {
                                if (sb5.length() > 0) {
                                    sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                ImageTextStickerParam textParam = next.getTextParam();
                                if (textParam != null) {
                                    fontType = textParam.getFontType();
                                } else {
                                    fontType = null;
                                }
                                sb5.append(fontType);
                            }
                        }
                        LIZJ("edit_sticker_id", sb4.toString(), jSONObject);
                        LIZJ("edit_text_id", sb5.toString(), jSONObject);
                        ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
                        if (imageAdjustInfo != null && !imageAdjustInfo.isInit()) {
                            i = 1;
                        }
                        jSONObject.put("edit_crop_image", i);
                        jSONArray.put(jSONObject);
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(str, str2);
        }
    }
}
