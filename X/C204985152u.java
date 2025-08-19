package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.window.DialogProperty;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.152u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204985152u {
    public static volatile String LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZJ(final PopupModel popupModel) {
        if (popupModel == null) {
            return;
        }
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        if (currentTimeStamp <= 0) {
            long popupId = popupModel.getPopupId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTime is less than 0, value is ");
            sb.append(currentTimeStamp);
            C151E.LJFF(popupId, "", "showLynxDialog before enqueue fail", StringBuilderCache.release(sb), false);
            return;
        }
        long tsShowMs = popupModel.getTsShowMs() - currentTimeStamp;
        long popupId2 = popupModel.getPopupId();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enqueue daily, currentTime =  ");
        sb2.append(currentTimeStamp);
        sb2.append(", timeDiff: ");
        sb2.append(tsShowMs);
        sb2.append(", showTime = ");
        sb2.append(popupModel.getTsShowMs());
        C151E.LJFF(popupId2, "", "showLynxDialog before enqueue has diff", StringBuilderCache.release(sb2), true);
        if (tsShowMs > 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C151E.LIZJ;
            Runnable runnable = (Runnable) concurrentHashMap.get(Long.valueOf(popupModel.getPopupId()));
            if (runnable != null) {
                QmiHandler.removeCallbacks2(C151E.LIZIZ, runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.153N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C204985152u.LIZ(popupModel);
                }
            };
            concurrentHashMap.put(Long.valueOf(popupModel.getPopupId()), runnable2);
            C151E.LIZIZ.postDelayed(runnable2, tsShowMs);
            return;
        }
        LIZ(popupModel);
    }

    public static void LIZ(final PopupModel popupModel) {
        long popupId;
        String amount;
        String unit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueLynxDialog, popup_id= ");
        if (popupModel == null) {
            popupId = -1;
        } else {
            popupId = popupModel.getPopupId();
        }
        sb.append(popupId);
        LuckyDogLogger.i("LuckyDogLynxDialogManager", StringBuilderCache.release(sb));
        if (popupModel == null) {
            C151E.LJFF(-11L, "", "showLynxDialog before enqueue fail popupModel = null", "enqueueLynxDialog popupModel = null", false);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_lynx_schema", popupModel.getLynxSchema());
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
        String str = "";
        if (popupModel.getReward() == null) {
            amount = "";
        } else {
            amount = popupModel.getReward().getAmount();
        }
        bundle.putString("reward_amount", amount);
        if (popupModel.getReward() == null) {
            unit = "";
        } else {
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
        if (popupModel.getTsExpireMs() > 0) {
            bundle.putLong("key_expire_time_ms", popupModel.getTsExpireMs());
        }
        bundle.putString("key_priority", DialogProperty.getPriorityNameByValue(popupModel.getPriority()));
        bundle.putString(MiPushMessage.KEY_EXTRA, popupModel.getExtra());
        bundle.putString("popup_key", popupModel.getPopupKey());
        bundle.putString(Scene.SCENE_SERVICE, popupModel.getScene());
        bundle.putBoolean("not_show_once", popupModel.notShowOnce());
        bundle.putBoolean("tiny_enqueue", popupModel.getTinyEnqueue());
        bundle.putBoolean("is_tiny", popupModel.getIsTiny());
        bundle.putString("enter_from", popupModel.getEnterFrom());
        bundle.putLong("enter_time", System.currentTimeMillis());
        bundle.putInt("is_force", popupModel.getIsForce());
        bundle.putBoolean("is_feedback", popupModel.getIsFeedbackPop());
        String str2 = popupModel.LJJIJL;
        if (str2 != null) {
            str = str2;
        }
        bundle.putString("report_pop_url", str);
        if (!LuckyDogLocalStorage.hasShownPopup(popupModel.getPopupId()) && popupModel.getIsForce() == 1) {
            C151E.LJFF(popupModel.getPopupId(), "", "enqueueLynxDialog force dialog success", "enqueueLynxDialog force dialog", true);
            C204989152y.LJIIIZ(new C204988152x(LuckyDogFlexibleDialog.class, bundle), new IDialogCallback() { // from class: X.153I
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onDialogNotShow() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueLynxDialog force dialog show fail", "enqueueLynxDialog force dialog not show", true);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onDismiss() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueLynxDialog force dialog dismiss", "enqueueLynxDialog force dialog dismiss", true);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                public final void onShow() {
                    C151E.LJFF(popupModel.getPopupId(), "", "enqueueLynxDialog force dialog success", "enqueueLynxDialog force dialog show success", true);
                }
            });
        } else {
            if (C204989152y.LIZ(popupModel.getPopupId())) {
                C204989152y.LJIIJ(popupModel.getPopupId());
            }
            C204989152y.LIZLLL(bundle);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a8, code lost:
    
        if (r7.isInSafeAuthorityList(r3, r4) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(final X.C204988152x r34, final com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204985152u.LIZIZ(X.152x, com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback):boolean");
    }
}
