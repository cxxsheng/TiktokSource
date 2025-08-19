package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.ImChannelWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.channel.LiveSaveSubscribeImageChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.OpenInBrowserAction;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.MobEventMap;
import com.ss.android.ugc.aweme.share.SaveActionChannel;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.15oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20676915oq {
    public static final C20676915oq LIZ = new C20676915oq();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("copylink", "qrcode", "browser", "refresh");
    public static String LIZJ = "cancel";
    public static final HashMap<String, List<String>> LIZLLL = new HashMap<>();
    public static String LJ;
    public static Map<String, String> LJFF;
    public static InterfaceC1440310nTW LJI;
    public static boolean LJII;
    public static C20677115os LJIIIIZZ;

    public final void LJ() {
        EventBus.getDefault().unregister(this);
        LJI = null;
        LJIIIIZZ = null;
        LJII = false;
        LJFF = null;
        LJ = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCheckBoxStatusEvent(C20607215db checkStatusEvent) {
        Intrinsics.checkNotNullParameter(checkStatusEvent, "checkStatusEvent");
        LIZLLL.put("token_alert_checked", CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(checkStatusEvent.LIZ)));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommandPanelDismiss(C20658115lo event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            HashMap<String, List<String>> map = LIZLLL;
            List<String> list = map.get("code");
            if (list == null || (str = list.get(0)) == null || Integer.parseInt(str) != 1) {
                map.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
            }
            InterfaceC1440310nTW interfaceC1440310nTW = LJI;
            if (interfaceC1440310nTW != null) {
                interfaceC1440310nTW.LIZIZ(LIZJ, MiPushCommandMessage.KEY_COMMAND, map);
            }
            LJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onQrCodePanelEvent(C0CVS qrCodePanelEvent) {
        String str;
        Intrinsics.checkNotNullParameter(qrCodePanelEvent, "qrCodePanelEvent");
        String str2 = qrCodePanelEvent.LIZ;
        HashMap map = new HashMap();
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            if (str2 == null) {
                str = "cancel";
            } else {
                str = str2;
            }
            map.put("qrcode_alert_platform", CollectionsKt__CollectionsJVMKt.listOf(str));
        } else {
            map.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
        }
        InterfaceC1440310nTW interfaceC1440310nTW = LJI;
        if (interfaceC1440310nTW != null) {
            interfaceC1440310nTW.LIZIZ("qr_code", "qr_code", map);
        }
        if (str2 == null) {
            str2 = "cancel";
        }
        LIZ(null, str2, LJ, LJFF, true);
        LJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessage(ShareCompleteEvent shareEvent) {
        Intrinsics.checkNotNullParameter(shareEvent, "shareEvent");
        if (LJII && Intrinsics.areEqual(shareEvent.itemType, "web")) {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            List<IMContact> list = shareEvent.contactList;
            if (list != null) {
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMUser) {
                        String uid = ((IMUser) iMContact).getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        arrayList.add(uid);
                    } else if (iMContact instanceof IMConversation) {
                        arrayList2.add(((IMConversation) iMContact).getConversationId());
                    }
                }
            }
            map.put("to_user_ids", arrayList);
            map.put("conversation_ids", arrayList2);
            String string = shareEvent.sharePackage.getExtras().getString("im_checked");
            if (string != null) {
                map.put("im_checked", CollectionsKt__CollectionsJVMKt.listOf(string));
            }
            String string2 = shareEvent.sharePackage.getExtras().getString("token_alert_checked");
            if (string2 != null) {
                map.put("token_alert_checked", CollectionsKt__CollectionsJVMKt.listOf(string2));
            }
            InterfaceC1440310nTW interfaceC1440310nTW = LJI;
            if (interfaceC1440310nTW != null) {
                interfaceC1440310nTW.LIZIZ("chat_merge", "link", map);
            }
            LJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [X.15os, androidx.lifecycle.LifecycleObserver] */
    @JvmStatic
    public static final void LIZJ(final Activity activity, final LiveWebShareParams params, final C14NT callback) {
        Set<String> setEmptySet;
        boolean zIsLiveShareWithImExtra;
        int iIntValue;
        CommandShareParams commandShareParams;
        MobEventMap mobEventMap;
        String ugChannelClick;
        List<String> listLJJIIZ;
        int i;
        boolean zAreEqual;
        String sharePanelShow;
        JSONObject jSONObject;
        Boolean boolValueOf;
        String strLIZIZ;
        C1846580y2n c1846580y2nLIZIZ;
        C1846580y2n c1846580y2nLIZIZ2;
        ArrayList<String> arrayList;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20676915oq c20676915oq = LIZ;
        c20676915oq.getClass();
        LJII = params.LJJJ();
        EventBus.getDefault().unregister(c20676915oq);
        if ((callback instanceof InterfaceC1440310nTW) && (activity instanceof FragmentActivity) && params.LJJJ()) {
            LJI = (InterfaceC1440310nTW) callback;
            new WeakReference(activity);
            EventBus.getDefault().register(c20676915oq);
            C20677115os c20677115os = LJIIIIZZ;
            if (c20677115os != null) {
                ((ComponentActivity) activity).getLifecycle().removeObserver(c20677115os);
            }
            ?? r1 = new LifecycleEventObserver() { // from class: X.15os
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        ((ComponentActivity) activity).getLifecycle().removeObserver(this);
                        C20676915oq.LIZ.LJ();
                    }
                }
            };
            LJIIIIZZ = r1;
            ((ComponentActivity) activity).getLifecycle().addObserver(r1);
        }
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        List<String> listLJJIIJZLJL = params.LJJIIJZLJL();
        if (listLJJIIJZLJL == null || (setEmptySet = CollectionsKt___CollectionsKt.toHashSet(listLJJIIJZLJL)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        builder.banChannels(setEmptySet);
        if (params.LJIIIIZZ() > 0) {
            builder.supportIm(false);
        }
        String strLJJIJIIJIL = params.LJJIJIIJIL();
        if (strLJJIJIIJIL == null) {
            strLJJIJIIJIL = "";
        }
        String strLJFF = params.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        String strLJIILJJIL = params.LJIILJJIL();
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        String strLJJIL = params.LJJIL();
        if (strLJJIL == null) {
            strLJJIL = "";
        }
        String strLJJJI = params.LJJJI();
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        String strLJJJIL = params.LJJJIL();
        if (strLJJJIL == null) {
            strLJJJIL = "";
        }
        WebShareInfo webShareInfo = new WebShareInfo(strLJJIJIIJIL, strLJFF, strLJIILJJIL, strLJJIL, strLJJJI, strLJJJIL, params.LJJIJIIJI(), "");
        FrescoHelper.LJIJJ(webShareInfo.getImage(), null);
        final WebSharePackage webInfo = WebSharePackage.Companion.parseWebInfo(activity, webShareInfo, params.LJIILL());
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            zIsLiveShareWithImExtra = iLiveOuterServiceLLLLLLIL.isLiveShareWithImExtra();
        } else {
            zIsLiveShareWithImExtra = false;
        }
        Bundle extras = webInfo.getExtras();
        extras.putString("item_id", params.LJIILLIIL());
        extras.putString("uri", "aweme://webcast_webview/?url=");
        String strLJIIJJI = params.LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        extras.putString("hint", strLJIIJJI);
        String strLJJIJLIJ = params.LJJIJLIJ();
        if (strLJJIJLIJ == null) {
            strLJJIJLIJ = "";
        }
        extras.putString("uiExtra", strLJJIJLIJ);
        String strLJIILIIL = params.LJIILIIL();
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        extras.putString("im_image_path", strLJIILIIL);
        extras.putBoolean("key_no_read_external_storage", Intrinsics.areEqual(params.LJJIIZI(), Boolean.TRUE));
        String strLJJIJ = params.LJJIJ();
        if (strLJJIJ == null) {
            strLJJIJ = "";
        }
        extras.putString("key_share_take_blessing_video", strLJJIJ);
        try {
            if (params.LJJJ() && params.LJIIL() != null) {
                if (zIsLiveShareWithImExtra) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GsonHelper.get().toJson(params.LJIIL());
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    Map<String, Object> mapLJIIL = params.LJIIL();
                    if (mapLJIIL != null && (obj2 = mapLJIIL.get("forbid_group_chat")) != null) {
                        jSONObject2.put("forbid_group_chat", obj2);
                    }
                    Map<String, Object> mapLJIIL2 = params.LJIIL();
                    if (mapLJIIL2 != null && (obj = mapLJIIL2.get("forbid_multi_select")) != null) {
                        jSONObject2.put("forbid_multi_select", obj);
                    }
                    if (jSONObject2.length() <= 0 || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                }
                if (!DataTransferHelperKt.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    extras.putString("im_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.liv290", "palivwesh", "java/lang/Exception", ProfileManager.VERSION);
        }
        String customParams = params.getCustomParams();
        if (customParams == null) {
            customParams = "";
        }
        extras.putString("custom_params", customParams);
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        extras.putString("aweType", strLIZ);
        String strLJIJJ = params.LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        extras.putString("msgTrack", strLJIJJ);
        String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        extras.putString("bgUrl", strLIZJ);
        Integer numLJI = params.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        extras.putInt("disable_forward", iIntValue);
        extras.putBoolean("key_share_im_relation_select_activity_need_callback", true);
        try {
            String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(params, "click", null);
            if (strLIZLLL != null) {
                extras.putString("ecom_share_track_params", strLIZLLL);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.re.dou.l.sha.liv290", "palivwesh", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C20677015or c20677015orLJ = params.LJ();
        if (c20677015orLJ != null) {
            commandShareParams = new CommandShareParams();
            commandShareParams.setObjectId(c20677015orLJ.LIZIZ());
            List<String> listLIZJ = c20677015orLJ.LIZJ();
            if (listLIZJ != null) {
                arrayList = new ArrayList<>(listLIZJ);
            } else {
                arrayList = null;
            }
            commandShareParams.setObjectNames(arrayList);
            commandShareParams.setShareUrl(c20677015orLJ.LJFF());
            commandShareParams.setExtraParams(c20677015orLJ.LIZ());
            commandShareParams.setSchemaType(c20677015orLJ.LIZLLL());
            commandShareParams.setShareScene(c20677015orLJ.LJ());
        } else {
            commandShareParams = null;
        }
        extras.putSerializable("extra_command_share_params", commandShareParams);
        C20677315ou c20677315ouLJIJ = params.LJIJ();
        if (c20677315ouLJIJ != null) {
            mobEventMap = new MobEventMap();
            mobEventMap.setSharePanelShow(c20677315ouLJIJ.LIZIZ());
            mobEventMap.setUgChannelClick(c20677315ouLJIJ.LIZJ());
            mobEventMap.setImHeadClick(c20677315ouLJIJ.LIZ());
        } else {
            mobEventMap = null;
        }
        extras.putSerializable("extra_mob_event_map", mobEventMap);
        HashMap map = new HashMap();
        Map<String, String> mapLJIJI = params.LJIJI();
        if (mapLJIJI != null) {
            map.putAll(mapLJIJI);
        }
        extras.putSerializable("extra_log_params", map);
        List<String> listLJJII = params.LJJII();
        if (listLJJII != null) {
            extras.putStringArrayList("qrcode_forbid_channels", new ArrayList<>(listLJJII));
        }
        MobEventMap mobEventMapLIZJ = C20655115lK.LIZJ(webInfo);
        if (mobEventMapLIZJ != null) {
            ugChannelClick = mobEventMapLIZJ.getUgChannelClick();
        } else {
            ugChannelClick = null;
        }
        LJ = ugChannelClick;
        LJFF = C20655115lK.LIZIZ(webInfo);
        if (params.LJJJ()) {
            LIZ.getClass();
            if (params.LJJJ()) {
                ImChannel imChannel = new ImChannel(4, webInfo, "", 0);
                imChannel.LIZ(new Callback() { // from class: X.14Nn
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj3) {
                        int shareStatus = ((RelationPanelData) obj3).getShareStatus();
                        if (shareStatus != 1) {
                            if (shareStatus != 2) {
                                if (shareStatus != 3) {
                                    callback.LIZ(new Throwable("unknow error"));
                                    return;
                                } else {
                                    callback.LIZ(new Throwable("im share cancel"));
                                    return;
                                }
                            }
                            callback.LIZ(new Throwable("im share failed"));
                            return;
                        }
                        C14NT c14nt = callback;
                        if (c14nt instanceof InterfaceC1440310nTW) {
                            return;
                        }
                        c14nt.onSuccess("chat_merge", "link");
                    }
                });
                builder.addChannel(imChannel);
            }
        } else {
            builder.addChannel(new ImChannelWrapper(params, webInfo, ShareDependServiceImpl.LJJLIIIJ().LJIILIIL(new ImChannel(6, webInfo, null, 0), webInfo, params.LJJIL())));
        }
        C1846610y2q c1846610y2qLIZLLL = params.LIZLLL();
        if (c1846610y2qLIZLLL != null && c1846610y2qLIZLLL.LIZIZ() != null) {
            Bundle extras2 = webInfo.getExtras();
            C1846610y2q c1846610y2qLIZLLL2 = params.LIZLLL();
            if (c1846610y2qLIZLLL2 != null && (c1846580y2nLIZIZ2 = c1846610y2qLIZLLL2.LIZIZ()) != null) {
                boolValueOf = Boolean.valueOf(c1846580y2nLIZIZ2.LIZ());
            } else {
                boolValueOf = null;
            }
            extras2.putString("token_alert_checked", String.valueOf(boolValueOf));
            Bundle extras3 = webInfo.getExtras();
            C1846610y2q c1846610y2qLIZLLL3 = params.LIZLLL();
            if (c1846610y2qLIZLLL3 != null && (c1846580y2nLIZIZ = c1846610y2qLIZLLL3.LIZIZ()) != null) {
                strLIZIZ = c1846580y2nLIZIZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            extras3.putString("check_box_title", strLIZIZ);
        }
        LIZ.getClass();
        C20662215mT c20662215mT = new C20662215mT(null);
        c20662215mT.LIZIZ = new C1094630eTy() { // from class: X.15oo
            @Override // X.C1094630eTy
            public final void LIZIZ() {
                C20676915oq.LIZLLL.put("code", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION));
            }

            @Override // X.C1094630eTy
            public final void LIZJ(String desc) {
                Intrinsics.checkNotNullParameter(desc, "desc");
                C20676915oq.LIZLLL.clear();
            }

            @Override // X.C1094630eTy
            public final void LIZ(C1094720eU7 config, Context context) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZ(config, context);
                HashMap<String, List<String>> map2 = C20676915oq.LIZLLL;
                map2.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
                InterfaceC1440310nTW interfaceC1440310nTW = C20676915oq.LJI;
                if (interfaceC1440310nTW != null) {
                    interfaceC1440310nTW.LIZIZ(C20676915oq.LIZJ, MiPushCommandMessage.KEY_COMMAND, map2);
                }
            }
        };
        builder.sharePackage(webInfo);
        builder.addChannel(LIZLLL(new WechatChannel(), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.addChannel(LIZLLL(new WechatMomentChannel(), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.addChannel(LIZLLL(new QQChannel(), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.addChannel(LIZLLL(new QzoneChannel(), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.addChannel(LIZLLL(new WeiboChannel(activity, null, 2, null), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.addChannel(LIZLLL(new SaveActionChannel(), webInfo, params.LJJIIJ(), params, c20662215mT));
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.sharePackage(webInfo);
        final List<C14PY> listLJJIIJ = params.LJJIIJ();
        builder.channelComparator(new Comparator<InterfaceC1094210eTI>(listLJJIIJ) { // from class: X.14Pa
            public final List<C14PY> a;

            {
                this.a = listLJJIIJ;
            }

            @Override // java.util.Comparator
            public final int compare(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC1094210eTI interfaceC1094210eTI2) {
                boolean z;
                int iIntValue2;
                InterfaceC1094210eTI lhs = interfaceC1094210eTI;
                InterfaceC1094210eTI rhs = interfaceC1094210eTI2;
                Intrinsics.checkNotNullParameter(lhs, "lhs");
                Intrinsics.checkNotNullParameter(rhs, "rhs");
                List<C14PY> list = this.a;
                if (list == null || list.isEmpty()) {
                    return 0;
                }
                Iterator<C14PY> it = this.a.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().LIZJ(), lhs.key())) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (numValueOf.intValue() != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    numValueOf = null;
                }
                int iIntValue3 = 100;
                if (numValueOf != null) {
                    iIntValue2 = numValueOf.intValue();
                } else {
                    iIntValue2 = 100;
                }
                Iterator<C14PY> it2 = this.a.iterator();
                int i3 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().LIZJ(), rhs.key())) {
                            break;
                        }
                        i3++;
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i3);
                if (numValueOf2.intValue() != -1) {
                    iIntValue3 = numValueOf2.intValue();
                }
                return iIntValue2 - iIntValue3;
            }
        });
        builder.setSchemeType(11);
        builder.hideNotInstalledChannel(true);
        if (params.LJJIIZ() != null && (!r0.isEmpty())) {
            listLJJIIZ = params.LJJIIZ();
            Intrinsics.checkNotNull(listLJJIIZ);
        } else {
            listLJJIIZ = LIZIZ;
        }
        if (params.LJIIJ() == 0) {
            if (listLJJIIZ.contains("browser")) {
                builder.addSheetAction(new OpenInBrowserAction());
            }
            if (listLJJIIZ.contains("refresh") && (callback instanceof C1483860obl)) {
                final C1483860obl c1483860obl = (C1483860obl) callback;
                builder.addSheetAction(new SheetAction(c1483860obl) { // from class: X.15ot
                    public final C1483860obl a;

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f08336f;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "refresh";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f117500;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f08336f;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1483860obl, "shareCallback");
                        this.a = c1483860obl;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        this.a.LJII();
                    }
                });
            }
            if (listLJJIIZ.contains("copylink")) {
                builder.addSheetAction(new BaseCopyAction(11, "", true));
            }
            if (listLJJIIZ.contains("qrcode") && params.LJJIFFI() > 0) {
                builder.addSheetAction(ShareDependServiceImpl.LJJLIIIJ().LJJI());
            }
            C20732615xp c20732615xpLIZIZ = params.LIZIZ();
            if (listLJJIIZ.contains("generate_image") && c20732615xpLIZIZ != null) {
                builder.addChannel(new LiveSaveSubscribeImageChannel(c20732615xpLIZIZ, params.LJJJJJL, callback));
            }
            if (listLJJIIZ.contains("take_blessing_video") && params.LJJIJ() != null) {
                builder.addSheetAction(new SheetAction() { // from class: X.0eHG
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f0830e1;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f1181b5;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f0830e1;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return ChannelKey.takeBlessingVideo.getValue();
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        String string = sharePackage.getExtras().getString("key_share_take_blessing_video", "");
                        Intrinsics.checkNotNull(string);
                        if (string.length() > 0) {
                            SmartRouter.buildRoute(context, string).open();
                        }
                    }
                });
            }
        }
        builder.listener(new InterfaceC1093650eSO() { // from class: X.15op
            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                C14NT c14nt = callback;
                if (c14nt instanceof C1483860obl) {
                    ((C1483860obl) c14nt).LJFF();
                }
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                C1483850obk c1483850obk;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (C1085920eFv.LIZIZ(action) && Intrinsics.areEqual(action.key(), "qr_code")) {
                    C14NT c14nt = callback;
                    if ((c14nt instanceof C1483860obl) && (c1483850obk = (C1483850obk) c14nt) != null) {
                        c1483850obk.LIZLLL(action.key());
                        return;
                    }
                    return;
                }
                if (C1085920eFv.LIZIZ(action) && !Intrinsics.areEqual(action.key(), "qr_code")) {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && Intrinsics.areEqual(liveService.getLiveSettingValue("live_fix_share_channel_copy_log", Boolean.FALSE), Boolean.TRUE)) {
                        C20676915oq c20676915oq2 = C20676915oq.LIZ;
                        String strKey = action.key();
                        c20676915oq2.getClass();
                        C20676915oq.LIZ(sharePackage, strKey, "", null, false);
                    }
                    callback.onSuccess(action.key(), "link");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                String strKey;
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                C14NT c14nt = callback;
                if (c14nt instanceof C1483860obl) {
                    ((C1483850obk) c14nt).LIZLLL(channel.key());
                }
                if (z) {
                    List<C14PY> listLJJIIJ2 = params.LJJIIJ();
                    C14PY c14py = null;
                    if (listLJJIIJ2 != null) {
                        Iterator<T> it = listLJJIIJ2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C14PY) next).LIZJ(), channel.key())) {
                                c14py = next;
                                break;
                            }
                        }
                        c14py = c14py;
                    }
                    C20676915oq c20676915oq2 = C20676915oq.LIZ;
                    C20676915oq.LIZJ = channel.key();
                    if ((c14py == null || c14py.LIZ() != 5) && !Intrinsics.areEqual(channel.key(), "generate_image")) {
                        C14NT c14nt2 = callback;
                        String strKey2 = channel.key();
                        C20676915oq.LIZ.getClass();
                        c14nt2.onSuccess(strKey2, "qr_code");
                    }
                    if (sharePackage != null) {
                        if (Intrinsics.areEqual(channel.key(), "chat_merge")) {
                            strKey = "friends";
                        } else {
                            strKey = channel.key();
                        }
                        if (!Intrinsics.areEqual(channel.key(), "save_img_to_local")) {
                            C20676915oq.LIZ.getClass();
                            C20676915oq.LIZ(sharePackage, strKey, "", null, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                callback.LIZ(new Throwable());
            }
        });
        builder.imHooker(new InterfaceC1087550eIY() { // from class: X.15on
            @Override // X.InterfaceC1087550eIY
            public final void LIZ(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                callback.onSuccess("chat_merge", "link");
                DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f114964).show();
            }

            @Override // X.InterfaceC1087550eIY
            public final boolean onPreShare(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                C14NT c14nt = callback;
                if (c14nt instanceof C1483860obl) {
                    ((C1483860obl) c14nt).LJI();
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                callback.LIZ(new Exception("im share cancel"));
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                callback.LIZ(new Exception("im share fail"));
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZJ(boolean z) {
                String imHeadClick;
                if (z) {
                    if (Intrinsics.areEqual(params.LJJIJIL(), "live_fission_coupon")) {
                        C953190anq.LIZ(params);
                    }
                    C20676915oq c20676915oq2 = C20676915oq.LIZ;
                    WebSharePackage webSharePackage = webInfo;
                    c20676915oq2.getClass();
                    C20676915oq.LIZ(webSharePackage, "friends", "", null, false);
                    WebSharePackage sharePackage = webInfo;
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    MobEventMap mobEventMapLIZJ2 = C20655115lK.LIZJ(sharePackage);
                    if (mobEventMapLIZJ2 != null && (imHeadClick = mobEventMapLIZJ2.getImHeadClick()) != null && imHeadClick.length() > 0 && imHeadClick != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("click_area", "chat_merge");
                        linkedHashMap.putAll(C20655115lK.LIZIZ(sharePackage));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(imHeadClick, linkedHashMap, "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper", "logImHeadClick", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;)V", "0");
                    }
                }
                C14NT c14nt = callback;
                if (c14nt instanceof C1483860obl) {
                    ((C1483860obl) c14nt).LJ(z);
                }
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
                C1087630eIg.LIZJ(this, sharePackage, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                C1087630eIg.LIZIZ(sharePackage, function1);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list) {
                C1087630eIg.LIZLLL(this, sharePackage, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onChannelShare(String channel, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                C1087630eIg.LIZ(channel, sharePackage);
                C14NT c14nt = callback;
                if (c14nt instanceof C1483860obl) {
                    ((C1483850obk) c14nt).LIZLLL(channel);
                }
            }
        });
        if (params.LJIIIZ()) {
            i = R.style.__res_0x7f12093e;
        } else {
            i = R.style.__res_0x7f120718;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (params.LIZLLL() != null) {
            linkedHashMap.put("checkbox_config", params.LIZLLL());
        }
        Map<String, Object> mapLJIIL3 = params.LJIIL();
        if (mapLJIIL3 != null) {
            zAreEqual = Intrinsics.areEqual(mapLJIIL3.get("hide_recent_share_item"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        linkedHashMap.put("hide_recent_share_item", Boolean.valueOf(zAreEqual));
        builder.extra(linkedHashMap);
        Object obj3 = webInfo.getExtras().get("custom_params");
        if (obj3 != null && (obj3 instanceof String) && ((CharSequence) obj3).length() > 0) {
            JSONObject jSONObject3 = new JSONObject((String) obj3);
            if (jSONObject3.has("local_life_params") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "local_life_params")) != null && jSONObject.has("share_info") && JSONObjectProtectorUtils.getJSONObject(jSONObject, "share_info") != null) {
                builder.setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag.LIVE_LIFE_SERVICE);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(activity, builder.build(), i));
        if (Intrinsics.areEqual(params.LJJIJIL(), "live_fission_coupon")) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"));
            Map<String, String> mapLJIJI2 = params.LJIJI();
            if (mapLJIJI2 != null) {
                mapMutableMapOf.putAll(mapLJIJI2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_coupon_share_page_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.refactor.douyin.live.share.ShareCoupon", "com.ss.android.ugc.aweme.refactor.douyin.live.share.ShareCoupon", "logPanelShow", "(Lcom/bytedance/android/livehostapi/business/depend/share/LiveWebShareParams;)V", "0");
        }
        MobEventMap mobEventMapLIZJ2 = C20655115lK.LIZJ(webInfo);
        if (mobEventMapLIZJ2 != null && (sharePanelShow = mobEventMapLIZJ2.getSharePanelShow()) != null && sharePanelShow.length() > 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(sharePanelShow, C20655115lK.LIZIZ(webInfo), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper", "logPanelShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:32:0x006a, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r4, java.lang.String r5, java.lang.String r6, java.util.Map r7, boolean r8) {
        /*
            r2 = r6
            java.lang.String r0 = "clickArea"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r1 = 0
            if (r4 == 0) goto L6d
            com.ss.android.ugc.aweme.share.MobEventMap r0 = X.C20655115lK.LIZJ(r4)
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getUgChannelClick()
        L13:
            if (r0 == 0) goto L6a
            int r0 = r0.length()
            if (r0 == 0) goto L6a
            if (r4 == 0) goto L66
            com.ss.android.ugc.aweme.share.MobEventMap r0 = X.C20655115lK.LIZJ(r4)
            if (r0 == 0) goto L69
            java.lang.String r2 = r0.getUgChannelClick()
        L27:
            java.util.Map r0 = X.C20655115lK.LIZIZ(r4)
            if (r0 == 0) goto L39
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L39
            if (r4 == 0) goto L67
            java.util.Map r7 = X.C20655115lK.LIZIZ(r4)
        L39:
            if (r2 == 0) goto L66
            int r0 = r2.length()
            if (r0 <= 0) goto L66
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r0 = "click_area"
            r3.put(r0, r5)
            if (r8 == 0) goto L54
            java.lang.String r1 = "image_to_channel"
            java.lang.String r0 = "save_local"
            r3.put(r1, r0)
        L54:
            if (r7 == 0) goto L59
            r3.putAll(r7)
        L59:
            java.lang.String r4 = "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper"
            java.lang.String r5 = "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveWebShareHelper"
            java.lang.String r6 = "logPanelClick"
            java.lang.String r7 = "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)
        L66:
            return
        L67:
            r7 = r1
            goto L39
        L69:
            r2 = r1
        L6a:
            if (r4 == 0) goto L39
            goto L27
        L6d:
            r0 = r1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20676915oq.LIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String, java.lang.String, java.util.Map, boolean):void");
    }

    public static AbstractChannel LIZLLL(IntentChannel intentChannel, WebSharePackage webSharePackage, List list, LiveWebShareParams liveWebShareParams, C20662215mT c20662215mT) {
        Object next;
        Integer numValueOf;
        int iLIZLLL;
        if (Intrinsics.areEqual(liveWebShareParams.LJJIJIL(), "live_fission_coupon")) {
            return new CommandSharePlatformChannel(39, webSharePackage, intentChannel, (C20662215mT) null, 24);
        }
        if (intentChannel instanceof SaveActionChannel) {
            return ShareDependServiceImpl.LJJLIIIJ().LJJIIJZLJL(webSharePackage, intentChannel);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C14PY) next).LIZJ(), intentChannel.key())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C14PY c14py = (C14PY) next;
            if (c14py != null && (numValueOf = Integer.valueOf(c14py.LIZ())) != null) {
                if (numValueOf.intValue() == 5) {
                    C20677015or c20677015orLJ = liveWebShareParams.LJ();
                    if (c20677015orLJ != null) {
                        iLIZLLL = c20677015orLJ.LIZLLL();
                    } else {
                        iLIZLLL = 11;
                    }
                    return new CommandSharePlatformChannel(iLIZLLL, webSharePackage, intentChannel, c20662215mT, 16);
                }
                if (numValueOf.intValue() == 7) {
                    return ShareDependServiceImpl.LJJLIIIJ().LJJJJZ(intentChannel, webSharePackage);
                }
            }
        }
        if (intentChannel instanceof WeiboChannel) {
            return intentChannel;
        }
        return ShareDependServiceImpl.LJJLIIIJ().LJJJJZ(intentChannel, webSharePackage);
    }
}
