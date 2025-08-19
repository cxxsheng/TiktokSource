package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* renamed from: X.151C, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151C implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z;
        boolean z2;
        PopupModel popupModel;
        boolean z3;
        boolean z4;
        LuckyDogLocalSettings localSettings;
        LinkedHashSet<String> popupSet;
        long j = this.a;
        Iterator<C204988152x> it = C204989152y.LJI.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().LIZIZ() == j) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        long j2 = this.a;
        LinkedHashSet<PopupModel> linkedHashSetLIZJ = AnonymousClass1518.LIZJ();
        if (linkedHashSetLIZJ != null) {
            Iterator<PopupModel> it2 = linkedHashSetLIZJ.iterator();
            while (it2.hasNext()) {
                if (it2.next().getPopupId() == j2) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        long j3 = this.a;
        C204932150t c204932150t = C204938150z.LIZ;
        try {
            localSettings = LuckyDogSettingsManager.getLocalSettings();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.wi.LuckyDogDialogTracker", "getPopupModel", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogDialogTracker", "getPopupSet meet throwable, " + th);
        }
        if (localSettings != null && (popupSet = localSettings.getPopupSet()) != null && (!popupSet.isEmpty())) {
            Iterator<String> it3 = popupSet.iterator();
            while (it3.hasNext()) {
                popupModel = (PopupModel) new Gson().fromJson(it3.next(), PopupModel.class);
                if (popupModel != null && popupModel.getPopupId() == j3) {
                    break;
                }
            }
            popupModel = new PopupModel();
        } else {
            popupModel = new PopupModel();
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C151E.LIZJ;
        boolean zContainsKey = concurrentHashMap.containsKey(Long.valueOf(this.a));
        if (zContainsKey) {
            Runnable runnable = (Runnable) concurrentHashMap.get(Long.valueOf(this.a));
            if (runnable != null) {
                QmiHandler.removeCallbacks2(C151E.LIZIZ, runnable);
            }
            concurrentHashMap.remove(Long.valueOf(this.a));
        }
        AnonymousClass1518.LJFF(this.a);
        C204989152y.LJIIJ(this.a);
        ((HashSet) C151E.LIZ).remove(Long.valueOf(this.a));
        if (!z) {
            if (z2 || zContainsKey) {
                LuckyDogEventHelper.popupRemoveBeforeEnqueueEvent(this.a, popupModel.getTitle(), popupModel.getPopupKey(), "cancel_popup");
                long j4 = this.a;
                String title = popupModel.getTitle();
                String popupKey = popupModel.getPopupKey();
                if (popupModel.getIsForce() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                C204938150z.LJI(j4, title, popupKey, "cancel_popup", "cancel_popup", z4);
            }
        } else {
            AnonymousClass1535.LIZIZ("cancel_popup", this.a, popupModel.getTitle(), popupModel.getPopupKey(), "cancel_popup", false, popupModel.getIsForce(), "cancel_popup");
            long j5 = this.a;
            String title2 = popupModel.getTitle();
            String popupKey2 = popupModel.getPopupKey();
            if (popupModel.getIsForce() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            C204938150z.LJI(j5, title2, popupKey2, "cancel_popup", "cancel_popup", z3);
        }
        C151E.LJ(this.a);
        C151E.LJFF(this.a, LuckyDialogConstants.PopupType.REMOVE_POP.getType(), "remove dialog", "remove dialog", false);
    }

    public C151C(long j) {
        this.a = j;
    }
}
