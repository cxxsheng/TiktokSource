package X;

import Y.ACallableS19S1100000_34;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.HunterPosition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelWith2Row;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ABIMAddAIEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelEntranceEnum;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1722210uoC extends BaseAdapter {
    public final int a;
    public final InputPanelParams b;
    public final List<AbstractC1722200uoB> c;
    public final Map<Integer, C1722190uoA> d;
    public final boolean e;
    public final /* synthetic */ MultiTypeInputPanelWith2Row f;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        ((LinkedHashMap) this.d).clear();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (i >= 0 && i < this.c.size() && this.c.get(i) != null) {
            return this.c.get(i);
        }
        return new Object();
    }

    public final void LIZIZ(int i) {
        AbstractC1722200uoB abstractC1722200uoB;
        String str;
        String str2;
        List<Long> roleIds;
        if (i != this.a) {
            return;
        }
        for (AbstractC1722200uoB abstractC1722200uoB2 : this.c) {
            abstractC1722200uoB2.LJI("show_count_not_click");
            boolean z = abstractC1722200uoB2 instanceof PlatformPlusPanelChannel;
            if (z) {
                abstractC1722200uoB = ((PlatformPlusPanelChannel) abstractC1722200uoB2).LIZLLL;
            } else {
                abstractC1722200uoB = abstractC1722200uoB2;
            }
            if (abstractC1722200uoB != null) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getFeedLiveShare().LJIIIIZZ(abstractC1722200uoB)) {
                    String uid = C0FQE.LIZIZ().getUid();
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", "chat");
                    c1849320y7D.LJJIFFI("anchor_id", uid);
                    c1849320y7D.LJJIFFI("function_type", "co_play_watch");
                    C1866710yZG.LJFF("livesdk_co_play_icon_show", c1849320y7D.builder());
                } else if (platformAbility.getEnterprise().LJJIIJ(abstractC1722200uoB)) {
                    C571090MLg.LJFF(abstractC1722200uoB.LIZ.LIZ, "show_chat_compontent_button");
                } else {
                    String title = "";
                    if (abstractC1722200uoB instanceof C1723780uqj) {
                        String strLIZJ = abstractC1722200uoB.LIZ.LIZJ();
                        String conversationId = abstractC1722200uoB.LIZ.LIZ.getConversationId();
                        if (conversationId == null) {
                            conversationId = "";
                        }
                        String str3 = ((C1723780uqj) abstractC1722200uoB).LJIIJ;
                        if (str3 != null) {
                            title = str3;
                        }
                        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D2.LJJIFFI("enter_from", "chat");
                        c1849320y7D2.LJJIFFI("chat_type", strLIZJ);
                        c1849320y7D2.LJJIFFI("conversation_id", conversationId);
                        c1849320y7D2.LJJIFFI("to_user_id", title);
                        C1866710yZG.LJFF("chat_order_show", c1849320y7D2.builder());
                    } else if (abstractC1722200uoB instanceof C1723770uqi) {
                        String strLIZJ2 = abstractC1722200uoB.LIZ.LIZJ();
                        String conversationId2 = abstractC1722200uoB.LIZ.LIZ.getConversationId();
                        if (conversationId2 == null) {
                            conversationId2 = "";
                        }
                        String str4 = ((C1723770uqi) abstractC1722200uoB).LJIIJ;
                        if (str4 != null) {
                            title = str4;
                        }
                        C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D3.LJJIFFI("enter_from", "chat");
                        c1849320y7D3.LJJIFFI("chat_type", strLIZJ2);
                        c1849320y7D3.LJJIFFI("conversation_id", conversationId2);
                        c1849320y7D3.LJJIFFI("to_user_id", title);
                        C1866710yZG.LJFF("chat_goods_show", c1849320y7D3.builder());
                    } else if (abstractC1722200uoB instanceof C1723930uqy) {
                        C1849320y7D c1849320y7D4 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D4.LJIL(0, "is_coin");
                        c1849320y7D4.LJJIFFI("params_for_activity", "ug_activity");
                        C1866710yZG.LJFF("chat_redpacket_show", c1849320y7D4.builder());
                    } else if (abstractC1722200uoB instanceof C1722290uoK) {
                        String conversationId3 = abstractC1722200uoB.LIZ.LIZ.getConversationId();
                        if (conversationId3 == null) {
                            conversationId3 = "";
                        }
                        String strLIZJ3 = abstractC1722200uoB.LIZ.LIZJ();
                        if (z) {
                            title = ((PlatformPlusPanelChannel) abstractC1722200uoB2).LIZIZ.getTitle();
                        }
                        C1849320y7D c1849320y7D5 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D5.LJJIFFI("merchant_id", "1200007749");
                        c1849320y7D5.LJIL(C1740710vI2.LIZ(), "aid");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Android");
                        sb.append(Build.VERSION.RELEASE);
                        c1849320y7D5.LJJIFFI("os_name", StringBuilderCache.release(sb));
                        c1849320y7D5.LJJIFFI("app_platform", "native");
                        c1849320y7D5.LJJIFFI("params_for_special", "tppp");
                        c1849320y7D5.LJIJJLI(C1740710vI2.LJII(), Constants.EXTRA_KEY_APP_VERSION);
                        c1849320y7D5.LJJIFFI("chat_type", strLIZJ3);
                        c1849320y7D5.LJJIFFI("conversation_id", conversationId3);
                        c1849320y7D5.LJJIFFI("button_name", title);
                        C1866710yZG.LJFF("chat_money_show", c1849320y7D5.builder());
                    } else if (abstractC1722200uoB instanceof C1722260uoH) {
                        Task.call(new ACallableS19S1100000_34(abstractC1722200uoB.LIZ.LIZ, "show_share_person", 4), C1866710yZG.LIZ());
                    } else if (abstractC1722200uoB instanceof C1723860uqr) {
                        C1723990ur4.LIZLLL(abstractC1722200uoB.LIZ.LIZ.getConversationId(), false);
                        platformAbility.getHunter().LJ(HunterPosition.GROUP_CHAINS);
                    } else if ((abstractC1722200uoB instanceof C1722920upL) && ((Boolean) ABIMAddAIEntranceSetting.LIZ.getValue()).booleanValue()) {
                        String conversationId4 = abstractC1722200uoB.LIZ.LIZ.getConversationId();
                        Intrinsics.checkNotNullParameter(conversationId4, "conversationId");
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId4);
                        if (conversationLJII != null) {
                            ArrayList arrayList = (ArrayList) C1722940upN.LIZ;
                            if (!arrayList.contains(conversationLJII.getConversationId())) {
                                str = null;
                                C1722940upN.LIZLLL("group_setting_item_show", conversationLJII, "invite_ai_role_plus_panel", null);
                                String conversationId5 = conversationLJII.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId5, "getConversationId(...)");
                                arrayList.add(conversationId5);
                            }
                        }
                    }
                }
                str = null;
            } else {
                str = null;
            }
            if (z) {
                Integer plusPanelType = ((PlatformPlusPanelChannel) abstractC1722200uoB2).LIZIZ.getPlusPanelType();
                int type = PlusPanelEntranceEnum.GrouponC2B.getType();
                if (plusPanelType != null && plusPanelType.intValue() == type) {
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    Map<String, String> logExtras = this.b.LIZ.getLogExtras();
                    if (logExtras != null) {
                        str = logExtras.get(MiPushMessage.KEY_EXTRA);
                    }
                    C1849320y7D c1849320y7D6 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D6.LJJIFFI("extra_data", str);
                    IMUser singleChatFromUser = this.b.LIZ.getSingleChatFromUser();
                    if (singleChatFromUser != null && (roleIds = singleChatFromUser.getRoleIds()) != null && roleIds.contains(5L)) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    c1849320y7D6.LJJIFFI("is_life_account_chat", str2);
                    c1849320y7D6.LJJIFFI("chat_enter_page", this.b.LIZ.getEnterFromForMob());
                    c1849320y7D6.LJJIFFI("chat_enter_method", this.b.LIZ.getEnterMethodForMob());
                    c1849320y7D6.LJJIFFI("to_user_id", this.b.LIZ.getSingleChatFromUserId());
                    c1849320y7D6.LJI(this.b.LIZ.getSingleChatFromRoleIds(), "peer_role_ids");
                    C1866710yZG.LJFF("chat_menu_groupbuy_show", c1849320y7D6.builder());
                }
            }
        }
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            ((C1722190uoA) it.next()).LIZ();
        }
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Exception {
        Context context;
        int color;
        ScalingUtils.ScaleType scaleType;
        String iconLight;
        int color2;
        C1722190uoA c1722190uoA = (C1722190uoA) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (c1722190uoA != null) {
            return c1722190uoA.LIZ;
        }
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = this.f;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1921, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C1722190uoA c1722190uoA2 = new C1722190uoA(multiTypeInputPanelWith2Row, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            AbstractC1722200uoB channel = this.c.get(i);
            Boolean boolValueOf = Boolean.valueOf(this.e);
            int i2 = this.a;
            Intrinsics.checkNotNullParameter(channel, "channel");
            c1722190uoA2.LJIIIZ = boolValueOf;
            c1722190uoA2.LJIIJ = Integer.valueOf(i2);
            c1722190uoA2.LIZ.setVisibility(0);
            c1722190uoA2.LJIIIIZZ = channel;
            String string = null;
            if (channel instanceof PlatformPlusPanelChannel) {
                PlatformPlusPanelChannel platformPlusPanelChannel = (PlatformPlusPanelChannel) channel;
                DmtTextView tvChannel = c1722190uoA2.LIZLLL;
                Boolean bool = c1722190uoA2.LJIIIZ;
                platformPlusPanelChannel.getClass();
                Intrinsics.checkNotNullParameter(tvChannel, "tvChannel");
                tvChannel.setText(platformPlusPanelChannel.LIZIZ.getTitle());
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    if (C1722330uoO.LIZ) {
                        Context context2 = tvChannel.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        color2 = ImResUtilKt.getColor(context2, R.color.__res_0x7f060f58);
                    } else {
                        Context context3 = tvChannel.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        color2 = ImResUtilKt.getColor(context3, R.color.__res_0x7f060f56);
                    }
                    tvChannel.setTextColor(color2);
                } else {
                    Context context4 = tvChannel.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    tvChannel.setTextColor(ImResUtilKt.getColor(context4, R.color.TextPrimary));
                }
                if (c1722190uoA2.LIZIZ.LIZLLL) {
                    DmtTextView dmtTextView = c1722190uoA2.LIZLLL;
                    Context context5 = dmtTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    dmtTextView.setTextColor(ImResUtilKt.getColor(context5, R.color.TextPrimary));
                }
                int iLIZJ = c1722190uoA2.LJIIJJI.u.LIZJ();
                ViewExtensionKt.LJII(iLIZJ, iLIZJ, c1722190uoA2.LIZJ);
                RemoteImageView ivChannel = c1722190uoA2.LIZJ;
                Intrinsics.checkNotNullParameter(ivChannel, "ivChannel");
                C555440Ljf c555440Ljf = new C555440Ljf(ivChannel);
                Context context6 = ivChannel.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                if (ZoomUtils.LJIIIZ(context6)) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
                }
                c555440Ljf.LIZ.LJJIJIIJIL = scaleType;
                c555440Ljf.LIZ("cause_PlatformPlusPanelChannel");
                if (C1865790yXm.LJIILJJIL()) {
                    iconLight = platformPlusPanelChannel.LIZIZ.getIconDark();
                } else {
                    iconLight = platformPlusPanelChannel.LIZIZ.getIconLight();
                }
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = iconLight;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                int iLIZ = c1722190uoA2.LJIIJJI.u.LIZ();
                ViewExtensionKt.LJII(iLIZ, iLIZ, c1722190uoA2.LJ);
                ViewExtensionKt.LJII(iLIZ, iLIZ, c1722190uoA2.LJFF);
                float fLIZLLL = c1722190uoA2.LJIIJJI.u.LIZLLL();
                if (C568870MCs.LIZ) {
                    if (Intrinsics.areEqual(c1722190uoA2.LJIIIZ, bool2)) {
                        platformPlusPanelChannel.LJIIJJI(fLIZLLL, c1722190uoA2.LJ);
                    } else {
                        platformPlusPanelChannel.LJIIJ(fLIZLLL, c1722190uoA2.LJ);
                    }
                } else {
                    platformPlusPanelChannel.LJIIJ(fLIZLLL, c1722190uoA2.LJ);
                    platformPlusPanelChannel.LJIIJJI(fLIZLLL, c1722190uoA2.LJFF);
                }
                AbstractC1722200uoB abstractC1722200uoB = platformPlusPanelChannel.LIZLLL;
                if (abstractC1722200uoB != null) {
                    abstractC1722200uoB.LIZIZ();
                    if (abstractC1722200uoB instanceof StateableShareChannel) {
                        StateableShareChannel stateableShareChannel = (StateableShareChannel) abstractC1722200uoB;
                        stateableShareChannel.LJIIL = c1722190uoA2.LIZJ;
                        stateableShareChannel.LJIILIIL = c1722190uoA2.LIZLLL;
                    }
                }
            } else {
                int iLIZJ2 = c1722190uoA2.LJIIJJI.u.LIZJ();
                ViewExtensionKt.LJII(iLIZJ2, iLIZJ2, c1722190uoA2.LIZJ);
                c1722190uoA2.LIZJ.setImageResource(channel.LJ());
                float fLIZLLL2 = c1722190uoA2.LJIIJJI.u.LIZLLL();
                int iLIZ2 = c1722190uoA2.LJIIJJI.u.LIZ();
                ViewExtensionKt.LJII(iLIZ2, iLIZ2, c1722190uoA2.LJ);
                ViewExtensionKt.LJII(iLIZ2, iLIZ2, c1722190uoA2.LJFF);
                View view2 = c1722190uoA2.LJFF;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fLIZLLL2, fLIZLLL2, fLIZLLL2, fLIZLLL2, fLIZLLL2, fLIZLLL2, fLIZLLL2, fLIZLLL2}, null, null));
                shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1722190uoA2.LJ.getContext(), R.color.__res_0x7f060eb0));
                view2.setBackground(shapeDrawable);
                if (channel.LJFF() != 0) {
                    c1722190uoA2.LIZLLL.setText(channel.LJFF());
                }
                if (Intrinsics.areEqual(c1722190uoA2.LJIIIZ, Boolean.TRUE)) {
                    if (c1722190uoA2.LIZIZ.LIZLLL) {
                        DmtTextView dmtTextView2 = c1722190uoA2.LIZLLL;
                        Context context7 = dmtTextView2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        dmtTextView2.setTextColor(ImResUtilKt.getColor(context7, R.color.TextPrimary));
                    } else {
                        DmtTextView dmtTextView3 = c1722190uoA2.LIZLLL;
                        if (C1722330uoO.LIZ) {
                            Context context8 = dmtTextView3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                            color = ImResUtilKt.getColor(context8, R.color.__res_0x7f060f58);
                        } else {
                            Context context9 = dmtTextView3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                            color = ImResUtilKt.getColor(context9, R.color.__res_0x7f060f56);
                        }
                        dmtTextView3.setTextColor(color);
                    }
                } else {
                    DmtTextView dmtTextView4 = c1722190uoA2.LIZLLL;
                    Context context10 = dmtTextView4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    dmtTextView4.setTextColor(ImResUtilKt.getColor(context10, R.color.TextPrimary));
                }
                channel.LIZIZ();
            }
            c1722190uoA2.LIZ();
            if (!C568870MCs.LIZ) {
                if (Intrinsics.areEqual(c1722190uoA2.LJIIIZ, Boolean.TRUE)) {
                    c1722190uoA2.LJFF.setVisibility(0);
                } else {
                    c1722190uoA2.LJFF.setVisibility(8);
                }
            }
            View view3 = c1722190uoA2.LIZ;
            CharSequence text = c1722190uoA2.LIZLLL.getText();
            if (text != null) {
                string = text.toString();
            }
            C1435805cv.LIZJ(view3, string);
            this.d.put(Integer.valueOf(i), c1722190uoA2);
            return c1722190uoA2.LIZ;
        }
        throw new Exception("context is null!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1722210uoC(MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row, List<? extends AbstractC1722200uoB> channels, boolean z, int i, InputPanelParams params) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f = multiTypeInputPanelWith2Row;
        this.a = i;
        this.b = params;
        this.c = channels;
        this.d = new LinkedHashMap();
        this.e = z;
    }
}
