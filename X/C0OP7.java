package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingDialog;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OP7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OP7 {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECCommerceUtils_<clinit>_sMainHandler");
        LIZ = transmitHandler;
    }

    public static ECUIPromotion LIZLLL(ECPromotion eCPromotion) {
        return LJFF(eCPromotion, C625110OXa.LIZ(), 0L, Boolean.TRUE, 0L);
    }

    public static void LJIIIZ(int i) {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.notifyPushStream(i);
        }
    }

    public static void LJIILJJIL(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            LIZ.post(runnable);
        }
    }

    public static String LJIIIIZZ(long j) {
        if (j % 100 == 0) {
            return String.valueOf(j / 100);
        }
        if (j % 10 == 0) {
            return String.format(Locale.US, "%.1f", Double.valueOf(j / 100.0d));
        }
        return String.format(Locale.US, "%.2f", Double.valueOf(j / 100.0d));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C562240Lud LIZIZ(X.C0OPH r6) {
        /*
            if (r6 != 0) goto L4
            r0 = 0
            return r0
        L4:
            X.0Lud r3 = new X.0Lud
            r3.<init>()
            java.lang.String r0 = r6.LIZ
            r3.LJIIJ = r0
            int r5 = r6.LJIIL
            r2 = 0
            r4 = 1
            if (r5 <= 0) goto La2
            int r0 = r5 % 10
            if (r0 != r4) goto La2
            r0 = 1
        L18:
            r1 = 3
            if (r0 == 0) goto L72
            r3.LIZ = r4
            double r4 = r6.LJIILJJIL
            r3.LIZIZ = r4
        L21:
            java.lang.String r0 = r6.LJIJJ
            r3.LJ = r0
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.LIZIZ
            r4.append(r0)
            java.lang.String r0 = "-"
            r4.append(r0)
            java.lang.String r0 = r6.LIZJ
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r3.LJFF = r0
            int r0 = r6.LIZLLL
            r3.LJI = r0
            int r0 = r6.LJ
            r3.LJII = r0
            java.lang.String r0 = r6.LJIJI
            r3.LJIIIIZZ = r0
            java.lang.String r0 = r6.LJIILL
            r3.LJIILJJIL = r0
            int r0 = r6.LJJ
            r3.LJIIIZ = r0
            int r0 = r6.LJJIFFI
            if (r0 != r1) goto L57
            r2 = 1
        L57:
            r3.LJIIJJI = r2
            int r0 = r6.LJJIIJZLJL
            r3.LJIIL = r0
            int r0 = r6.LJJIIZ
            r3.LJIILIIL = r0
            java.lang.String r0 = r6.LJJJJI
            r3.LJIILL = r0
            long r0 = r6.LJJJIL
            r3.LJIILLIIL = r0
            long r0 = r6.LJJJJ
            r3.LJIIZILJ = r0
            long r0 = r6.LJJJJIZL
            r3.LJIJ = r0
            return r3
        L72:
            r4 = 2
            if (r5 <= 0) goto L95
            int r0 = r5 % 10
            if (r0 != r4) goto L82
            r3.LIZ = r4
            int r0 = r6.LJIIJ
            int r0 = r0 / 100
            r3.LIZJ = r0
            goto L21
        L82:
            int r0 = r5 % 10
            if (r0 != r1) goto L95
            r3.LIZ = r1
            int r0 = r6.LJIIJ
            int r0 = r0 / 100
            r3.LIZJ = r0
            int r0 = r6.LJIIIZ
            int r0 = r0 / 100
            r3.LIZLLL = r0
            goto L21
        L95:
            int r0 = r6.LJIIJ
            int r0 = r0 / 100
            r3.LIZJ = r0
            int r0 = r6.LJIIIZ
            int r0 = r0 / 100
            r3.LIZLLL = r0
            goto L21
        La2:
            r0 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OP7.LIZIZ(X.0OPH):X.0Lud");
    }

    public static ECPromotion LIZJ(ECCurrentPromotion eCCurrentPromotion) {
        List<ECPromotion> promotions;
        ECPromotion eCPromotion = null;
        if (eCCurrentPromotion == null) {
            return null;
        }
        LJIILIIL(eCCurrentPromotion.extraParam, eCCurrentPromotion.getPromotions());
        if (eCCurrentPromotion.getPromotions() != null && eCCurrentPromotion.getPromotions().size() > 0 && (promotions = eCCurrentPromotion.getPromotions()) != null && (eCPromotion = promotions.get(0)) != null) {
            eCPromotion.statusCode = eCCurrentPromotion.statusCode;
            eCPromotion.statusMessage = eCCurrentPromotion.statusMessage;
            ECCurrentPromotion.CommodityIcon commodityIcon = eCCurrentPromotion.commodityIconInfo;
            if (commodityIcon != null) {
                eCPromotion.productType = commodityIcon.productType;
                eCPromotion.upIcon = commodityIcon.upIcon;
                eCPromotion.bottomIcon = commodityIcon.bottomIcon;
                eCPromotion.buttomIconWide = commodityIcon.buttomIconWide;
                eCPromotion.liveRoomType = commodityIcon.liveRoomType;
                eCPromotion.upDesc = commodityIcon.upDesc;
                eCPromotion.topIcon = commodityIcon.topIcon;
                eCPromotion.upIconTagTrack = commodityIcon.upIconTagTrack;
                eCPromotion.background = commodityIcon.background;
            }
            eCPromotion.showDuration = eCCurrentPromotion.showDuration;
            eCPromotion.carouselTime = eCCurrentPromotion.carouselTime;
            eCPromotion.rawCampaign = eCCurrentPromotion.campaign;
            eCPromotion.serverTime = eCCurrentPromotion.serverTime;
            eCPromotion.logicalClock = eCCurrentPromotion.logicalClock;
            eCPromotion.floatWindowInfo = eCCurrentPromotion.floatWindowInfo;
            eCPromotion.extendInfo = eCCurrentPromotion.extendInfo;
            eCPromotion.roomType = eCCurrentPromotion.roomType;
            eCPromotion.isRetry = eCCurrentPromotion.isRetry;
            eCPromotion.publicArea = eCCurrentPromotion.publicArea;
            eCPromotion.skinData = eCCurrentPromotion.skinData;
            eCPromotion.showPriority = eCCurrentPromotion.showPriority;
            eCPromotion.replaceRelatedInfo = eCCurrentPromotion.replaceRelatedInfo;
            ECCurrentPromotion.Extra extra = eCCurrentPromotion.extra;
            if (extra != null) {
                eCPromotion.logid = extra.logid;
            }
            if (eCCurrentPromotion.roomInfo != null) {
                if (eCPromotion.eventParams == null) {
                    eCPromotion.eventParams = new HashMap();
                }
                eCPromotion.eventParams.put("room_type", String.valueOf(eCCurrentPromotion.roomInfo.getRoomType()));
                eCPromotion.eventParams.put("instant_room_type", String.valueOf(eCCurrentPromotion.roomInfo.getInstantRoomType()));
                if (eCCurrentPromotion.roomInfo.getReceiveAddressId() != null) {
                    eCPromotion.eventParams.put("receive_address_id", eCCurrentPromotion.roomInfo.getReceiveAddressId());
                }
                if (eCCurrentPromotion.roomInfo.getAddressType() != null) {
                    eCPromotion.eventParams.put("address_type", eCCurrentPromotion.roomInfo.getAddressType());
                }
                if (eCCurrentPromotion.roomInfo.getAddressStrategy() != null) {
                    eCPromotion.eventParams.put("address_strategy_type", eCCurrentPromotion.roomInfo.getAddressStrategy());
                }
            }
        }
        return eCPromotion;
    }

    public static void LJIILLIIL(Context context, String str) {
        ECToast.INSTANCE.showToast(context, str, Boolean.TRUE);
    }

    public static ECUIPromotion LJ(ECPromotion eCPromotion, long j) {
        return LJFF(eCPromotion, C625110OXa.LIZ(), j, Boolean.TRUE, 0L);
    }

    public static ECUIPromotion LJI(ECPromotion eCPromotion, Boolean bool) {
        return LJFF(eCPromotion, C625110OXa.LIZ(), 0L, bool, 0L);
    }

    public static ECLoadingDialog LJIILL(Context context, String str) {
        if (context == null) {
            return null;
        }
        ECLoadingDialog eCLoadingDialog = new ECLoadingDialog(context);
        eCLoadingDialog.setDialogCancelable(false);
        eCLoadingDialog.setCancelable(false);
        eCLoadingDialog.setCanceledOnTouchOutside(false);
        eCLoadingDialog.setShowCloseBtn(false);
        eCLoadingDialog.setMessage(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog);
        return eCLoadingDialog;
    }

    public static boolean LIZ(ECPromotionCampaign eCPromotionCampaign, long j) {
        if (eCPromotionCampaign != null && !TextUtils.isEmpty(eCPromotionCampaign.promotionId)) {
            if ((eCPromotionCampaign.price > 0 || eCPromotionCampaign.auctionInfo != null) && j > 0) {
                long j2 = eCPromotionCampaign.startTime;
                if (j2 > 0) {
                    long j3 = eCPromotionCampaign.endTime;
                    if (j3 > 0 && j3 > j2 && j3 > j) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJIIL(String str, List list) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECPromotion eCPromotion = (ECPromotion) it.next();
                if (eCPromotion != null) {
                    eCPromotion.logid = str;
                }
            }
        }
    }

    public static void LJIILIIL(String str, List list) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECPromotion eCPromotion = (ECPromotion) it.next();
                if (eCPromotion != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(eCPromotion.detailUrl);
                    sb.append("&");
                    sb.append(str);
                    eCPromotion.detailUrl = StringBuilderCache.release(sb);
                }
            }
        }
    }

    public static void LJIIJ(Context context, String str) {
        if (ECDisplayUtils.LIZJ(context) && str.contains("as_panel")) {
            try {
                Uri uri = Uri.parse(str);
                if (TextUtils.isEmpty(uri.getQueryParameter("as_panel"))) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.appendQueryParameter("as_panel", "0");
                    str = builderBuildUpon.build().toString();
                } else {
                    str = C622130OLo.LJJ(uri).toString();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "reporappar1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            C625110OXa.LIZIZ(context, str);
            return;
        }
        C625110OXa.LIZIZ(context, str);
    }

    public static void LJIIJJI(Context context, String str) throws JSONException {
        String str2;
        HashMap map = new HashMap(C622130OLo.LJIIIIZZ());
        if (!ECDisplayUtils.LIZJ(context)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("screen_type", str2);
        map.put("coupon_type", "");
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("v3_events_additions");
            if (queryParameter == null || queryParameter.isEmpty()) {
                queryParameter = "{}";
            }
            JSONObject jSONObject = new JSONObject(queryParameter);
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            str = C622130OLo.LJIL(uri, "v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "aporrepscjp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        C625110OXa.LIZIZ(context, str);
    }

    public static C0OPN LJII(C0OP6 c0op6, String str, int i) {
        if (c0op6 == null) {
            return null;
        }
        C0OPN c0opn = new C0OPN();
        c0opn.LJFF = c0op6.getPromotionId();
        c0opn.LJIIIIZZ = i;
        c0op6.mo263getPrice();
        c0opn.LJIIIZ = str;
        c0opn.LJIILJJIL = c0op6.getEventItemType();
        c0opn.LJIILLIIL = c0op6.getEventParams();
        c0opn.LJII = c0op6.getProductId();
        c0opn.LJI = c0op6.getShopId();
        c0opn.LJIIZILJ = c0op6.getApplyCoupon();
        c0opn.LJIJI = c0op6.getShowNotice();
        c0opn.LJIJJ = c0op6.getActivity();
        c0opn.LIZ = c0op6.getOriginId();
        c0opn.LIZIZ = c0op6.getOriginType();
        c0op6.getCanAddShopCart();
        c0opn.LIZJ = c0op6.getSingleSku();
        c0op6.isOnSale();
        String trackExtra = c0op6.getTrackExtra();
        Intrinsics.checkNotNullParameter(trackExtra, "<set-?>");
        c0opn.LIZLLL = trackExtra;
        c0opn.LJIJJLI = c0op6.getAskExplainInfo();
        c0opn.LJ = c0op6.getCampaign();
        c0opn.LJIL = c0op6.isMultiGroupBuy();
        return c0opn;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0429 A[Catch: Exception -> 0x0471, TryCatch #5 {Exception -> 0x0471, blocks: (B:132:0x0423, B:134:0x0429, B:135:0x044e, B:137:0x0454, B:138:0x0462, B:140:0x0468), top: B:156:0x0423 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0454 A[Catch: Exception -> 0x0471, TryCatch #5 {Exception -> 0x0471, blocks: (B:132:0x0423, B:134:0x0429, B:135:0x044e, B:137:0x0454, B:138:0x0462, B:140:0x0468), top: B:156:0x0423 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0462 A[Catch: Exception -> 0x0471, TryCatch #5 {Exception -> 0x0471, blocks: (B:132:0x0423, B:134:0x0429, B:135:0x044e, B:137:0x0454, B:138:0x0462, B:140:0x0468), top: B:156:0x0423 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.model.promotion.ECUIPromotion LJFF(com.bytedance.android.ec.model.response.ECPromotion r26, android.content.Context r27, long r28, java.lang.Boolean r30, long r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OP7.LJFF(com.bytedance.android.ec.model.response.ECPromotion, android.content.Context, long, java.lang.Boolean, long):com.bytedance.android.ec.model.promotion.ECUIPromotion");
    }
}
