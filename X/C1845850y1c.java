package X;

import Y.AContinuationS681S0100000_36;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMBanFloatingTipSetting;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoClickType;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.share.model.SendMsgFailCheckMsg;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.service.experiment.SettingFixLandScapeTips;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845850y1c {
    public static final InterfaceC1846000y1r[] LIZ = {new C1845890y1g() { // from class: X.0y1i
        public String LIZ;

        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            HashMap<String, Object> map = new HashMap<>();
            map.put("share_type", "message");
            Lazy lazy = IMBanFloatingTipSetting.LIZIZ;
            map.put("content_text", ((C1846110y22) lazy.getValue()).LIZIZ());
            map.put("rightarea_text", ((C1846110y22) lazy.getValue()).LIZJ());
            User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
            IMUser iMUser = new IMUser();
            iMUser.setUid(curUser.getUid());
            iMUser.setSecUid(curUser.getSecUid());
            iMUser.setAvatarThumb(curUser.getAvatarThumb());
            map.put("contact_list", CollectionsKt__CollectionsJVMKt.listOf(iMUser));
            String strLJI = C1845890y1g.LJI(tipContext, "enter_from");
            if (strLJI == null) {
                strLJI = "homepage_hot";
            }
            C1747070vSI c1747070vSI = new C1747070vSI(strLJI, "im_message_block_notice_show");
            c1747070vSI.LIZIZ(ImBanInfoShowType.SNACK_BAR);
            c1747070vSI.LIZ();
            LIZLLL(tipContext, map);
        }

        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            List<Long> listLJ;
            String string;
            String link;
            boolean zLIZ;
            SystemContent.Key[] keyArrLIZIZ;
            AnonymousClass0848 statusMsg;
            C087E c087eLIZ;
            AnonymousClass0848 statusMsg2;
            C087E c087eLIZ2;
            AnonymousClass0848 statusMsg3;
            C087E c087eLIZ3;
            SystemContent.Key[] keyArrLIZIZ2;
            SystemContent.Key key;
            Bundle extras;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            if (!((C1846110y22) IMBanFloatingTipSetting.LIZIZ.getValue()).LIZ()) {
                IMLog2.LJIIJ(IMModuleTag.SHARE_PANEL, "BanTipStrategy canResolve exp close", null);
                return false;
            }
            ITipParams iTipParams = tipContext.LIZLLL;
            if (iTipParams != null && !(iTipParams instanceof FloatingTipsParams)) {
                IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BanTipStrategy is not FloatingTips ");
                sb.append(tipContext.LIZLLL);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return false;
            }
            C970330bFU c970330bFULIZ = ImBanInfoManager.LIZ();
            if (c970330bFULIZ != null) {
                listLJ = c970330bFULIZ.LJ();
            } else {
                listLJ = null;
            }
            if (!C1748690vUu.LIZIZ(listLJ)) {
                IMLog2.LJIIJ(IMModuleTag.SHARE_PANEL, "BanTipStrategy canResolve !isBanned", null);
                return false;
            }
            SharePackage sharePackage = tipContext.LIZJ;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                string = extras.getString("key_share_message_fail_info");
            } else {
                string = null;
            }
            SendMsgFailCheckMsg sendMsgFailCheckMsg = (SendMsgFailCheckMsg) GsonUtil.LJII(SendMsgFailCheckMsg.class, string);
            if (sendMsgFailCheckMsg != null && (statusMsg3 = sendMsgFailCheckMsg.getStatusMsg()) != null && (c087eLIZ3 = statusMsg3.LIZ()) != null && (keyArrLIZIZ2 = c087eLIZ3.LIZIZ()) != null && (key = (SystemContent.Key) ArraysKt___ArraysKt.getOrNull(keyArrLIZIZ2, 0)) != null) {
                link = key.getLink();
            } else {
                link = null;
            }
            this.LIZ = link;
            if (sendMsgFailCheckMsg != null && (statusMsg2 = sendMsgFailCheckMsg.getStatusMsg()) != null && (c087eLIZ2 = statusMsg2.LIZ()) != null) {
                zLIZ = c087eLIZ2.LIZ();
            } else {
                zLIZ = false;
            }
            if (sendMsgFailCheckMsg != null && zLIZ && this.LIZ != null) {
                IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_PANEL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BanTipStrategy canResolve info success checkMsgInfo");
                sb2.append(string);
                sb2.append(" imBeenBan");
                sb2.append(zLIZ);
                sb2.append("  clickSchema");
                sb2.append(this.LIZ);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return true;
            }
            IMModuleTag iMModuleTag3 = IMModuleTag.SHARE_PANEL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BanTipStrategy canResolve info error checkMsgInfo");
            sb3.append(string);
            sb3.append(" imBeenBan");
            sb3.append(zLIZ);
            sb3.append(" temp");
            if (sendMsgFailCheckMsg != null && (statusMsg = sendMsgFailCheckMsg.getStatusMsg()) != null && (c087eLIZ = statusMsg.LIZ()) != null) {
                keyArrLIZIZ = c087eLIZ.LIZIZ();
            } else {
                keyArrLIZIZ = null;
            }
            sb3.append(keyArrLIZIZ);
            sb3.append(" clickSchema");
            sb3.append(this.LIZ);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return false;
        }

        @Override // X.C1845890y1g
        public final void LJIIIZ(C1845920y1j shareTipContext, BottomToast bottomToast, View view, HashMap map) {
            Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
            Intrinsics.checkNotNullParameter(view, "view");
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BanTipStrategy click clickSchema");
            sb.append(this.LIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            SmartRouter.buildRoute(shareTipContext.LIZ, this.LIZ).open();
            String strLJI = C1845890y1g.LJI(shareTipContext, "enter_from");
            if (strLJI == null) {
                strLJI = "homepage_hot";
            }
            C1747070vSI c1747070vSILIZ = C1747100vSL.LIZ(strLJI);
            c1747070vSILIZ.LIZIZ(ImBanInfoShowType.SNACK_BAR);
            ImBanInfoClickType type = ImBanInfoClickType.DETAIL;
            Intrinsics.checkNotNullParameter(type, "type");
            c1747070vSILIZ.LIZLLL = type;
            c1747070vSILIZ.LIZ();
            this.LIZ = null;
        }
    }, new InterfaceC1846000y1r() { // from class: X.0y1k
        @Override // X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        }

        @Override // X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            if (tipContext.LIZLLL instanceof C1838710xq6) {
                return true;
            }
            SharePackage sharePackage = tipContext.LIZJ;
            if (sharePackage == null) {
                return false;
            }
            String string = sharePackage.getExtras().getString("enter_method");
            if (sharePackage.getExtras().getBoolean("hideBottomTips", false) || TextUtils.equals(string, "publish_share")) {
                return true;
            }
            return false;
        }
    }, new C1845890y1g() { // from class: X.0y1l
        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            String str;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            Map<String, String> map = tipContext.LJFF;
            if (map != null) {
                str = map.get("key_snack_bar_show_from");
            } else {
                str = null;
            }
            return Intrinsics.areEqual(str, "key_snack_bar_show_from_jsb");
        }

        @Override // X.C1845890y1g
        public final void LJIIIZ(C1845920y1j shareTipContext, BottomToast bottomToast, View view, HashMap map) {
            String str;
            Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
            Intrinsics.checkNotNullParameter(view, "view");
            Map<String, String> map2 = shareTipContext.LJFF;
            if (map2 != null && (str = map2.get("key_snack_bar_open_schema")) != null) {
                SmartRouter.buildRoute(shareTipContext.LIZ, str).open();
            }
        }
    }, new InterfaceC1846000y1r() { // from class: X.0y1d
        @Override // X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, C1740710vI2.LIZJ(), tipContext.LIZ.getString(R.string.__res_0x7f114964), null, null, 0, false, null, false, 252, null);
        }

        @Override // X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            SharePackage sharePackage = tipContext.LIZJ;
            if (C1740710vI2.LIZJ().getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            if (sharePackage == null) {
                if (z && ((Boolean) SettingFixLandScapeTips.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }
            Bundle extras = sharePackage.getExtras();
            if (extras != null && extras.getInt("dialog_ui_mode") == PlatformAbility.LIZIZ.getShare().getLANDSCAPE_UI_TYPE_V2()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel", false);
            if ((z && z2 && Intrinsics.areEqual(sharePackage.getItemType(), "live")) || z3) {
                return true;
            }
            return false;
        }
    }, new C1845980y1p() { // from class: X.0y1h
        @Override // X.C1845980y1p, X.C1845890y1g, X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            IMContact iMContact;
            IMContact iMContact2;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            IMContact.UserSource userSource = null;
            if (IMSharePanelAddFlow.LIZ()) {
                List<IMContact> list = tipContext.LIZIZ;
                if (list != null && (iMContact2 = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    userSource = iMContact2.getUserSource();
                }
                if (userSource == IMContact.UserSource.Flow && (tipContext.LIZLLL instanceof FloatingTipsParams)) {
                    return true;
                }
                return false;
            }
            List<IMContact> list2 = tipContext.LIZIZ;
            if (list2 != null && list2.size() == 1) {
                List<IMContact> list3 = tipContext.LIZIZ;
                if (list3 != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
                    userSource = iMContact.getUserSource();
                }
                if (userSource == IMContact.UserSource.Flow && (tipContext.LIZLLL instanceof FloatingTipsParams)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) throws Resources.NotFoundException {
            String strLIZ;
            int i;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getFlowBiz().LIZLLL() && !platformAbility.getFlowBiz().LIZIZ()) {
                return;
            }
            Context context = tipContext.LIZ;
            List<IMContact> list = tipContext.LIZIZ;
            String string = context.getResources().getString(R.string.__res_0x7f1112e3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            HashMap<String, Object> map = new HashMap<>();
            map.put("contact_list", list);
            IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (iMContact != null) {
                strLIZ = IMSecurityUtils.LIZ(iMContact);
            } else {
                strLIZ = null;
            }
            Object obj = String.format(string, Arrays.copyOf(new Object[]{strLIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(obj, "format(...)");
            map.put("content_text", obj);
            map.put("share_type", "message");
            if (IMSharePanelAddFlow.LIZ()) {
                i = R.string.__res_0x7f111b20;
            } else {
                i = R.string.__res_0x7f111a20;
            }
            map.put("rightarea_text", context.getText(i));
            LIZLLL(tipContext, map);
        }

        @Override // X.C1845890y1g
        public final void LJIIIZ(C1845920y1j shareTipContext, BottomToast bottomToast, View view, HashMap map) {
            IMContact iMContact;
            Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
            Intrinsics.checkNotNullParameter(view, "view");
            String strLJI = C1845890y1g.LJI(shareTipContext, "enter_from");
            String str = "";
            if (strLJI == null) {
                strLJI = "";
            }
            String strLJI2 = C1845890y1g.LJI(shareTipContext, "enter_method");
            if (strLJI2 == null) {
                strLJI2 = "";
            }
            String strLJI3 = C1845890y1g.LJI(shareTipContext, "aid");
            if (strLJI3 != null) {
                str = strLJI3;
            }
            InterfaceC1752370vaq flowBiz = PlatformAbility.LIZIZ.getFlowBiz();
            List<IMContact> list = shareTipContext.LIZIZ;
            if (list != null) {
                iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } else {
                iMContact = null;
            }
            flowBiz.LJIIIIZZ(iMContact, strLJI, strLJI2, str);
        }
    }, new C1845980y1p() { // from class: X.0y1f
        @Override // X.C1845980y1p, X.C1845890y1g, X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            return false;
        }

        @Override // X.C1845980y1p, X.C1845890y1g
        public final InterfaceC1846360y2R LJ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            if (tipContext.LIZLLL instanceof C1845990y1q) {
                return super.LJ(tipContext);
            }
            IMChatShareHelper.LIZ.getClass();
            return new C1844950y0A();
        }

        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            boolean z;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            Context context = tipContext.LIZ;
            List<IMContact> list = tipContext.LIZIZ;
            ITipParams iTipParams = tipContext.LIZLLL;
            String strLIZ = null;
            if ((iTipParams instanceof FloatingTipsParams) && iTipParams != null) {
                if (list.size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                IMChatShareHelper.LIZ.getClass();
                String strLJFF = IMChatShareHelper.LJFF(context, z);
                HashMap<String, Object> map = new HashMap<>();
                map.put("contact_list", list);
                IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (iMContact != null) {
                    strLIZ = IMSecurityUtils.LIZ(iMContact);
                }
                Object obj = String.format(strLJFF, Arrays.copyOf(new Object[]{strLIZ}, 1));
                Intrinsics.checkNotNullExpressionValue(obj, "format(...)");
                map.put("content_text", obj);
                map.put("share_type", "create_group");
                map.put("rightarea_text", context.getText(R.string.__res_0x7f111a26));
                LIZLLL(tipContext, map);
            }
        }

        @Override // X.C1845890y1g
        public final void LJIIIIZZ(C1845920y1j tipContext, HashMap<String, Object> map) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("event_type", "show");
            C1866710yZG.LJFF("create_group_snack_bar", c1849320y7D.builder());
        }
    }, new C1845980y1p(), new C1845890y1g() { // from class: X.0y1e
        @Override // X.C1845890y1g, X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            String itemType;
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            SharePackage sharePackage = tipContext.LIZJ;
            if (sharePackage != null) {
                itemType = sharePackage.getItemType();
            } else {
                itemType = null;
            }
            if (Intrinsics.areEqual(itemType, "long_video") && !(tipContext.LIZLLL instanceof C1838830xqI)) {
                return true;
            }
            return false;
        }

        @Override // X.C1845890y1g
        public final void LJIIJ(C1845920y1j shareTipContext) {
            Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
            Context context = shareTipContext.LIZ;
            List<IMContact> list = shareTipContext.LIZIZ;
            String strLJI = C1845890y1g.LJI(shareTipContext, "enter_from");
            IMChatShareHelper.LJIIJ(IMChatShareHelper.LIZ, context, list, C1845890y1g.LJI(shareTipContext, "enter_method"), strLJI, 1, null, 32);
        }
    }, new InterfaceC1846000y1r() { // from class: X.0y1n
        @Override // X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            return tipContext.LIZLLL instanceof C1845840y1b;
        }

        @Override // X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            ITipParams iTipParams = tipContext.LIZLLL;
            Intrinsics.checkNotNull(iTipParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.ToastTipsParams");
            DuxToast.showText(C1740710vI2.LIZJ(), ((C1845840y1b) iTipParams).LIZ);
        }
    }, new C1845890y1g(), new InterfaceC1846000y1r() { // from class: X.0y1m
        @Override // X.InterfaceC1846000y1r
        public final void LIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            Task.delay(500L).continueWith(new AContinuationS681S0100000_36(tipContext, 28), Task.UI_THREAD_EXECUTOR);
        }

        @Override // X.InterfaceC1846000y1r
        public final boolean LIZIZ(C1845920y1j tipContext) {
            Intrinsics.checkNotNullParameter(tipContext, "tipContext");
            ITipParams iTipParams = tipContext.LIZLLL;
            if (iTipParams != null && (iTipParams instanceof C1838830xqI)) {
                return true;
            }
            return false;
        }
    }};
    public static final C787610UoG LIZIZ = new ByteXGenericLifecycleObserver() { // from class: X.0UoG
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_STOP) {
                onStop();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public final void onStop() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "IMChatShareTipsManager$observer$1_onStop");
            transmitHandler.post(new Runnable() { // from class: X.0UoH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!PlatformAbility.LIZIZ.getApplication().isAppBackground()) {
                        IMChatShareHelper.LIZ.getClass();
                        IMChatShareHelper.LJIIJJI();
                    }
                }
            });
        }
    };

    /* JADX WARN: Code restructure failed: missing block: B:65:0x01b0, code lost:
    
        if (android.text.TextUtils.equals(com.bytedance.common.profilesdk.ProfileManager.VERSION, r1) != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.sharer.ui.ITipParams LIZIZ(android.content.Context r13, com.ss.android.ugc.aweme.sharer.ui.SharePackage r14, com.ss.android.ugc.aweme.sharer.ui.ITipParams r15) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1845850y1c.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.sharer.ui.ITipParams):com.ss.android.ugc.aweme.sharer.ui.ITipParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[PHI: r3
      0x007c: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:28:0x0079, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0y09] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.sharer.ui.ITipParams LIZ(final android.content.Context r5, final java.lang.String r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.sharer.ui.SharePackage r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0y09 r2 = new X.0y09
            r2.<init>()
            r4 = 0
            if (r8 == 0) goto L78
            android.os.Bundle r1 = r8.getExtras()
            if (r1 == 0) goto L78
            java.lang.String r0 = "enter_from"
            java.lang.String r3 = r1.getString(r0)
        L19:
            android.os.Bundle r1 = r8.getExtras()
            if (r1 == 0) goto L7c
            java.lang.String r0 = "enter_method"
            java.lang.String r6 = r1.getString(r0)
        L25:
            java.lang.String r0 = "close_friends_moment"
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L35
            if (r7 == 0) goto L70
            int r0 = r7.is24Story
            if (r0 != r5) goto L70
        L35:
            java.lang.String r0 = "friends_like_list"
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 != 0) goto L5a
            java.lang.String r0 = "friends_recommend_list"
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 != 0) goto L5a
            if (r7 == 0) goto L7e
            boolean r0 = r7.isAd()
            if (r0 != r5) goto L7e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHARE_SNACK_BAR
            java.lang.String r0 = "ad no show snackbar"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r4)
        L54:
            X.0xq6 r0 = new X.0xq6
            r0.<init>(r3)
            return r0
        L5a:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHARE_SNACK_BAR
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = " no show snackbar"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
            goto L54
        L70:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHARE_SNACK_BAR
            java.lang.String r0 = "close friend moment no show snackbar"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r4)
            goto L54
        L78:
            r3 = r4
            if (r8 == 0) goto L7c
            goto L19
        L7c:
            r6 = r4
            goto L25
        L7e:
            if (r8 == 0) goto La0
            android.os.Bundle r1 = r8.getExtras()
            if (r1 == 0) goto La0
            java.lang.String r0 = "incentive_chat_snackbar_progress_entry"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r5) goto La0
            com.ss.android.ugc.aweme.sharer.ui.TipShowMoment r0 = com.ss.android.ugc.aweme.sharer.ui.TipShowMoment.SEND_AFTER
            int r0 = r0.getValue()
        L94:
            X.0y1q r1 = new X.0y1q
            r1.<init>(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJFF = r0
            return r1
        La0:
            com.ss.android.ugc.aweme.sharer.ui.TipShowMoment r0 = com.ss.android.ugc.aweme.sharer.ui.TipShowMoment.ON_SHARE_START
            int r0 = r0.getValue()
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1845850y1c.LIZ(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.sharer.ui.ITipParams");
    }

    public static void LIZJ(Context context, Bundle bundle, ITipParams iTipParams, SharePackage sharePackage, List contractList, Map map) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (context == null) {
            return;
        }
        C1845920y1j c1845920y1j = new C1845920y1j(context, bundle, LIZIZ(context, sharePackage, iTipParams), sharePackage, contractList, map);
        InterfaceC1846000y1r[] interfaceC1846000y1rArr = LIZ;
        int i = 0;
        do {
            InterfaceC1846000y1r interfaceC1846000y1r = interfaceC1846000y1rArr[i];
            if (interfaceC1846000y1r.LIZIZ(c1845920y1j)) {
                interfaceC1846000y1r.LIZ(c1845920y1j);
                return;
            }
            i++;
        } while (i < 11);
    }
}
