package X;

import Y.ACListenerS5S1400000_34;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712260uY9 {
    public final C0MLN LIZ;
    public final SessionInfo LIZIZ;
    public final BaseContent LIZJ;
    public final Message LIZLLL;
    public boolean LJ;

    public static String LIZ(Integer num) {
        int i = IMEnum.ConversationType.SINGLE_CHAT;
        if (num != null && num.intValue() == i) {
            return "private";
        }
        int i2 = IMEnum.ConversationType.THREAD_CHAT;
        if (num != null && num.intValue() == i2) {
            return "thread";
        }
        return "group";
    }

    public static void LIZJ(final DmtButton dmtButton, String str) {
        C1709880uUJ c1709880uUJ;
        String strLIZ;
        String strLIZ2;
        Map<String, C1709880uUJ> mapLIZ = C1712280uYB.LIZ().LIZ();
        if (mapLIZ != null && (c1709880uUJ = mapLIZ.get(str)) != null && (strLIZ = c1709880uUJ.LIZ()) != null && strLIZ.length() != 0) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                strLIZ2 = c1709880uUJ.LIZIZ();
            } else {
                strLIZ2 = c1709880uUJ.LIZ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) strLIZ2);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(dmtButton.getContext());
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.0WnL
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                    bitmapDrawable.setBounds(dmtButton.getCompoundDrawables()[1].getBounds());
                    dmtButton.setCompoundDrawables(null, bitmapDrawable, null, null);
                }
            });
            dmtButton.setText(c1709880uUJ.LIZJ());
        }
    }

    public C1712260uY9(C0MLN c0mln, SessionInfo sessionInfo, BaseContent baseContent, Message message) {
        this.LIZ = c0mln;
        this.LIZIZ = sessionInfo;
        this.LIZJ = baseContent;
        this.LIZLLL = message;
    }

    public final void LIZIZ(final View view, String str, boolean z, int i, int i2) {
        String conversationId;
        int i3;
        Integer numValueOf;
        String str2;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        String strLJJJI;
        BaseChatPanelComponent.BaseChatLiveData baseChatLiveDataLIZ;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LIZ == null || this.LJ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("copy_partly");
        PopupWindow popupWindowLIZJ = Options.LIZJ(R.layout.__res_0x7f0d1b5c, view.getContext());
        View contentView = popupWindowLIZJ.getContentView();
        int[] inputViewLocation = this.LIZ.getInputViewLocation();
        contentView.measure(0, 0);
        int[] iArrLIZ = Options.LIZ(view, contentView, z, inputViewLocation, new int[]{contentView.getMeasuredWidth(), contentView.getMeasuredHeight()}, ScreenUtils.getScreenWidth(view.getContext()), ScreenUtils.getScreenHeight(view.getContext()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindowLIZJ.getContentView(), R.id.e8q);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.LIZIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtButton");
        DmtButton dmtButton = (DmtButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LIZJ(dmtButton, "copy_partly");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS5S1400000_34(popupWindowLIZJ, str, view, this, conversationLJII, 2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindowLIZJ.getContentView(), R.id.xf1);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        arrayList.add("search_partly");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtButton");
        DmtButton dmtButton2 = (DmtButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LIZJ(dmtButton2, "search_partly");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton2, new ACListenerS5S1400000_34(popupWindowLIZJ, str, view, this, conversationLJII, 1));
        popupWindowLIZJ.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0uYA
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                BaseChatPanelComponent.BaseChatLiveData baseChatLiveDataLIZ2;
                LiveData liveData2;
                this.a.LJ = false;
                Activity activity = ViewUtils.getActivity(view);
                if ((activity instanceof FragmentActivity) && activity != null) {
                    C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(activity);
                    if (c1719280ujTLIZ != null && (baseChatLiveDataLIZ2 = C1719300ujV.LIZ(c1719280ujTLIZ)) != null && (liveData2 = (LiveData) baseChatLiveDataLIZ2.LIZJ.getValue()) != null) {
                        liveData2.setValue(Boolean.FALSE);
                    }
                    ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(activity, ListLogicApi.class, RipsScene.ChatRoom);
                    if (listLogicApi != null) {
                        listLogicApi.updateLongClickWindowState(false);
                    }
                }
            }
        });
        if (z) {
            i3 = 8388661;
        } else {
            i3 = 8388659;
        }
        int iDp2px = iArrLIZ[1];
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int iDp2px2 = UnitUtils.dp2px(75.0d) + iDp2px;
        int i4 = iArr[1];
        int i5 = i + i4;
        if (iDp2px2 < i5) {
            iDp2px = (i5 - UnitUtils.dp2px(75.0d)) - UnitUtils.dp2px(5.0d);
        } else {
            int i6 = i2 + i4;
            if (iDp2px > i6) {
                iDp2px = UnitUtils.dp2px(5.0d) + i6;
            }
        }
        Activity activity = ViewUtils.getActivity(view);
        if ((activity instanceof FragmentActivity) && activity != null) {
            C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(activity);
            if (c1719280ujTLIZ != null && (baseChatLiveDataLIZ = C1719300ujV.LIZ(c1719280ujTLIZ)) != null && (liveData = (LiveData) baseChatLiveDataLIZ.LIZJ.getValue()) != null) {
                liveData.setValue(Boolean.TRUE);
            }
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(activity, ListLogicApi.class, RipsScene.ChatRoom);
            if (listLogicApi != null) {
                listLogicApi.updateLongClickWindowState(true);
            }
        }
        this.LJ = true;
        Map mapLJFF = C576790Md0.LJFF(this.LIZLLL);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (conversationLJII != null) {
            numValueOf = Integer.valueOf(conversationLJII.getConversationType());
        } else {
            numValueOf = null;
        }
        String strLIZ = LIZ(numValueOf);
        if (this.LIZIZ instanceof ShareMergeSession) {
            str2 = "chat_history";
        } else {
            str2 = "chat";
        }
        String strLJI = C1724700usD.LJI(this.LIZJ);
        SessionInfo sessionInfo2 = this.LIZIZ;
        if (sessionInfo2 != null && sessionInfo2.isGroupChat() && conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            strLJJJJ = null;
            if (conversationLJII == null) {
                strLJJLIIIJLLLLLLLZ = null;
                strLJJJI = null;
            }
            C1854550yFe.LJLJLLL(strJoinToString$default, "show", false, "text", strLIZ, "", null, str2, strLJI, strLJJJJ, strLJJLIIIJLLLLLLLZ, strLJJJI, mapLJFF);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindowLIZJ, view, i3, iArrLIZ[0], iDp2px);
            if (!ImAbNewReportExperiment.LIZ() && this.LIZIZ != null && this.LIZLLL != null) {
                C1712110uXu c1712110uXu = new C1712110uXu(this.LIZLLL, this.LIZIZ);
                String iconList = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                Intrinsics.checkNotNullParameter(iconList, "iconList");
                c1712110uXu.LIZJ("button_list", iconList);
                c1712110uXu.report();
                return;
            }
            return;
        }
        strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        C1854550yFe.LJLJLLL(strJoinToString$default, "show", false, "text", strLIZ, "", null, str2, strLJI, strLJJJJ, strLJJLIIIJLLLLLLLZ, strLJJJI, mapLJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindowLIZJ, view, i3, iArrLIZ[0], iDp2px);
        if (!ImAbNewReportExperiment.LIZ()) {
        }
    }
}
