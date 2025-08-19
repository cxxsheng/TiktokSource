package X;

import android.os.Looper;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.base.RenderTriggerType;
import com.bytedance.android.livesdkapi.depend.model.PermeateEffectType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0nMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1436050nMe {
    public static PthreadHandlerThreadV2 LIZ;
    public static TransmitHandler LIZIZ;
    public static boolean LIZJ;

    public static void LJII() {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.TTLIVE_ANCHOR_PREFIX_GET_LINK_OBJ_STICKERS, null, null, null);
        c944660aa5LIZJ.LJIILIIL(-1);
        c944660aa5LIZJ.LJIIIIZZ("", "origin_extra");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZ(boolean z) {
        String str;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_BEAUTY_EFFECT_STATUS, null, null, null);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIIIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_RENDER_EFFECT, null, null, null);
        c944660aa5LIZJ.LJIIIIZZ(type, "mutex_type");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIIJ(boolean z) {
        String str;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_NO_BEAUTIFY_STATUS, null, null, null);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIILJJIL(long j) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_RECOMMEND_STICKER, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LJIIIIZZ(Long.valueOf(j), "effect_id");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJI(int i, String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_CAMPAIGN_STICKER, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIILIIL(int i, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_RECOMMEND_STICKER, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(extra, "origin_extra");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIJ(String extra, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_START_LIVE_RESTORE_EFFECT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LJIIIIZZ(extra, MiPushMessage.KEY_EXTRA);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJFF(String panel, List<? extends EffectCategoryModel> categoryList) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
        Iterator<T> it = categoryList.iterator();
        while (it.hasNext()) {
            arrayList.add(((EffectCategoryModel) it.next()).getKey());
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_PANEL, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LJIIIIZZ(arrayList, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZLLL(int i, String panel, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_LIST, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJ(int i, String panel, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_PANEL, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIIJJI(int i, PermeateEffectType permeateEffectType, String page) throws JSONException {
        Intrinsics.checkNotNullParameter(permeateEffectType, "permeateEffectType");
        Intrinsics.checkNotNullParameter(page, "page");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_PERMEATE_STICKER, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(page);
        c944660aa5LIZJ.LIZLLL(permeateEffectType.getTypeName());
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIIL(long j, String panel, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_PREVIEW_BEAUTY_FAST_RESTORE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        if (z) {
            str = "refresh";
        } else {
            str = "init";
        }
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LIZLLL(panel);
        c944660aa5LIZJ.LJI(j, "duration");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZIZ(int i, String panel, String category, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_LIST_BY_CATEGORY, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LIZLLL(category);
        c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZJ(long j, List effectList, String panel, String category) throws JSONException {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_LIST_BY_CATEGORY, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(panel);
        c944660aa5LIZJ.LIZLLL(category);
        c944660aa5LIZJ.LJI(j, "duration");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIIIIZZ(String effectID, String failReason, boolean z, boolean z2) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GIFT_MENU_STICKER_RENDER, null, null, null);
        if (z2) {
            i = 0;
        } else {
            i = -1;
        }
        c944660aa5LIZJ.LJIILIIL(i);
        if (z) {
            str = "add";
        } else {
            str = "remove";
        }
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LJIIIIZZ(effectID, "effect_id");
        c944660aa5LIZJ.LJIIIIZZ(failReason, "fail_reason");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static final void LJIIZILJ(int i, RenderTriggerType renderTriggerType, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_RENDER_EFFECT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(str, MiPushCommandMessage.KEY_REASON);
        c944660aa5LIZJ.LJIIIIZZ(str2, "trace");
        c944660aa5LIZJ.LJIIIIZZ(str3, "curList");
        c944660aa5LIZJ.LJIIIIZZ(str4, "addList");
        c944660aa5LIZJ.LJIIIIZZ(str5, "removeList");
        c944660aa5LIZJ.LJIIIIZZ(str6, "endType");
        c944660aa5LIZJ.LJIIIIZZ(str7, "extraLog");
        if (renderTriggerType != null) {
            c944660aa5LIZJ.LJIIIIZZ(renderTriggerType.name(), "renderTriggerType");
        }
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJIILL(final int i, final RenderTriggerType renderTriggerType, final String reason, final String trace, final String curList, final String addList, final String removeList, final String endType, final String extraLog) {
        Looper looper;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(curList, "curList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Intrinsics.checkNotNullParameter(removeList, "removeList");
        Intrinsics.checkNotNullParameter(endType, "endType");
        Intrinsics.checkNotNullParameter(extraLog, "extraLog");
        if (!C936890aNY.LIZ.getValue().booleanValue()) {
            if (!LIZJ) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LiveEffectMonitor");
                LIZ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                PthreadHandlerThreadV2 pthreadHandlerThreadV22 = LIZ;
                if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(looper);
                    QmiHandler.setName2(transmitHandler, "LiveEffectMonitor_initHandler_handler");
                    LIZIZ = transmitHandler;
                }
                LIZJ = true;
            }
            TransmitHandler transmitHandler2 = LIZIZ;
            if (transmitHandler2 != null) {
                transmitHandler2.post(new Runnable() { // from class: X.0nMf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1436050nMe.LJIIZILJ(i, renderTriggerType, reason, trace, curList, addList, removeList, endType, extraLog);
                    }
                });
                return;
            }
            return;
        }
        LJIIZILJ(i, renderTriggerType, reason, trace, curList, addList, removeList, endType, extraLog);
    }
}
