package Y;

import X.AnonymousClass0528;
import X.C0XNL;
import X.C1511300pK1;
import X.C19FC;
import X.C1GS9;
import X.C1GSS;
import X.C20300514Oq;
import X.C2238841CdD;
import X.C2322351Foc;
import X.C2322381Fof;
import X.C2340401Gcd;
import X.C2340411Gce;
import X.C2340421Gcf;
import X.C2340431Gcg;
import X.C2340461Gcj;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2340771GdE;
import X.C2340781GdF;
import X.C2340891GdQ;
import X.C2340901GdR;
import X.C2341071Gdi;
import X.C2341081Gdj;
import X.C2341111Gdm;
import X.C2341131Gdo;
import X.C2341141Gdp;
import X.C2341151Gdq;
import X.C2341161Gdr;
import X.C2343111Gh0;
import X.C2343121Gh1;
import X.C2343131Gh2;
import X.C406050FpI;
import X.C406060FpJ;
import X.C857530Xdk;
import X.InterfaceC2341191Gdu;
import X.InterfaceC2341261Ge1;
import X.InterfaceC2341271Ge2;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.anchor.LifeAnchorDynamicIconManager;
import com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.view.ButtonBuy;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.business.tab.LuckyDogTabViewLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditIdFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragmentV2;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ACListenerS87S0100000_51 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$1(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        DeclarativeVideoPlayBoxViewBaseImpl.m551initPoster$lambda5$lambda4((DeclarativeVideoPlayBoxViewBaseImpl) aCListenerS87S0100000_51.l0, view);
    }

    public static final void onClick$10(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditIdFragment) aCListenerS87S0100000_51.l0).lambda$onCreateView$0(view);
    }

    public static final void onClick$11(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditIdFragment) aCListenerS87S0100000_51.l0).lambda$onCreateView$1(view);
    }

    public static final void onClick$12(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditSignatureFragment) aCListenerS87S0100000_51.l0).lambda$onCreateView$2(view);
    }

    public static final void onClick$13(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditSignatureFragment) aCListenerS87S0100000_51.l0).lambda$initShareSignatureContainer$3(view);
    }

    public static final void onClick$14(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragment) aCListenerS87S0100000_51.l0).lambda$initProtectClickListener$10(view);
    }

    public static final void onClick$15(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragment) aCListenerS87S0100000_51.l0).lambda$initView$4(view);
    }

    public static final void onClick$16(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragment) aCListenerS87S0100000_51.l0).lambda$initView$5(view);
    }

    public static final void onClick$17(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragment) aCListenerS87S0100000_51.l0).lambda$initProtectedNicknameView$7(view);
    }

    public static final void onClick$18(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragmentV2) aCListenerS87S0100000_51.l0).lambda$initView$4(view);
    }

    public static final void onClick$19(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((ProfileEditNicknameFragmentV2) aCListenerS87S0100000_51.l0).lambda$initView$5(view);
    }

    public static final void onClick$2(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        DeclarativeVideoPlayBoxViewBaseImpl.m552initPoster$lambda7$lambda6((DeclarativeVideoPlayBoxViewBaseImpl) aCListenerS87S0100000_51.l0, view);
    }

    public static final void onClick$5(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ((LuckyDogTabViewLayout) aCListenerS87S0100000_51.l0).lambda$setImageBitmap$0(view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
        }
    }

    public ACListenerS87S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$0(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$20(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$7(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$21(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$8(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$3(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$1(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$4(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$2(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$6(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$3(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$7(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$4(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$8(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$5(aCListenerS87S0100000_51, view);
        }
    }

    public static final void onClick$9(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS87S0100000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS87S0100000_51.class.getName());
            LIZ$6(aCListenerS87S0100000_51, view);
        }
    }

    public static void LIZ$1(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ILiveEnterRoomScene scene;
        ILiveRoomService iLiveRoomServiceRoomService;
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge;
        ILivePreviewBusinessSession session;
        LiveLocalLifeIconButton liveLocalLifeIconButton = (LiveLocalLifeIconButton) aCListenerS87S0100000_51.l0;
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge2 = liveLocalLifeIconButton.j;
        String simpleName = null;
        if (iLivePreviewBusinessBridge2 != null && (session = iLivePreviewBusinessBridge2.getSession()) != null) {
            scene = session.getScene();
        } else {
            scene = null;
        }
        if (Intrinsics.areEqual(scene, ILiveEnterRoomScene.PreviewToolbar.INSTANCE)) {
            HashMap map = new HashMap();
            map.put("module_name", "local_service");
            ILivePreviewBusinessBridge iLivePreviewBusinessBridge3 = liveLocalLifeIconButton.j;
            if (iLivePreviewBusinessBridge3 != null) {
                iLivePreviewBusinessBridge3.sendLogger("livesdk_preview_guide_click", map);
            }
            HashMap map2 = new HashMap();
            map2.put("icon_type", "house");
            map2.put("event_page", "live_window_interact_area");
            ILivePreviewBusinessBridge iLivePreviewBusinessBridge4 = liveLocalLifeIconButton.j;
            if (iLivePreviewBusinessBridge4 != null) {
                iLivePreviewBusinessBridge4.sendLogger("livesdk_toolbar_icon_click", map2);
            }
            C2340771GdE c2340771GdE = liveLocalLifeIconButton.k;
            if (c2340771GdE != null && (iLivePreviewBusinessBridge = liveLocalLifeIconButton.j) != null) {
                iLivePreviewBusinessBridge.enterRoom(c2340771GdE);
            }
        } else {
            if (Intrinsics.areEqual(C2340481Gcl.LIZLLL(liveLocalLifeIconButton.c).getAnchorId(), HostServiceUtilsKt.LJI().getUid())) {
                liveLocalLifeIconButton.l.LIZ("anchor_secondary_device_manual");
            } else {
                liveLocalLifeIconButton.l.LIZLLL(((C2341111Gdm) liveLocalLifeIconButton.n.getValue()).LJ, false, null, null, null);
            }
            HashMap<String, String> map3 = new HashMap<>();
            map3.put("btn_type", "house");
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
                iLiveRoomServiceRoomService.sendLiveLogger("livesdk_toolbar_icon_click", map3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.an.LiveLocalLifeIconButton$delegate$2$2$1", "com_bytedance_locallife_live_anchor_LiveLocalLifeIconButton$delegate$2$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:3:0x000d, B:5:0x0013, B:7:0x001d, B:8:0x0021, B:18:0x004c, B:23:0x0062, B:24:0x0080, B:10:0x0027, B:12:0x002d, B:14:0x0037, B:15:0x003b, B:17:0x0041), top: B:41:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:3:0x000d, B:5:0x0013, B:7:0x001d, B:8:0x0021, B:18:0x004c, B:23:0x0062, B:24:0x0080, B:10:0x0027, B:12:0x002d, B:14:0x0037, B:15:0x003b, B:17:0x0041), top: B:41:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS87S0100000_51 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS87S0100000_51.LIZ$7(Y.ACListenerS87S0100000_51, android.view.View):void");
    }

    public static void LIZ$0(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        DisplayControl displayControl;
        String cardId;
        LiveLocalLifeCardData card_data;
        String grouponId;
        String clickBuyTips;
        String strLIZIZ;
        LiveLocalLifeCardData card_data2;
        DisplayControl displayControl2;
        LiveLocalLifeCardData card_data3;
        DisplayControl displayControl3;
        LiveLocalLifeCardData card_data4;
        DisplayControl displayControl4;
        LiveLocalLifeCardData card_data5;
        aCListenerS87S0100000_51.getClass();
        String simpleName = null;
        if (!AnonymousClass0528.LIZ(view)) {
            ButtonBuy buttonBuy = (ButtonBuy) aCListenerS87S0100000_51.l0;
            if (buttonBuy.f) {
                str = "applicable_stores";
            } else {
                str = "shelf";
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = buttonBuy.j;
            if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
                str2 = "";
            }
            Context context = buttonBuy.getContext();
            ButtonBuy buttonBuy2 = (ButtonBuy) aCListenerS87S0100000_51.l0;
            LiveGoodsShelvesCard liveGoodsShelvesCard = buttonBuy2.b;
            String str5 = buttonBuy2.c;
            boolean zLJIJ = C2343111Gh0.LJIJ(buttonBuy2.a);
            Boolean boolValueOf = Boolean.valueOf(((ButtonBuy) aCListenerS87S0100000_51.l0).g);
            Integer numValueOf = Integer.valueOf(((ButtonBuy) aCListenerS87S0100000_51.l0).h);
            ButtonBuy buttonBuy3 = (ButtonBuy) aCListenerS87S0100000_51.l0;
            C1GSS c1gss = buttonBuy3.i;
            if (c1gss != null) {
                str3 = c1gss.LIZ;
                str4 = c1gss.LIZLLL;
            } else {
                str3 = null;
                str4 = null;
            }
            LiveGoodShelvesShowAndClickTrackerKt.sendCardClickLog(str2, context, liveGoodsShelvesCard, str5, "button", zLJIJ, str, boolValueOf, numValueOf, str3, str4, C2343111Gh0.LJIIZILJ(buttonBuy3.b, buttonBuy3.h));
            LiveGoodsShelvesCard liveGoodsShelvesCard2 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard2 != null && (card_data5 = liveGoodsShelvesCard2.getCard_data()) != null) {
                displayControl = card_data5.getDisplayControl();
            } else {
                displayControl = null;
            }
            if (displayControl != null) {
                LiveGoodsShelvesCard liveGoodsShelvesCard3 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
                if (liveGoodsShelvesCard3 != null && (card_data4 = liveGoodsShelvesCard3.getCard_data()) != null && (displayControl4 = card_data4.getDisplayControl()) != null && Intrinsics.areEqual(displayControl4.isSupportBuy(), Boolean.TRUE)) {
                    ((ButtonBuy) aCListenerS87S0100000_51.l0).LJJI();
                } else {
                    LiveGoodsShelvesCard liveGoodsShelvesCard4 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
                    if (liveGoodsShelvesCard4 != null && (card_data3 = liveGoodsShelvesCard4.getCard_data()) != null && (displayControl3 = card_data3.getDisplayControl()) != null) {
                        clickBuyTips = displayControl3.getClickBuyTips();
                    } else {
                        clickBuyTips = null;
                    }
                    if (!TextUtils.isEmpty(clickBuyTips)) {
                        LiveGoodsShelvesCard liveGoodsShelvesCard5 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
                        if (liveGoodsShelvesCard5 == null || (card_data2 = liveGoodsShelvesCard5.getCard_data()) == null || (displayControl2 = card_data2.getDisplayControl()) == null || (strLIZIZ = displayControl2.getClickBuyTips()) == null) {
                            strLIZIZ = "";
                        }
                    } else {
                        strLIZIZ = C2340471Gck.LIZIZ(R.string.__res_0x7f115271);
                    }
                    Lazy lazy = ToastUtils.LIZ;
                    Context context2 = ((ButtonBuy) aCListenerS87S0100000_51.l0).getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    ToastUtils.LIZ(context2, strLIZIZ, 0);
                }
            } else if (!C2343111Gh0.LJIJJLI(((ButtonBuy) aCListenerS87S0100000_51.l0).a)) {
                Lazy lazy2 = ToastUtils.LIZ;
                Context context3 = ((ButtonBuy) aCListenerS87S0100000_51.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                ToastUtils.LIZ(context3, C2340471Gck.LIZIZ(R.string.__res_0x7f115271), 0);
            } else {
                ButtonBuy buttonBuy4 = (ButtonBuy) aCListenerS87S0100000_51.l0;
                if (buttonBuy4.d) {
                    Lazy lazy3 = ToastUtils.LIZ;
                    Context context4 = buttonBuy4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "context");
                    ToastUtils.LIZ(context4, C2340471Gck.LIZIZ(R.string.__res_0x7f115272), 0);
                } else {
                    buttonBuy4.LJJI();
                }
            }
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            InterfaceC2341191Gdu interfaceC2341191GduLJI = LiveLifeSaaSUtil.LJI();
            JSONObject jSONObject = new JSONObject();
            LiveGoodsShelvesCard liveGoodsShelvesCard6 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard6 != null && (card_data = liveGoodsShelvesCard6.getCard_data()) != null && (grouponId = card_data.getGrouponId()) != null) {
                jSONObject.put("groupon_id", grouponId);
            }
            interfaceC2341191GduLJI.LIZJ("live_shelf_groupon_click", "landing_page", jSONObject);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LiveGoodsShelvesCard liveGoodsShelvesCard7 = ((ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard7 == null || (cardId = liveGoodsShelvesCard7.getCardId()) == null) {
                cardId = "";
            }
            linkedHashMap.put("card_id", cardId);
            C2322351Foc.LIZ("shelf_button_click", linkedHashMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.v.ButtonBuy$2", "com_bytedance_locallife_live_goodsshelves_view_ButtonBuy$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: Exception -> 0x00b2, TryCatch #1 {Exception -> 0x00b2, blocks: (B:3:0x0018, B:5:0x0022, B:7:0x0026, B:8:0x0028, B:10:0x0030, B:12:0x0034, B:15:0x003c, B:17:0x0048, B:19:0x004e, B:21:0x0054, B:22:0x0056, B:35:0x007d, B:37:0x0087, B:39:0x008b, B:41:0x008f, B:45:0x009d, B:47:0x00a1, B:49:0x00a5, B:24:0x005c, B:26:0x0062, B:28:0x0068, B:29:0x006a, B:31:0x0070, B:33:0x0076, B:34:0x007a), top: B:63:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[Catch: Exception -> 0x00b2, TryCatch #1 {Exception -> 0x00b2, blocks: (B:3:0x0018, B:5:0x0022, B:7:0x0026, B:8:0x0028, B:10:0x0030, B:12:0x0034, B:15:0x003c, B:17:0x0048, B:19:0x004e, B:21:0x0054, B:22:0x0056, B:35:0x007d, B:37:0x0087, B:39:0x008b, B:41:0x008f, B:45:0x009d, B:47:0x00a1, B:49:0x00a5, B:24:0x005c, B:26:0x0062, B:28:0x0068, B:29:0x006a, B:31:0x0070, B:33:0x0076, B:34:0x007a), top: B:63:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS87S0100000_51 r8, final android.view.View r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS87S0100000_51.LIZ$3(Y.ACListenerS87S0100000_51, android.view.View):void");
    }

    public static void LIZ$5(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        ILiveEnterRoomScene scene;
        ILiveRoomService iLiveRoomServiceRoomService;
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge;
        ILivePreviewBusinessSession session;
        com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton liveLocalLifeIconButton = (com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton) aCListenerS87S0100000_51.l0;
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge2 = liveLocalLifeIconButton.j;
        String simpleName = null;
        if (iLivePreviewBusinessBridge2 != null && (session = iLivePreviewBusinessBridge2.getSession()) != null) {
            scene = session.getScene();
        } else {
            scene = null;
        }
        if (Intrinsics.areEqual(scene, ILiveEnterRoomScene.PreviewToolbar.INSTANCE)) {
            HashMap map = new HashMap();
            map.put("module_name", "local_service");
            ILivePreviewBusinessBridge iLivePreviewBusinessBridge3 = liveLocalLifeIconButton.j;
            if (iLivePreviewBusinessBridge3 != null) {
                iLivePreviewBusinessBridge3.sendLogger("livesdk_preview_guide_click", map);
            }
            HashMap map2 = new HashMap();
            map2.put("icon_type", "house");
            map2.put("event_page", "live_window_interact_area");
            ILivePreviewBusinessBridge iLivePreviewBusinessBridge4 = liveLocalLifeIconButton.j;
            if (iLivePreviewBusinessBridge4 != null) {
                iLivePreviewBusinessBridge4.sendLogger("livesdk_toolbar_icon_click", map2);
            }
            C2340781GdF c2340781GdF = liveLocalLifeIconButton.k;
            if (c2340781GdF != null && (iLivePreviewBusinessBridge = liveLocalLifeIconButton.j) != null) {
                iLivePreviewBusinessBridge.enterRoom(c2340781GdF);
            }
        } else {
            if (Intrinsics.areEqual(LiveLocalLifeUtil.LJFF(liveLocalLifeIconButton.c).getAnchorId(), AccountService.LIZLLL().userService().getCurUserId())) {
                liveLocalLifeIconButton.l.LIZ("anchor_secondary_device_manual");
            } else {
                liveLocalLifeIconButton.l.LIZLLL(((LiveLocalLifeAnchorViewWebpDelegate) liveLocalLifeIconButton.n.getValue()).LJ, false, null, null, null);
            }
            HashMap<String, String> map3 = new HashMap<>();
            map3.put("btn_type", "house");
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
                iLiveRoomServiceRoomService.sendLiveLogger("livesdk_toolbar_icon_click", map3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.an.LiveLocalLifeIconButton$delegate$2$2$1", "com_ss_android_ugc_aweme_live_anchor_LiveLocalLifeIconButton$delegate$2$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl displayControl;
        String cardId;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data;
        String grouponId;
        String clickBuyTips;
        String strLIZIZ;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data2;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl displayControl2;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data3;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl displayControl3;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data4;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl displayControl4;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData card_data5;
        aCListenerS87S0100000_51.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy buttonBuy = (com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0;
            if (buttonBuy.f) {
                str = "applicable_stores";
            } else {
                str = "shelf";
            }
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = buttonBuy.j;
            if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
                str2 = "";
            }
            Context context = buttonBuy.getContext();
            com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy buttonBuy2 = (com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0;
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard = buttonBuy2.b;
            String str5 = buttonBuy2.c;
            boolean zLJIJ = C2343121Gh1.LJIJ(buttonBuy2.a);
            Boolean boolValueOf = Boolean.valueOf(((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).g);
            Integer numValueOf = Integer.valueOf(((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).h);
            com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy buttonBuy3 = (com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0;
            C1GS9 c1gs9 = buttonBuy3.i;
            if (c1gs9 != null) {
                str3 = c1gs9.LIZ;
                str4 = c1gs9.LIZLLL;
            } else {
                str3 = null;
                str4 = null;
            }
            C2343131Gh2.LJIIJJI(str2, context, liveGoodsShelvesCard, str5, "button", zLJIJ, str, boolValueOf, numValueOf, str3, str4, C2343121Gh1.LJIIZILJ(buttonBuy3.b, buttonBuy3.h));
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard2 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard2 != null && (card_data5 = liveGoodsShelvesCard2.getCard_data()) != null) {
                displayControl = card_data5.getDisplayControl();
            } else {
                displayControl = null;
            }
            if (displayControl != null) {
                com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard3 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
                if (liveGoodsShelvesCard3 != null && (card_data4 = liveGoodsShelvesCard3.getCard_data()) != null && (displayControl4 = card_data4.getDisplayControl()) != null && Intrinsics.areEqual(displayControl4.isSupportBuy(), Boolean.TRUE)) {
                    ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).LJJI();
                } else {
                    com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard4 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
                    if (liveGoodsShelvesCard4 != null && (card_data3 = liveGoodsShelvesCard4.getCard_data()) != null && (displayControl3 = card_data3.getDisplayControl()) != null) {
                        clickBuyTips = displayControl3.getClickBuyTips();
                    } else {
                        clickBuyTips = null;
                    }
                    if (!TextUtils.isEmpty(clickBuyTips)) {
                        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard5 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
                        if (liveGoodsShelvesCard5 == null || (card_data2 = liveGoodsShelvesCard5.getCard_data()) == null || (displayControl2 = card_data2.getDisplayControl()) == null || (strLIZIZ = displayControl2.getClickBuyTips()) == null) {
                            strLIZIZ = "";
                        }
                    } else {
                        strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115271);
                    }
                    com.bytedance.bdp.bdpbase.util.ToastUtils toastUtils = com.bytedance.bdp.bdpbase.util.ToastUtils.INSTANCE;
                    Context context2 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    toastUtils.showToast(context2, strLIZIZ, 0);
                }
            } else if (!C2343121Gh1.LJIJJLI(((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).a)) {
                com.bytedance.bdp.bdpbase.util.ToastUtils toastUtils2 = com.bytedance.bdp.bdpbase.util.ToastUtils.INSTANCE;
                Context context3 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                toastUtils2.showToast(context3, C2340461Gcj.LIZIZ(R.string.__res_0x7f115271), 0);
            } else {
                com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy buttonBuy4 = (com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0;
                if (buttonBuy4.d) {
                    com.bytedance.bdp.bdpbase.util.ToastUtils toastUtils3 = com.bytedance.bdp.bdpbase.util.ToastUtils.INSTANCE;
                    Context context4 = buttonBuy4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    toastUtils3.showToast(context4, C2340461Gcj.LIZIZ(R.string.__res_0x7f115272), 0);
                } else {
                    buttonBuy4.LJJI();
                }
            }
            LiveLocalLifeUtil.LJ();
            C19FC c19fc = C19FC.LIZ;
            JSONObject jSONObject = new JSONObject();
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard6 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard6 != null && (card_data = liveGoodsShelvesCard6.getCard_data()) != null && (grouponId = card_data.getGrouponId()) != null) {
                jSONObject.put("groupon_id", grouponId);
            }
            c19fc.LIZJ("live_shelf_groupon_click", "landing_page", jSONObject);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard7 = ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aCListenerS87S0100000_51.l0).b;
            if (liveGoodsShelvesCard7 == null || (cardId = liveGoodsShelvesCard7.getCardId()) == null) {
                cardId = "";
            }
            linkedHashMap.put("card_id", cardId);
            C2322381Fof.LIZ("shelf_button_click", linkedHashMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.ButtonBuy$2", "com_ss_android_ugc_aweme_live_goodsshelves_view_ButtonBuy$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        LifeAnchorDynamicIconManager lifeAnchorDynamicIconManager;
        C406050FpI c406050FpI;
        Map<String, C2341071Gdi> map;
        C2341071Gdi c2341071Gdi;
        C2341151Gdq c2341151GdqLIZJ;
        C2340891GdQ c2340891GdQKl1;
        Object obj;
        String strLJIIIZ;
        InterfaceC2341261Ge1 interfaceC2341261Ge1;
        aCListenerS87S0100000_51.getClass();
        String simpleName = null;
        if (!AnonymousClass0528.LIZ(view)) {
            Iterator it = ((ArrayList) ((C2341111Gdm) aCListenerS87S0100000_51.l0).LJI).iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            LiveLifeSaaSUtil.LJI().LIZLLL("live_life_icon_click", true, ((C2341111Gdm) aCListenerS87S0100000_51.l0).LIZIZ);
            Context context = view.getContext();
            if ((context instanceof FragmentActivity) && context != null) {
                String uniqueKey = ((C2341111Gdm) aCListenerS87S0100000_51.l0).LIZJ;
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                C2340421Gcf.LIZ("live_life_icon_click", uniqueKey, true);
            }
            HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_icon_click");
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((C2341111Gdm) aCListenerS87S0100000_51.l0).LIZJ);
            if (liveLocalLifeViewModelLIZ != null && (c2340891GdQKl1 = liveLocalLifeViewModelLIZ.kl1()) != null && !c2340891GdQKl1.LJII) {
                long j = 0;
                if (c2340891GdQKl1.LIZIZ > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c2340891GdQKl1.LIZIZ;
                    if (jElapsedRealtime > 0) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("duration", String.valueOf(jElapsedRealtime));
                        Boolean bool = c2340891GdQKl1.LIZJ;
                        Boolean bool2 = Boolean.TRUE;
                        String str = "0";
                        if (!Intrinsics.areEqual(bool, bool2)) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("has_trigger_preload", obj);
                        if (Intrinsics.areEqual(c2340891GdQKl1.LIZJ, bool2)) {
                            long j2 = c2340891GdQKl1.LIZLLL - c2340891GdQKl1.LIZIZ;
                            if (j2 >= 0) {
                                j = j2;
                            }
                            linkedHashMap.put("data_preload_duration", String.valueOf(j));
                            Long l = c2340891GdQKl1.LJ;
                            if (l != null) {
                                linkedHashMap.put("data_preload_delay", String.valueOf(l.longValue()));
                            }
                            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(c2340891GdQKl1.LIZ);
                            if (liveLocalLifeViewModelLIZ2 != null && (interfaceC2341261Ge1 = liveLocalLifeViewModelLIZ2.s) != null) {
                                strLJIIIZ = interfaceC2341261Ge1.LJIIIZ(ShelfDefaultTabManager.LIZIZ());
                            } else {
                                strLJIIIZ = null;
                            }
                            linkedHashMap.put("data_cache_type", strLJIIIZ);
                        } else {
                            linkedHashMap.put("cannot_trigger_preload_reason", String.valueOf(c2340891GdQKl1.LJFF));
                        }
                        if (Intrinsics.areEqual(c2340891GdQKl1.LJI, bool2)) {
                            str = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_need_show_card", str);
                        C2340411Gce.LIZ("live_life_icon_click_performance", linkedHashMap, false);
                        c2340891GdQKl1.LJII = true;
                    }
                }
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(((C2341111Gdm) aCListenerS87S0100000_51.l0).LIZJ);
            if (liveLocalLifeViewModelLIZ3 != null && (lifeAnchorDynamicIconManager = (LifeAnchorDynamicIconManager) liveLocalLifeViewModelLIZ3.F.getValue()) != null) {
                String str2 = lifeAnchorDynamicIconManager.LIZJ;
                if (str2 != null && (c406050FpI = lifeAnchorDynamicIconManager.LIZIZ) != null && (map = c406050FpI.LIZ) != null && (c2341071Gdi = map.get(str2)) != null) {
                    List<C2341131Gdo> list = lifeAnchorDynamicIconManager.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        linkedHashMap2.put(((C2341131Gdo) next).LIZ(), next);
                    }
                    C2341131Gdo c2341131Gdo = (C2341131Gdo) linkedHashMap2.get(str2);
                    if (c2341131Gdo != null && (c2341151GdqLIZJ = c2341131Gdo.LIZJ()) != null && c2341151GdqLIZJ.LIZ() == 1) {
                        c2341071Gdi.LJ(lifeAnchorDynamicIconManager.LIZ(c2341151GdqLIZJ));
                        if (c2341071Gdi.LIZ() > c2341071Gdi.LIZIZ()) {
                            c2341071Gdi.LJFF(c2341071Gdi.LIZ());
                        }
                        if (c2341071Gdi.LIZJ() >= c2341071Gdi.LIZLLL()) {
                            c2341071Gdi.LJII(c2341071Gdi.LIZJ());
                        }
                        lifeAnchorDynamicIconManager.LIZJ = null;
                    }
                }
                LifeAnchorDynamicIconManager.LIZIZ(lifeAnchorDynamicIconManager.LIZIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.an.LiveLocalLifeAnchorViewWebpDelegate$1", "com_bytedance_locallife_live_anchor_LiveLocalLifeAnchorViewWebpDelegate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS87S0100000_51 aCListenerS87S0100000_51, View view) {
        com.ss.android.ugc.aweme.live.anchor.LifeAnchorDynamicIconManager lifeAnchorDynamicIconManager;
        C406060FpJ c406060FpJ;
        Map<String, C2341081Gdj> map;
        C2341081Gdj c2341081Gdj;
        C2341161Gdr c2341161GdrLIZJ;
        C2340901GdR c2340901GdRKl1;
        Object obj;
        String strLJIIIIZZ;
        InterfaceC2341271Ge2 interfaceC2341271Ge2;
        aCListenerS87S0100000_51.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Iterator it = ((ArrayList) ((LiveLocalLifeAnchorViewWebpDelegate) aCListenerS87S0100000_51.l0).LJI).iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            LiveLocalLifeUtil.LJ();
            C19FC.LIZ.LIZ("live_life_icon_click", true, ((LiveLocalLifeAnchorViewWebpDelegate) aCListenerS87S0100000_51.l0).LIZIZ);
            Context context = view.getContext();
            if ((context instanceof FragmentActivity) && context != null) {
                String uniqueKey = ((LiveLocalLifeAnchorViewWebpDelegate) aCListenerS87S0100000_51.l0).LIZJ;
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                C2340431Gcg.LIZ("live_life_icon_click", uniqueKey, true);
            }
            C2238841CdD.LIZ(new C20300514Oq("live_life_icon_click"));
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((LiveLocalLifeAnchorViewWebpDelegate) aCListenerS87S0100000_51.l0).LIZJ);
            if (liveLocalLifeViewModelLIZ != null && (c2340901GdRKl1 = liveLocalLifeViewModelLIZ.kl1()) != null && !c2340901GdRKl1.LJII) {
                long j = 0;
                if (c2340901GdRKl1.LIZIZ > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c2340901GdRKl1.LIZIZ;
                    if (jElapsedRealtime > 0) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("duration", String.valueOf(jElapsedRealtime));
                        Boolean bool = c2340901GdRKl1.LIZJ;
                        Boolean bool2 = Boolean.TRUE;
                        String str = "0";
                        if (!Intrinsics.areEqual(bool, bool2)) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("has_trigger_preload", obj);
                        if (Intrinsics.areEqual(c2340901GdRKl1.LIZJ, bool2)) {
                            long j2 = c2340901GdRKl1.LIZLLL - c2340901GdRKl1.LIZIZ;
                            if (j2 >= 0) {
                                j = j2;
                            }
                            linkedHashMap.put("data_preload_duration", String.valueOf(j));
                            Long l = c2340901GdRKl1.LJ;
                            if (l != null) {
                                linkedHashMap.put("data_preload_delay", String.valueOf(l.longValue()));
                            }
                            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(c2340901GdRKl1.LIZ);
                            if (liveLocalLifeViewModelLIZ2 != null && (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ2.s) != null) {
                                strLJIIIIZZ = interfaceC2341271Ge2.LJIIIIZZ();
                            } else {
                                strLJIIIIZZ = null;
                            }
                            linkedHashMap.put("data_cache_type", strLJIIIIZZ);
                        } else {
                            linkedHashMap.put("cannot_trigger_preload_reason", String.valueOf(c2340901GdRKl1.LJFF));
                        }
                        if (Intrinsics.areEqual(c2340901GdRKl1.LJI, bool2)) {
                            str = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_need_show_card", str);
                        C2340401Gcd.LIZ("live_life_icon_click_performance", linkedHashMap, false);
                        c2340901GdRKl1.LJII = true;
                    }
                }
            }
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(((LiveLocalLifeAnchorViewWebpDelegate) aCListenerS87S0100000_51.l0).LIZJ);
            if (liveLocalLifeViewModelLIZ3 != null && (lifeAnchorDynamicIconManager = (com.ss.android.ugc.aweme.live.anchor.LifeAnchorDynamicIconManager) liveLocalLifeViewModelLIZ3.F.getValue()) != null) {
                String str2 = lifeAnchorDynamicIconManager.LIZLLL;
                if (str2 != null && (c406060FpJ = lifeAnchorDynamicIconManager.LIZJ) != null && (map = c406060FpJ.LIZ) != null && (c2341081Gdj = map.get(str2)) != null) {
                    List<C2341141Gdp> list = lifeAnchorDynamicIconManager.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        linkedHashMap2.put(((C2341141Gdp) next).LIZ(), next);
                    }
                    C2341141Gdp c2341141Gdp = (C2341141Gdp) linkedHashMap2.get(str2);
                    if (c2341141Gdp != null && (c2341161GdrLIZJ = c2341141Gdp.LIZJ()) != null && c2341161GdrLIZJ.LIZ() == 1) {
                        c2341081Gdj.LJ(lifeAnchorDynamicIconManager.LIZ(c2341161GdrLIZJ));
                        if (c2341081Gdj.LIZ() > c2341081Gdj.LIZIZ()) {
                            c2341081Gdj.LJFF(c2341081Gdj.LIZ());
                        }
                        if (c2341081Gdj.LIZJ() >= c2341081Gdj.LIZLLL()) {
                            c2341081Gdj.LJII(c2341081Gdj.LIZJ());
                        }
                        lifeAnchorDynamicIconManager.LIZLLL = null;
                    }
                }
                lifeAnchorDynamicIconManager.LIZIZ(lifeAnchorDynamicIconManager.LIZJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS87S0100000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.an.LiveLocalLifeAnchorViewWebpDelegate$1", "com_ss_android_ugc_aweme_live_anchor_LiveLocalLifeAnchorViewWebpDelegate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS87S0100000_51 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS87S0100000_51.LIZ$8(Y.ACListenerS87S0100000_51, android.view.View):void");
    }
}
