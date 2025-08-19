package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.window.DialogProperty;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* renamed from: X.152v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204986152v {
    public static long LIZ;
    public static final Map<String, Integer> LIZIZ;

    public static String LIZIZ(int i) {
        switch (i) {
            case 13:
                return "com.ss.android.article.news";
            case 32:
                return "com.ss.android.article.video";
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return "com.ss.android.article.lite";
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return "com.ss.android.auto";
            case 1128:
                return "com.ss.android.ugc.aweme";
            case 1161:
                return "com.ss.android.lark";
            case 1277:
                return "com.ss.android.ex.parent";
            case 1319:
                return "com.sup.android.superb";
            case 1967:
                return "com.dragon.read";
            case 2329:
                return "com.ss.android.ugc.aweme.lite";
            case 3040:
                return "com.xs.fm";
            case 10001:
                return "com.lemon.faceu";
            case 150121:
                return "com.gorgeous.lite";
            default:
                return "";
        }
    }

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        map.put("snssdk143", 13);
        map.put("snssdk35", 35);
        map.put("snssdk2329", 2329);
        map.put("dragon1967", 1967);
        map.put("novelfm3040", 3040);
        map.put("snssdk32", 32);
        map.put("snssdk36", 36);
        map.put("bds", 1319);
        map.put("ulike", 150121);
        map.put("faceu", 10001);
        map.put("snssdk1277", 1277);
        map.put("lark", 1161);
        map.put("snssdk1128", 1128);
    }

    public static void LJ(final PopupModel popupModel) {
        if (popupModel == null) {
            return;
        }
        if (TextUtils.isEmpty(popupModel.getPicUrl())) {
            LIZLLL(popupModel);
        } else {
            ImagePreloadManager.getInstance().downloadImage(popupModel.getPicUrl(), new ImagePreloadManager.Callback() { // from class: X.153G
                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onError() throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download fail, imageUrl= ");
                    sb.append(popupModel.getPicUrl());
                    LuckyDogLogger.i("LuckyDogFlexibleDialogManager", StringBuilderCache.release(sb));
                    C204986152v.LIZLLL(popupModel);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onSuccess(String str) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download success: filePath= ");
                    sb.append(str);
                    sb.append(", imageUrl= ");
                    sb.append(popupModel.getPicUrl());
                    LuckyDogLogger.i("LuckyDogFlexibleDialogManager", StringBuilderCache.release(sb));
                    C204986152v.LIZLLL(popupModel);
                }
            });
        }
    }

    public static void LIZLLL(final PopupModel popupModel) throws JSONException {
        if (popupModel == null) {
            return;
        }
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        if (currentTimeStamp <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTime less than 0, value is ");
            sb.append(currentTimeStamp);
            LuckyDogLogger.i("LuckyDogFlexibleDialogManager", StringBuilderCache.release(sb));
            long popupId = popupModel.getPopupId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("currentTime less than 0, value is ");
            sb2.append(currentTimeStamp);
            C151E.LJFF(popupId, "", "before enqueue fail，currentTime less than 0", StringBuilderCache.release(sb2), false);
            return;
        }
        long tsShowMs = popupModel.getTsShowMs() - currentTimeStamp;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("currentTime= ");
        sb3.append(currentTimeStamp);
        sb3.append(", timeDiff= ");
        sb3.append(tsShowMs);
        LuckyDogLogger.i("LuckyDogFlexibleDialogManager", StringBuilderCache.release(sb3));
        long popupId2 = popupModel.getPopupId();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("currentTime= ");
        sb4.append(currentTimeStamp);
        sb4.append(", timeDiff= ");
        sb4.append(tsShowMs);
        C151E.LJFF(popupId2, "", "before enqueue has diff", StringBuilderCache.release(sb4), true);
        if (tsShowMs > 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C151E.LIZJ;
            Runnable runnable = (Runnable) concurrentHashMap.get(Long.valueOf(popupModel.getPopupId()));
            if (runnable != null) {
                QmiHandler.removeCallbacks2(C151E.LIZIZ, runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.153M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C204986152v.LIZ(popupModel);
                }
            };
            concurrentHashMap.put(Long.valueOf(popupModel.getPopupId()), runnable2);
            C151E.LIZIZ.postDelayed(runnable2, tsShowMs);
            return;
        }
        LIZ(popupModel);
    }

    public static void LIZ(final PopupModel popupModel) throws JSONException {
        String amount;
        if (popupModel == null) {
            throw new NullPointerException("getPopupId");
        }
        C151E.LJFF(popupModel.getPopupId(), "", "enqueueFlexibleDialog before enqueue success", "enqueueFlexibleDialog", true);
        Bundle bundle = new Bundle();
        bundle.putLong("popup_id", popupModel.getPopupId());
        bundle.putInt("popup_type", popupModel.getPopupType());
        bundle.putString(MiPushMessage.KEY_TITLE, popupModel.getTitle());
        bundle.putString("sub_title", popupModel.getSubTitle());
        bundle.putString("button_text", popupModel.getButton());
        bundle.putStringArrayList("button_bg_color", popupModel.getButtonBgColor());
        bundle.putString("button_bg_url", popupModel.getButtonBgUrl());
        bundle.putString("bg_color", popupModel.getBgColor());
        bundle.putString("close_color", popupModel.getCloseColor());
        bundle.putBoolean("hide_close", popupModel.isHideCloseBtn());
        bundle.putString("callback_url", popupModel.getCallbackUrl());
        String unit = "";
        if (popupModel.getReward() == null) {
            amount = "";
        } else {
            amount = popupModel.getReward().getAmount();
        }
        bundle.putString("reward_amount", amount);
        if (popupModel.getReward() != null) {
            unit = popupModel.getReward().getUnit();
        }
        bundle.putString("reward_unit", unit);
        bundle.putString("pic_url", popupModel.getPicUrl());
        bundle.putString("schema", popupModel.getSchema());
        bundle.putBoolean("forbid_landscape", popupModel.isForbidLandscape());
        int i = 2;
        if (popupModel.getPosition() != 2) {
            i = 0;
        }
        bundle.putInt("key_scene", i);
        bundle.putStringArrayList("key_position_url", popupModel.getPosUrl());
        bundle.putInt("position", popupModel.getPosition());
        bundle.putStringArrayList("block_list", popupModel.getBlockList());
        bundle.putStringArrayList("allow_list", popupModel.getAllowList());
        bundle.putString("enter_from", popupModel.getEnterFrom());
        bundle.putLong("enter_time", System.currentTimeMillis());
        if (popupModel.getTsExpireMs() > 0) {
            bundle.putLong("key_expire_time_ms", popupModel.getTsExpireMs());
        }
        bundle.putString("key_priority", DialogProperty.getPriorityNameByValue(popupModel.getPriority()));
        bundle.putInt("is_force", popupModel.getIsForce());
        bundle.putBoolean("is_feedback", popupModel.getIsFeedbackPop());
        if (!LuckyDogLocalStorage.hasShownPopup(popupModel.getPopupId()) && popupModel.getIsForce() == 1) {
            C151E.LJFF(popupModel.getPopupId(), "", "enqueueFlexibleDialog force dialog", "enqueueFlexibleDialog force dialog", true);
            C204989152y.LJIIIZ(new C204988152x(LuckyDogFlexibleDialog.class, bundle), new IDialogCallback() { // from class: X.153L
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onDialogNotShow() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueFlexibleDialog force dialog not show", "enqueueFlexibleDialog force dialog not show", true);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onDismiss() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueFlexibleDialog force dialog dismiss", "enqueueFlexibleDialog force dialog dismiss", true);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onShow() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueFlexibleDialog force dialog show", "enqueueFlexibleDialog force dialog show success", true);
                }
            });
        } else {
            if (C204989152y.LIZ(popupModel.getPopupId())) {
                C204989152y.LJIIJ(popupModel.getPopupId());
            }
            C204989152y.LIZJ(LuckyDogFlexibleDialog.class, bundle);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1 A[Catch: Exception -> 0x0105, TryCatch #1 {Exception -> 0x0105, blocks: (B:26:0x0074, B:27:0x0080, B:29:0x0085, B:30:0x00a7, B:33:0x00b0, B:50:0x00ed, B:52:0x00f1, B:36:0x00b9, B:39:0x00c4, B:42:0x00cf, B:45:0x00da, B:48:0x00e5, B:54:0x00f8), top: B:66:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204986152v.LIZJ(java.lang.String):void");
    }
}
