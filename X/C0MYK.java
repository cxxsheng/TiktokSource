package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MYK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYK extends BasicViewHolder<C0MYN> {
    public LightInteractiveReplyContent M4;
    public View N4;
    public C0MYQ O4;
    public TextView P4;
    public final AbstractC1714740uc9 Q4;
    public final AdapterController<Message> R4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    public final Bundle o4() {
        boolean z;
        boolean z2;
        Integer withoutPanel;
        LightInteractiveReplyContent lightInteractiveReplyContent = this.M4;
        if (lightInteractiveReplyContent != null && (withoutPanel = lightInteractiveReplyContent.getWithoutPanel()) != null && withoutPanel.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        String commentId = null;
        if (z) {
            return null;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.M4;
        if (lightInteractiveReplyContent2 != null && lightInteractiveReplyContent2.isCommentReply()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (p4()) {
                Bundle bundle = new Bundle();
                LightInteractiveReplyContent lightInteractiveReplyContent3 = this.M4;
                if (lightInteractiveReplyContent3 != null) {
                    commentId = lightInteractiveReplyContent3.getCommentId();
                }
                bundle.putString("cid", commentId);
                bundle.putInt("comment_list_tab", 1);
                return bundle;
            }
            TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0LVB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11443f, 0, 12);
                }
            }, 1000L);
            return null;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent4 = this.M4;
        if (lightInteractiveReplyContent4 == null || lightInteractiveReplyContent4.getType() != 11400) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        PlatformAbility.LIZIZ.getAwemeComment().LJJIIZ();
        bundle2.putInt("comment_list_tab", 2);
        return bundle2;
    }

    public final boolean p4() {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        Integer commentType;
        String commentContent;
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.M4;
        String commentId = null;
        if (lightInteractiveReplyContent2 != null) {
            commentId = lightInteractiveReplyContent2.getCommentId();
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent3 = this.M4;
        if ((lightInteractiveReplyContent3 == null || (commentContent = lightInteractiveReplyContent3.getCommentContent()) == null || commentContent.length() == 0) && (lightInteractiveReplyContent = this.M4) != null && (commentType = lightInteractiveReplyContent.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        String localExtValue = Z2().getLocalExtValue("is_show_comment");
        if (localExtValue == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.s3();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1743720vMt.LIZ(0, context, false);
        this.N4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.view_stub_ref_msg_content);
        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.extra_mention_tips);
        View view = this.N4;
        Intrinsics.checkNotNull(view);
        this.O4 = new C0MYQ(view);
        View view2 = this.N4;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 301));
        }
        View view3 = this.N4;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view3, new View.OnLongClickListener() { // from class: X.051j
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view4) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view4);
                    }
                    OperateMonitor.onLongClick(view4, ViewOnLongClickListenerC13276051j.class.getName());
                    return LIZ(this, view4);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13276051j viewOnLongClickListenerC13276051j, View view4) {
                    boolean zE4;
                    View view5;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13276051j.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.lightInteractive.LightInteractiveReplyViewHolder$initClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_lightInteractive_LightInteractiveReplyViewHolder$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C0MYK c0myk = viewOnLongClickListenerC13276051j.a;
                    ContentViewContainer contentViewContainer = c0myk.x;
                    if (contentViewContainer != null && (view5 = contentViewContainer.LIZ) != null) {
                        zE4 = c0myk.e4(view5);
                    } else {
                        zE4 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zE4);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        View view4 = this.N4;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b3)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.height = DuxUnitExtensionKt.LIZJ(context2, 122);
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams.width = (int) DuxUnitExtensionKt.LIZIZ(context3, 91.5f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.R4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MYO
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0237  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r21, int r22, java.util.List r23) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MYK.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
