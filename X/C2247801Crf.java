package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.setting.LiveVipFeatureIterationSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1Crf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247801Crf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DynamicAreaInfoResponse dynamicInfo, final SessionInfo sessionInfo, Function2 callback) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (sessionInfo == null) {
            callback.invoke(null, Boolean.FALSE);
            return;
        }
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII == null) {
            callback.invoke(null, Boolean.FALSE);
            return;
        }
        if (!dynamicInfo.isValid()) {
            IMLog.LIZJ("the dynamicInfo isValid false type -1");
            callback.invoke(null, Boolean.FALSE);
            return;
        }
        PlatformAbility.LIZIZ.getHostEnv().LJIILJJIL();
        int type = dynamicInfo.getType();
        if (LiveVipFeatureIterationSetting.LIZ() && type == 11) {
            if (sessionInfo.isGroupChat()) {
                callback.invoke(new AbstractC2247781Crd(conversationLJII, sessionInfo) { // from class: X.1Crg
                    public TextView LJIIJJI;
                    public boolean LJIIL;

                    @Override // X.AbstractC1722650uou
                    public final int LIZIZ() {
                        return R.layout.__res_0x7f0d1c97;
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIIIZZ() {
                        super.LJIIIIZZ();
                        LJIILJJIL(false);
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIIZ() {
                        LJIIJ();
                        LJIILJJIL(true);
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJII() {
                        RemoteImageView remoteImageView;
                        RemoteImageView remoteImageView2;
                        DmtTextView dmtTextView;
                        View view = this.LIZJ;
                        TextView textView = null;
                        if (view != null) {
                            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxz);
                        } else {
                            remoteImageView = null;
                        }
                        this.LIZLLL = remoteImageView;
                        View view2 = this.LIZJ;
                        if (view2 != null) {
                            remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nv_res_0x7f0aad93);
                        } else {
                            remoteImageView2 = null;
                        }
                        this.LJFF = remoteImageView2;
                        View view3 = this.LIZJ;
                        if (view3 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0nx_res_0x7f0aad95);
                        } else {
                            dmtTextView = null;
                        }
                        this.LJ = dmtTextView;
                        View view4 = this.LIZJ;
                        if (view4 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.o_6_res_0x7f0a65ec);
                        }
                        this.LJIIJJI = textView;
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJI(DynamicAreaInfoResponse dynamicAreaInfoResponse) {
                        String schema;
                        if (dynamicAreaInfoResponse != null && (schema = dynamicAreaInfoResponse.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "vip_broadcast", false, 2, (Object) null)) {
                            this.LJIIL = true;
                        }
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo2) {
                        String schema;
                        Integer numLIZLLL;
                        Intrinsics.checkNotNullParameter(dynamicInfo2, "dynamicInfo");
                        C1918950zvW c1918950zvWLJJLJ = dynamicInfo2.LJJLJ();
                        if (c1918950zvWLJJLJ != null && (numLIZLLL = c1918950zvWLJJLJ.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
                            C1918950zvW c1918950zvWLJJLJ2 = dynamicInfo2.LJJLJ();
                            if (c1918950zvWLJJLJ2 != null) {
                                schema = c1918950zvWLJJLJ2.LIZIZ();
                            } else {
                                schema = null;
                            }
                        } else {
                            schema = dynamicInfo2.getSchema();
                        }
                        C1726060uuP.LIZIZ(schema, "fans_group_dynamic_area");
                        EventBusWrapper.post(new C1722630uos(this.LIZIZ));
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIL(DynamicAreaInfoResponse dynamicInfo2) {
                        String strLJJZZI;
                        Integer numLIZLLL;
                        Intrinsics.checkNotNullParameter(dynamicInfo2, "dynamicInfo");
                        C1918950zvW c1918950zvWLJJLJ = dynamicInfo2.LJJLJ();
                        if (c1918950zvWLJJLJ != null && (numLIZLLL = c1918950zvWLJJLJ.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
                            strLJJZZI = c1918950zvWLJJLJ.LIZJ();
                        } else {
                            strLJJZZI = dynamicInfo2.LJJZZI();
                        }
                        DmtTextView dmtTextView = this.LJ;
                        if (dmtTextView != null) {
                            if (TextUtils.isEmpty(strLJJZZI)) {
                                strLJJZZI = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cde);
                            }
                            dmtTextView.setText(strLJJZZI);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
                    @Override // X.AbstractC2247781Crd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIILIIL(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "dynamicInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            X.0zvW r0 = r5.LJJLJ()
                            r3 = 0
                            if (r0 == 0) goto L5c
                            java.lang.Integer r0 = r0.LIZLLL()
                            if (r0 == 0) goto L5c
                            int r0 = r0.intValue()
                            r2 = 1
                            if (r0 != r2) goto L5c
                        L19:
                            android.widget.TextView r1 = r4.LJIIJJI
                            if (r1 == 0) goto L23
                            if (r2 == 0) goto L59
                            r0 = 0
                        L20:
                            r1.setVisibility(r0)
                        L23:
                            if (r2 != 0) goto L3a
                            android.view.View r0 = r4.LIZJ
                            if (r0 == 0) goto L2f
                            android.content.Context r1 = r0.getContext()
                            if (r1 != 0) goto L33
                        L2f:
                            android.content.Context r1 = X.C1740710vI2.LIZJ()
                        L33:
                            r0 = 1092616192(0x41200000, float:10.0)
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r3 = (int) r0
                        L3a:
                            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.LJ
                            r2 = 0
                            if (r0 == 0) goto L57
                            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                        L43:
                            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
                            if (r0 == 0) goto L4f
                            r2 = r1
                            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
                            if (r2 == 0) goto L4f
                            r2.setMarginEnd(r3)
                        L4f:
                            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.LJ
                            if (r0 == 0) goto L56
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
                        L56:
                            return
                        L57:
                            r1 = r2
                            goto L43
                        L59:
                            r0 = 8
                            goto L20
                        L5c:
                            r2 = 0
                            goto L19
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2247811Crg.LJIILIIL(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse):void");
                    }

                    public final void LJIILJJIL(boolean z) {
                        String string;
                        String str;
                        String str2;
                        ConversationCoreInfo coreInfo;
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.LIZIZ.getConversationId());
                        if (conversationLJII2 == null || (coreInfo = conversationLJII2.getCoreInfo()) == null || (string = Long.valueOf(coreInfo.getOwner()).toString()) == null) {
                            string = "";
                        }
                        boolean zLJ = C397250Fb6.LJ(conversationLJII2, C0FQE.LIZ());
                        String str3 = "anchor";
                        if (z) {
                            String str4 = C1848800y6N.LIZ;
                            if (this.LJIIL) {
                                str2 = "livesdk_livevip_broadcast_entrance_show";
                            } else {
                                str2 = "livesdk_livevip_exclusive_space_entrance_show";
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("anchor_id", string);
                            if (!zLJ) {
                                str3 = "member";
                            }
                            c1849320y7D.LJJIFFI("user_type", str3);
                            c1849320y7D.LJJIFFI("request_page", "chat");
                            c1849320y7D.LJJIFFI("is_from_group", ProfileManager.VERSION);
                            c1849320y7D.LJJIFFI("entrance_type", "group_top");
                            C1866710yZG.LJFF(str2, c1849320y7D.builder());
                            return;
                        }
                        String str5 = C1848800y6N.LIZ;
                        if (this.LJIIL) {
                            str = "livesdk_livevip_broadcast_entrance_click";
                        } else {
                            str = "livesdk_livevip_exclusive_space_entrance_click";
                        }
                        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D2.LJJIFFI("anchor_id", string);
                        if (!zLJ) {
                            str3 = "member";
                        }
                        c1849320y7D2.LJJIFFI("user_type", str3);
                        c1849320y7D2.LJJIFFI("request_page", "chat");
                        c1849320y7D2.LJJIFFI("is_from_group", ProfileManager.VERSION);
                        c1849320y7D2.LJJIFFI("entrance_type", "group_top");
                        C1866710yZG.LJFF(str, c1849320y7D2.builder());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(conversationLJII, sessionInfo);
                        Intrinsics.checkNotNullParameter(conversationLJII, "conversation");
                        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                    }
                }, Boolean.FALSE);
                return;
            } else {
                callback.invoke(null, Boolean.FALSE);
                return;
            }
        }
        if (type == 1) {
            callback.invoke(new C2247791Cre(conversationLJII, sessionInfo), Boolean.FALSE);
            return;
        }
        if (type == 2) {
            callback.invoke(new C2247821Crh(conversationLJII, sessionInfo), Boolean.FALSE);
            return;
        }
        if (type == 3) {
            if (sessionInfo.isGroupChat()) {
                callback.invoke(new C2247741CrZ(conversationLJII, sessionInfo) { // from class: X.1Cra
                    @Override // X.C2247741CrZ, X.AbstractC1722650uou
                    public final int LIZIZ() {
                        return R.layout.__res_0x7f0d1aea;
                    }

                    @Override // X.AbstractC2247781Crd
                    public final int LJFF() {
                        return R.drawable.im_ic_img_signin_defaultavatar;
                    }

                    @Override // X.C2247741CrZ, X.AbstractC2247781Crd
                    public final void LJII() {
                        super.LJII();
                        View view = this.LIZJ;
                        if (view != null) {
                            this.LJFF = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m8__res_0x7f0a58b9);
                        }
                    }
                }, Boolean.FALSE);
                return;
            } else if (sessionInfo.isSingleChat()) {
                callback.invoke(new C2247741CrZ(conversationLJII, sessionInfo), Boolean.FALSE);
                return;
            } else {
                callback.invoke(null, Boolean.FALSE);
                return;
            }
        }
        if (type == 5) {
            if (sessionInfo.isGroupChat()) {
                String schema = dynamicInfo.getSchema();
                if (schema == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) schema, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    callback.invoke(null, Boolean.TRUE);
                    return;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = listEmptyList.size();
                for (int i = 0; i < size; i++) {
                    if (((CharSequence) listEmptyList.get(i)).length() > 0) {
                        linkedHashSet.add(listEmptyList.get(i));
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    callback.invoke(null, Boolean.TRUE);
                    return;
                } else {
                    CommonNetApiUtil.LJFF(null, conversationLJII.getConversationId(), linkedHashSet).map(new AFunctionS479S0100000_48((Function1) new ALambdaS897S0100000_13(listEmptyList, (List<? extends IBaseConfig>) 408), 7)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS235S0300000_12(conversationLJII, (Conversation) sessionInfo, (SessionInfo) callback, (Function2<? super AbstractC1722650uou, ? super Boolean, Unit>) 30), 27), new AConsumerS135S0100000_48((Function1) new ALambdaS886S0100000_2(callback, (Function2<? super String, Object, Unit>) 230), 27));
                    return;
                }
            }
            callback.invoke(null, Boolean.FALSE);
            return;
        }
        if (type == 7) {
            if (sessionInfo.isSingleChat()) {
                callback.invoke(new AbstractC2247781Crd(conversationLJII, sessionInfo) { // from class: X.1Crb
                    @Override // X.AbstractC1722650uou
                    public final int LIZIZ() {
                        return R.layout.__res_0x7f0d1b60;
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJII() {
                        RemoteImageView remoteImageView;
                        View view = this.LIZJ;
                        DmtTextView dmtTextView = null;
                        if (view != null) {
                            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nv_res_0x7f0aad93);
                        } else {
                            remoteImageView = null;
                        }
                        this.LJFF = remoteImageView;
                        View view2 = this.LIZJ;
                        if (view2 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nx_res_0x7f0aad95);
                        }
                        this.LJ = dmtTextView;
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIIZ() {
                        Integer numValueOf;
                        LJIIJ();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_from", "top_icon");
                        String singleChatFromUserId = this.LIZIZ.getSingleChatFromUserId();
                        if (singleChatFromUserId == null) {
                            singleChatFromUserId = "";
                        }
                        linkedHashMap.put("author_id", singleChatFromUserId);
                        IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
                        if (singleChatFromUser != null) {
                            numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                        } else {
                            numValueOf = null;
                        }
                        linkedHashMap.put("follow_status", String.valueOf(numValueOf));
                        C1866710yZG.LJFF("show_fan_group_entrance", linkedHashMap);
                    }

                    @Override // X.AbstractC2247781Crd
                    public final View LJ(DynamicAreaUI titleBar) {
                        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
                        return titleBar.addCustomView(R.layout.__res_0x7f0d1b60, -2, 24, 0, 0);
                    }

                    @Override // X.AbstractC2247781Crd
                    public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo2) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(dynamicInfo2, "dynamicInfo");
                        StringBuilder sb = new StringBuilder();
                        sb.append(dynamicInfo2.getSchema());
                        sb.append("&enter_from=private_chat&enter_method=top_icon");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("&follow_status=");
                        IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
                        if (singleChatFromUser != null) {
                            numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb.append(StringBuilderCache.release(sb2));
                        C1726060uuP.LIZIZ(sb.toString(), "fans_group_dynamic_area");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(conversationLJII, sessionInfo);
                        Intrinsics.checkNotNullParameter(conversationLJII, "conversation");
                        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                    }
                }, Boolean.FALSE);
                return;
            } else {
                callback.invoke(null, Boolean.FALSE);
                return;
            }
        }
        if (type != 8 && type != 9) {
            if (type != 4 && type != 6) {
                if (type == 12) {
                    callback.invoke(new AbstractC2247781Crd(conversationLJII, sessionInfo) { // from class: X.1Crb
                        @Override // X.AbstractC1722650uou
                        public final int LIZIZ() {
                            return R.layout.__res_0x7f0d1b60;
                        }

                        @Override // X.AbstractC2247781Crd
                        public final void LJII() {
                            RemoteImageView remoteImageView;
                            View view = this.LIZJ;
                            DmtTextView dmtTextView = null;
                            if (view != null) {
                                remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nv_res_0x7f0aad93);
                            } else {
                                remoteImageView = null;
                            }
                            this.LJFF = remoteImageView;
                            View view2 = this.LIZJ;
                            if (view2 != null) {
                                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nx_res_0x7f0aad95);
                            }
                            this.LJ = dmtTextView;
                        }

                        @Override // X.AbstractC2247781Crd
                        public final void LJIIIZ() {
                            Integer numValueOf;
                            LJIIJ();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("enter_from", "top_icon");
                            String singleChatFromUserId = this.LIZIZ.getSingleChatFromUserId();
                            if (singleChatFromUserId == null) {
                                singleChatFromUserId = "";
                            }
                            linkedHashMap.put("author_id", singleChatFromUserId);
                            IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
                            if (singleChatFromUser != null) {
                                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            linkedHashMap.put("follow_status", String.valueOf(numValueOf));
                            C1866710yZG.LJFF("show_fan_group_entrance", linkedHashMap);
                        }

                        @Override // X.AbstractC2247781Crd
                        public final View LJ(DynamicAreaUI titleBar) {
                            Intrinsics.checkNotNullParameter(titleBar, "titleBar");
                            return titleBar.addCustomView(R.layout.__res_0x7f0d1b60, -2, 24, 0, 0);
                        }

                        @Override // X.AbstractC2247781Crd
                        public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo2) {
                            Integer numValueOf;
                            Intrinsics.checkNotNullParameter(dynamicInfo2, "dynamicInfo");
                            StringBuilder sb = new StringBuilder();
                            sb.append(dynamicInfo2.getSchema());
                            sb.append("&enter_from=private_chat&enter_method=top_icon");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("&follow_status=");
                            IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
                            if (singleChatFromUser != null) {
                                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb.append(StringBuilderCache.release(sb2));
                            C1726060uuP.LIZIZ(sb.toString(), "fans_group_dynamic_area");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(conversationLJII, sessionInfo);
                            Intrinsics.checkNotNullParameter(conversationLJII, "conversation");
                            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                        }
                    }, Boolean.FALSE);
                    return;
                } else {
                    callback.invoke(new AbstractC2247781Crd(conversationLJII, sessionInfo) { // from class: X.1Cri
                        @Override // X.AbstractC1722650uou
                        public final int LIZIZ() {
                            return R.layout.__res_0x7f0d1b60;
                        }

                        @Override // X.AbstractC2247781Crd
                        public final void LJII() {
                            RemoteImageView remoteImageView;
                            View view = this.LIZJ;
                            DmtTextView dmtTextView = null;
                            if (view != null) {
                                remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nv_res_0x7f0aad93);
                            } else {
                                remoteImageView = null;
                            }
                            this.LJFF = remoteImageView;
                            View view2 = this.LIZJ;
                            if (view2 != null) {
                                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nx_res_0x7f0aad95);
                            }
                            this.LJ = dmtTextView;
                        }

                        @Override // X.AbstractC2247781Crd, X.AbstractC1722650uou
                        public final void LIZLLL() {
                            Integer numLJJZ;
                            String schema2;
                            String schema3;
                            String strReplace$default;
                            DynamicAreaInfoResponse dynamicAreaInfoResponse;
                            super.LIZLLL();
                            DynamicAreaInfoResponse dynamicAreaInfoResponse2 = this.LJIIIIZZ;
                            if (dynamicAreaInfoResponse2 != null && (numLJJZ = dynamicAreaInfoResponse2.LJJZ()) != null && numLJJZ.intValue() == 2) {
                                DynamicAreaInfoResponse dynamicAreaInfoResponse3 = this.LJIIIIZZ;
                                if (dynamicAreaInfoResponse3 != null && (schema3 = dynamicAreaInfoResponse3.getSchema()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(schema3, "CONVERSATION_ID", this.LIZIZ.getConversationId(), false, 4, (Object) null)) != null && (dynamicAreaInfoResponse = this.LJIIIIZZ) != null) {
                                    dynamicAreaInfoResponse.setSchema(strReplace$default);
                                }
                                InterfaceC1721890ung miniApp = PlatformAbility.LIZIZ.getMiniApp();
                                DynamicAreaInfoResponse dynamicAreaInfoResponse4 = this.LJIIIIZZ;
                                if (dynamicAreaInfoResponse4 == null || (schema2 = dynamicAreaInfoResponse4.getSchema()) == null) {
                                    schema2 = "";
                                }
                                miniApp.preloadMiniApp(schema2);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(conversationLJII, sessionInfo);
                            Intrinsics.checkNotNullParameter(conversationLJII, "conversation");
                            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                        }
                    }, Boolean.FALSE);
                    return;
                }
            }
            if (sessionInfo.isGroupChat()) {
                callback.invoke(null, Boolean.TRUE);
                return;
            } else {
                callback.invoke(null, Boolean.FALSE);
                return;
            }
        }
        if (sessionInfo.isSingleChat()) {
            callback.invoke(new AbstractC2247781Crd(conversationLJII, sessionInfo) { // from class: X.1Crc
                @Override // X.AbstractC1722650uou
                public final int LIZIZ() {
                    return R.layout.__res_0x7f0d1b60;
                }

                @Override // X.AbstractC2247781Crd
                public final void LJIIIIZZ() {
                    C1866710yZG.LJFF("private_top_function_area_click", this.LJIIIZ);
                }

                @Override // X.AbstractC2247781Crd
                public final void LJIIIZ() {
                    C1866710yZG.LJFF("private_top_function_area_show", this.LJIIIZ);
                }

                @Override // X.AbstractC2247781Crd
                public final void LJII() {
                    RemoteImageView remoteImageView;
                    View view = this.LIZJ;
                    DmtTextView dmtTextView = null;
                    if (view != null) {
                        remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nv_res_0x7f0aad93);
                    } else {
                        remoteImageView = null;
                    }
                    this.LJFF = remoteImageView;
                    View view2 = this.LIZJ;
                    if (view2 != null) {
                        dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nx_res_0x7f0aad95);
                    }
                    this.LJ = dmtTextView;
                }

                @Override // X.AbstractC2247781Crd
                public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo2) {
                    Intrinsics.checkNotNullParameter(dynamicInfo2, "dynamicInfo");
                    C1726060uuP.LIZJ(dynamicInfo2.getSchema(), "fans_group_dynamic_area", "smart_router");
                }

                @Override // X.AbstractC2247781Crd
                public final void LJI(DynamicAreaInfoResponse dynamicAreaInfoResponse) {
                    String str;
                    String strLJJZZI;
                    String conversationId;
                    String enterFromForMob;
                    Integer numLJJZ;
                    String schema2;
                    String queryParameter;
                    String previousPage;
                    HashMap<String, String> map = this.LJIIIZ;
                    String singleChatFromUserId = this.LIZIZ.getSingleChatFromUserId();
                    String str2 = "";
                    if (singleChatFromUserId == null) {
                        singleChatFromUserId = "";
                    }
                    map.put("to_user_id", singleChatFromUserId);
                    List<Long> singleChatFromRoleIds = this.LIZIZ.getSingleChatFromRoleIds();
                    if (singleChatFromRoleIds != null && singleChatFromRoleIds.contains(1002L)) {
                        str = "EAccountS";
                    } else {
                        List<Long> singleChatFromRoleIds2 = this.LIZIZ.getSingleChatFromRoleIds();
                        if (singleChatFromRoleIds2 != null && singleChatFromRoleIds2.contains(1003L)) {
                            str = "EAccountMPlus";
                        } else {
                            str = "EAccount";
                        }
                    }
                    this.LJIIIZ.put("to_role_id", str);
                    this.LJIIIZ.put("is_enterprise", ProfileManager.VERSION);
                    HashMap<String, String> map2 = this.LJIIIZ;
                    if (dynamicAreaInfoResponse == null || (strLJJZZI = dynamicAreaInfoResponse.LJJZZI()) == null) {
                        strLJJZZI = "";
                    }
                    map2.put("show_type", strLJJZZI);
                    HashMap<String, String> map3 = this.LJIIIZ;
                    Conversation conversation = this.LIZ;
                    if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                        conversationId = "";
                    }
                    map3.put("conversation_id", conversationId);
                    HashMap<String, String> map4 = this.LJIIIZ;
                    SessionInfo sessionInfo2 = this.LIZIZ;
                    if (sessionInfo2 == null || (enterFromForMob = sessionInfo2.getEnterFromForMob()) == null) {
                        enterFromForMob = "";
                    }
                    map4.put("enter_from", enterFromForMob);
                    HashMap<String, String> map5 = this.LJIIIZ;
                    SessionInfo sessionInfo3 = this.LIZIZ;
                    if (sessionInfo3 != null && (previousPage = sessionInfo3.getPreviousPage()) != null) {
                        str2 = previousPage;
                    }
                    map5.put("previous_page", str2);
                    if (dynamicAreaInfoResponse != null && (numLJJZ = dynamicAreaInfoResponse.LJJZ()) != null && numLJJZ.intValue() == 2 && (schema2 = dynamicAreaInfoResponse.getSchema()) != null && schema2.length() > 0 && (queryParameter = Uri.parse(schema2).getQueryParameter("microapp_params")) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(queryParameter);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                this.LJIIIZ.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.dyn28.vie3.ent35", "inmp", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(conversationLJII, sessionInfo);
                    Intrinsics.checkNotNullParameter(conversationLJII, "conversation");
                    Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                }
            }, Boolean.FALSE);
        } else {
            callback.invoke(null, Boolean.FALSE);
        }
    }
}
