package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS46S2200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747290vSe extends BasicViewHolder<C1704460uLZ> {
    public SimpleDraweeView M4;
    public TextView N4;
    public TextView O4;
    public TextView P4;
    public View Q4;
    public final C1747320vSh R4;
    public double S4;
    public String T4;
    public final InterceptTouchLinearLayout U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1754270vdu.LJII().LJFF(this.S4, this.T4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r33);
        this.M4 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mtd);
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_title);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yb6);
        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1lv_res_0x7f0ab39c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.U4;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1747290vSe(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.R4 = (C1747320vSh) InjectionViewModelKt.LIZJ(this, "text_push_guide_manager");
        this.T4 = "";
        this.U4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C558280LoF.LJFF(msg.getConversationId()) && !isWallpaperFinalSet()) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        if (z) {
            View view = this.Q4;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_wallpaper_noalpha_12dp);
            }
            if (!zIsNightMode) {
                TextView textView = this.P4;
                if (textView != null) {
                    textView.setBackgroundResource(R.drawable.im_btn_bgcard2_8dp);
                    return;
                }
                return;
            }
            TextView textView2 = this.P4;
            if (textView2 == null) {
                return;
            }
            textView2.setBackgroundResource(R.drawable.im_btn_bgtertiary2_8dp);
            return;
        }
        View view2 = this.Q4;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.im_bginput_corners_12dp);
        }
        TextView textView3 = this.P4;
        if (textView3 == null) {
            return;
        }
        textView3.setBackgroundResource(R.drawable.im_btn_bgtertiary2_8dp);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.P3(message, baseContent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        double dDoubleValue;
        boolean z;
        Drawable drawableLIZIZ;
        String pushActionV2;
        String pushContentV2;
        String pushTitleV2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        final TextPushGuideContent textPushGuideContent = (TextPushGuideContent) item.LIZIZ;
        if (textPushGuideContent != null) {
            Double groupId = textPushGuideContent.getGroupId();
            if (groupId != null) {
                dDoubleValue = groupId.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            this.S4 = dDoubleValue;
            String ruleId = textPushGuideContent.getRuleId();
            final String str = "";
            if (ruleId == null) {
                ruleId = "";
            }
            this.T4 = ruleId;
            String pushTitleV22 = textPushGuideContent.getPushTitleV2();
            if (pushTitleV22 != null && pushTitleV22.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            TextView textView = this.N4;
            if (textView != null) {
                if (z || (pushTitleV2 = textPushGuideContent.getPushTitleV2()) == null) {
                    pushTitleV2 = ImReplyFriendsPushExp.LIZ().LJIIIIZZ();
                }
                textView.setText(pushTitleV2);
            }
            TextView textView2 = this.O4;
            if (textView2 != null) {
                if (z || (pushContentV2 = textPushGuideContent.getPushContentV2()) == null) {
                    pushContentV2 = ImReplyFriendsPushExp.LIZ().LJII();
                }
                textView2.setText(pushContentV2);
            }
            TextView textView3 = this.P4;
            if (textView3 != null) {
                if (z || (pushActionV2 = textPushGuideContent.getPushActionV2()) == null) {
                    pushActionV2 = ImReplyFriendsPushExp.LIZ().LJI();
                }
                textView3.setText(pushActionV2);
            }
            String noticeUrlV2 = textPushGuideContent.getNoticeUrlV2();
            Drawable drawable = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.__res_0x7f082b28);
            if (drawable != null) {
                drawableLIZIZ = C0MYV.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF168EF9"), drawable);
            } else {
                drawableLIZIZ = null;
            }
            if (noticeUrlV2 != null && noticeUrlV2.length() != 0) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = noticeUrlV2;
                frescoLoadParams.LJJIIZ = drawableLIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cause_");
                sb.append(C1747290vSe.class.getSimpleName());
                sb.append('\"');
                c555440Ljf.LIZ(StringBuilderCache.release(sb));
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                SimpleDraweeView simpleDraweeView = this.M4;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setImageDrawable(drawableLIZIZ);
                }
            }
            String extraStr = textPushGuideContent.getExtraStr();
            if (extraStr != null) {
                str = extraStr;
            }
            final String pushUiCompatContent = textPushGuideContent.getPushUiCompatContent();
            C1720800ulv.LIZIZ(this.P4);
            final TextView textView4 = this.P4;
            if (textView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new View.OnClickListener() { // from class: X.0vSO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1747130vSO.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1747130vSO viewOnClickListenerC1747130vSO, View view) {
                        String simpleName;
                        if (!NoDoubleClickUtils.isDoubleClick(textView4)) {
                            C1747110vSM c1747110vSM = new C1747110vSM();
                            AFLambdaS365S0000000_12.get$arr$(400);
                            c1747110vSM.LIZ = new ALambdaS46S2200000_34(pushUiCompatContent, textPushGuideContent, this, str, 1);
                            DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1747130vSO.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.pus.TextPushGuideViewHolderV2$bindCommon$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_push_TextPushGuideViewHolderV2$bindCommon$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
