package Y;

import X.C0XNL;
import X.C1373505Ja;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.InterfaceC1749770vWe;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsOld;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ACListenerS5S1200000_8 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS5S1200000_8 aCListenerS5S1200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S1200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1200000_8.class.getName());
            LIZ$0(aCListenerS5S1200000_8, view);
        }
    }

    public static final void onClick$1(ACListenerS5S1200000_8 aCListenerS5S1200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S1200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1200000_8.class.getName());
            LIZ$1(aCListenerS5S1200000_8, view);
        }
    }

    public static void LIZ$0(ACListenerS5S1200000_8 aCListenerS5S1200000_8, View view) {
        String simpleName;
        String conversationId;
        aCListenerS5S1200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
            Context context = ((TextView) aCListenerS5S1200000_8.l1).getContext();
            Conversation conversation = (Conversation) aCListenerS5S1200000_8.l2;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            interfaceC1749770vWeLJFF.LJIILJJIL(context, conversationId, "group_member_list", aCListenerS5S1200000_8.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1200000_8.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.man.GroupMemberTagHelper$bindActiveStatusTagForGroupMemberList$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_manager_GroupMemberTagHelper$bindActiveStatusTagForGroupMemberList$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS5S1200000_8 aCListenerS5S1200000_8, View view) {
        String simpleName;
        aCListenerS5S1200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (!TextUtils.isEmpty(aCListenerS5S1200000_8.s0)) {
                GroupShareQrCodeParamsOld groupShareQrCodeParamsOld = GroupShareQrCodeParamsOld.INSTANCE;
                SharePackage sharePackage = (SharePackage) aCListenerS5S1200000_8.l1;
                groupShareQrCodeParamsOld.getClass();
                String strLJJIFFI = GroupShareQrCodeParamsOld.LJJIFFI(sharePackage);
                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), ((Activity) aCListenerS5S1200000_8.l2).getString(R.string.__res_0x7f113b34), 0, 8);
                Options.copyToClipboard((Activity) aCListenerS5S1200000_8.l2, strLJJIFFI, "bpea-im_group_detail_group_number_copy");
                String str = C1848800y6N.LIZ;
                String string = ((SharePackage) aCListenerS5S1200000_8.l1).getExtras().getString("conversation_id", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = ((SharePackage) aCListenerS5S1200000_8.l1).getExtras().getString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                C1848800y6N.LJJJZ(string, string2, strLJJIFFI);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1200000_8.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.gr.GroupShareQrCodeParamsOld$getShowView$lambda$2$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_share_group_GroupShareQrCodeParamsOld$getShowView$lambda$2$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S1200000_8(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj2;
        this.l2 = obj;
    }
}
