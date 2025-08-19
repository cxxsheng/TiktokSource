package X;

import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.tracker.LiveSingleAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0OXX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXX implements InterfaceC623520OQx {
    public final String LIZ;
    public BtmModel LIZIZ;
    public final C625320OXv LIZJ;
    public final List<LiveSingleAction> LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public PromotionParams LJI;

    @Override // X.InterfaceC623520OQx
    public final C0OXX LIZ(PromotionParams promotionParams) {
        this.LJI = promotionParams;
        return this;
    }

    @Override // X.InterfaceC623520OQx
    public final C0OXX LIZJ(BtmModel btmModel) {
        this.LIZIZ = btmModel;
        return this;
    }

    public final void LIZLLL(final boolean z) {
        if (this.LJFF) {
            return;
        }
        final ArrayList actionStack = (ArrayList) this.LIZLLL;
        if ((!actionStack.isEmpty()) && actionStack != null) {
            final String pageName = this.LIZ;
            final PromotionParams promotionParams = this.LJI;
            final BtmModel btmModel = this.LIZIZ;
            final String uuid = this.LJ;
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(actionStack, "actionStack");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            if (!actionStack.isEmpty()) {
                try {
                    AsyncTaskKt.asyncEventWithoutLibra("ecom_live_action_quality_track", new Runnable() { // from class: X.1GkE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String roomId;
                            String promotionId;
                            boolean z2;
                            String str;
                            String str2;
                            String actionName;
                            String error;
                            String json;
                            Map<String, Object> info;
                            C0OP6 c0op6;
                            LiveRoomParams liveRoomParams;
                            C622230OLy c622230OLy = new C622230OLy("ecom_live_action_quality_track", BaseParamsKt.orEmpty(promotionParams));
                            c622230OLy.LIZJ("page_name", pageName);
                            c622230OLy.LIZJ("track_type", "click");
                            c622230OLy.LIZJ(UserBox.TYPE, uuid);
                            c622230OLy.LIZJ("module_name", C1220970hlk.LIZ("module_name", actionStack));
                            c622230OLy.LIZJ("click_area", C1220970hlk.LIZ("click_area", actionStack));
                            c622230OLy.LIZJ("button_title", C1220970hlk.LIZ("button_title", actionStack));
                            PromotionParams promotionParams2 = promotionParams;
                            String btm = null;
                            if (promotionParams2 != null && (liveRoomParams = (LiveRoomParams) promotionParams2.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) != null) {
                                roomId = liveRoomParams.getRoomId();
                            } else {
                                roomId = null;
                            }
                            c622230OLy.LIZJ("room_id", roomId);
                            PromotionParams promotionParams3 = promotionParams;
                            if (promotionParams3 != null && (c0op6 = promotionParams3.a) != null) {
                                promotionId = c0op6.getPromotionId();
                            } else {
                                promotionId = null;
                            }
                            c622230OLy.LIZJ("promotion_id", promotionId);
                            c622230OLy.LIZJ("action_names", CollectionsKt___CollectionsKt.joinToString$default(actionStack, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS384S0000000_26.get$arr$(3), 30, null));
                            List<LiveSingleAction> list = actionStack;
                            Gson gson = C19871112iA.LIZ;
                            String json2 = GsonProtectorUtils.toJson(gson, list);
                            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                            c622230OLy.LIZJ("all_actions", json2);
                            LiveSingleAction liveSingleAction = (LiveSingleAction) CollectionsKt___CollectionsKt.lastOrNull((List) actionStack);
                            if (liveSingleAction != null && liveSingleAction.getSuccess()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            String str3 = GeckoXAdapter.INVALID_BUCKET_ID;
                            if (z2) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            c622230OLy.LIZJ("success", str);
                            if (z) {
                                str2 = "2";
                            } else {
                                str2 = ProfileManager.VERSION;
                            }
                            c622230OLy.LIZJ("action_process_end", str2);
                            c622230OLy.LIZJ("schema", C1220970hlk.LIZ("schema", actionStack));
                            c622230OLy.LIZ(actionStack.size(), "action_count");
                            LiveSingleAction liveSingleAction2 = (LiveSingleAction) CollectionsKt___CollectionsKt.lastOrNull((List) actionStack);
                            if (liveSingleAction2 != null) {
                                actionName = liveSingleAction2.getActionName();
                            } else {
                                actionName = null;
                            }
                            c622230OLy.LIZJ("last_action_name", actionName);
                            LiveSingleAction liveSingleAction3 = (LiveSingleAction) CollectionsKt___CollectionsKt.lastOrNull((List) actionStack);
                            if (liveSingleAction3 != null && liveSingleAction3.getSuccess()) {
                                str3 = ProfileManager.VERSION;
                            }
                            c622230OLy.LIZJ("last_action_success", str3);
                            LiveSingleAction liveSingleAction4 = (LiveSingleAction) CollectionsKt___CollectionsKt.lastOrNull((List) actionStack);
                            if (liveSingleAction4 != null) {
                                error = liveSingleAction4.getError();
                            } else {
                                error = null;
                            }
                            c622230OLy.LIZJ("last_action_error", error);
                            LiveSingleAction liveSingleAction5 = (LiveSingleAction) CollectionsKt___CollectionsKt.lastOrNull((List) actionStack);
                            if (liveSingleAction5 != null && (info = liveSingleAction5.getInfo()) != null) {
                                json = GsonProtectorUtils.toJson(gson, info);
                            } else {
                                json = null;
                            }
                            c622230OLy.LIZJ("last_action_info", json);
                            BtmModel btmModel2 = btmModel;
                            if (btmModel2 != null) {
                                btm = btmModel2.getBtm();
                            }
                            c622230OLy.LJII(btm);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.tra8.LiveActionReportUtil", "reportActionStack", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        C625320OXv c625320OXv = this.LIZJ;
        c625320OXv.getClass();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ActionTrack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove tracker ");
        sb.append(this);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C2211351BZy c2211351BZy = c625320OXv.LIZ;
        c2211351BZy.getClass();
        c2211351BZy.LIZ.remove(this);
        this.LJFF = true;
    }

    public C0OXX(String pageName, BtmModel btmModel, C625320OXv trackerCenter) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(trackerCenter, "trackerCenter");
        this.LIZ = pageName;
        this.LIZIZ = btmModel;
        this.LIZJ = trackerCenter;
        this.LIZLLL = new ArrayList();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJ = string;
    }

    @Override // X.InterfaceC623520OQx
    public final C0OXX LIZIZ(String actionName, String str, boolean z, Map map, String str2, String str3) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        if (this.LJFF) {
            return this;
        }
        ((ArrayList) this.LIZLLL).add(new LiveSingleAction(actionName, map, z, str, str2, str3));
        return this;
    }
}
