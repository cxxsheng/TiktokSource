package X;

import Y.AComparatorS791S0100000_4;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContext;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0SFY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFY {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZLLL(StickerItemModel stickerItemModel) {
        ArrayList arrayList = new ArrayList();
        if (stickerItemModel == null) {
            return arrayList;
        }
        try {
            arrayList.add(C744300T1l.LJIIIIZZ(((TextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextStickerData.class)).getTextWrapList()));
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex5", "gtestidte", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return arrayList;
        }
    }

    public static JSONArray LJ(List source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = source.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    @JvmStatic
    public static final void LIZ(MainBusinessContext mainBusinessContext, JSONArray stickerTextArray) throws JSONException {
        List<InteractStickerStruct> listLJIIJJI;
        LiveNoticeStruct liveNoticeStruct;
        InterfaceC946280ach extra;
        LiveNoticeStruct liveNoticeStruct2;
        InterfaceC946280ach extra2;
        String title;
        String title2;
        InterfaceC946280ach extra3;
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(mainBusinessContext, interactTrackPage);
        ArrayList arrayList = new ArrayList();
        if (listLJIIIZ != null && (listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 11, interactTrackPage)) != null && (!listLJIIJJI.isEmpty())) {
            for (InteractStickerStruct interactStickerStruct : listLJIIJJI) {
                if (interactStickerStruct.getType() == 11 && (liveNoticeStruct = interactStickerStruct.getLiveNoticeStruct()) != null && (extra = liveNoticeStruct.getExtra()) != null && extra.isAvatarStyle() && (liveNoticeStruct2 = interactStickerStruct.getLiveNoticeStruct()) != null && (extra2 = liveNoticeStruct2.getExtra()) != null && (title = extra2.getTitle()) != null && title.length() > 0) {
                    LiveNoticeStruct liveNoticeStruct3 = interactStickerStruct.getLiveNoticeStruct();
                    if (liveNoticeStruct3 == null || (extra3 = liveNoticeStruct3.getExtra()) == null || (title2 = extra3.getTitle()) == null) {
                        title2 = "";
                    }
                    arrayList.add(title2);
                }
            }
        }
        if (!C676810QZw.LIZ(arrayList)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 26);
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
                jSONObject.put("data", jSONArray);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex5", "alivnotstite", "org/json/JSONException", ProfileManager.VERSION);
            }
            stickerTextArray.put(jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZIZ(BaseShortVideoContext baseShortVideoContext, JSONArray jSONArray) {
        String string;
        if (!(baseShortVideoContext instanceof VideoPublishEditModel)) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
        Function function = C0SFZ.a;
        Function function2 = C722360SFb.a;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (videoPublishEditModel.hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : videoPublishEditModel.infoStickerModel.stickers) {
                Object objApply = function.apply(stickerItemModel);
                Intrinsics.checkNotNull(objApply);
                if (((Boolean) objApply).booleanValue()) {
                    Intrinsics.checkNotNull(stickerItemModel);
                    arrayList.add(stickerItemModel);
                }
            }
        }
        if (arrayList.isEmpty()) {
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            Collections.sort(arrayList, new AComparatorS791S0100000_4(AFLambdaS430S0000000_17.get$arr$(4), 6));
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) function2.apply(arrayList.get(i)));
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (string.length() > 0) {
            try {
                jSONArray.put(new JSONObject().put("type", 5).put("data", new JSONArray().put(string)));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex5", "asub8j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(BaseShortVideoContext baseShortVideoContext, JSONArray jSONArray) {
        CanvasExtra extra;
        CanvasInteractContext interactContext;
        CanvasExtra extra2;
        String canvasNewStyleNick;
        String canvasNewStyleNick2;
        CanvasExtra extra3;
        if (!(baseShortVideoContext instanceof VideoPublishEditModel)) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
        Function function = C722350SFa.a;
        Function function2 = C719070S2k.a;
        JSONArray jSONArray2 = new JSONArray();
        ArrayList arrayList = new ArrayList();
        if (videoPublishEditModel.hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : videoPublishEditModel.infoStickerModel.stickers) {
                Object objApply = function.apply(stickerItemModel);
                Intrinsics.checkNotNull(objApply);
                if (((Boolean) objApply).booleanValue()) {
                    Intrinsics.checkNotNull(stickerItemModel);
                    arrayList.add(stickerItemModel);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList, new AComparatorS791S0100000_4(AFLambdaS430S0000000_17.get$arr$(5), 6));
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (!TextUtils.isEmpty((String) function2.apply(arrayList.get(i)))) {
                    jSONArray2.put(function2.apply(arrayList.get(i)));
                }
            }
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        String username = null;
        if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null && (canvasNewStyleNick = extra2.getCanvasNewStyleNick()) != null && canvasNewStyleNick.length() != 0) {
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 != null && (extra3 = canvasVideoData2.getExtra()) != null) {
                canvasNewStyleNick2 = extra3.getCanvasNewStyleNick();
            } else {
                canvasNewStyleNick2 = null;
            }
            jSONArray2.put(canvasNewStyleNick2);
        } else if (!TextUtils.isEmpty(videoPublishEditModel.getCanvasNewStyleNick())) {
            jSONArray2.put(videoPublishEditModel.getCanvasNewStyleNick());
        }
        if (videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 9) {
            CanvasVideoData canvasVideoData3 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData3 != null && (extra = canvasVideoData3.getExtra()) != null && (interactContext = extra.getInteractContext()) != null) {
                username = interactContext.getUsername();
            }
            jSONArray2.put(username);
        }
        if (jSONArray2.length() > 0) {
            try {
                jSONArray.put(new JSONObject().put("type", 4).put("data", jSONArray2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex5", "atex3j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (videoPublishEditModel.getCoverPublishModel().getEffectTextModel().getHasCoverText() && videoPublishEditModel.getCoverPublishModel().getEffectTextModel().getTextSticker() != null) {
            try {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it = ((ArrayList) LIZLLL(((VideoPublishEditModel) baseShortVideoContext).getCoverPublishModel().getEffectTextModel().getTextSticker())).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray3.put(str);
                    }
                }
                if (jSONArray3.length() > 0) {
                    jSONArray.put(new JSONObject().put("type", 9).put("data", jSONArray3));
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.tex.tex5", "atex3j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
