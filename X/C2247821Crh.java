package X;

import Y.ACallableS139S0200000_48;
import Y.AContinuationS323S0200000_48;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Crh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247821Crh extends C2247791Cre {
    public View LJIIJJI;
    public C561410LtI LJIIL;
    public boolean LJIILIIL;

    @Override // X.C2247791Cre, X.AbstractC1722650uou
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d1c96;
    }

    @Override // X.C2247791Cre, X.AbstractC2247781Crd
    public final void LJIIIZ() {
        LJIIJ();
    }

    @Override // X.C2247791Cre, X.AbstractC2247781Crd
    public final void LJII() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.LJII();
        View view = this.LIZJ;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oj_res_0x7f0aadaf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r0
      0x003e: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v12 java.lang.String) binds: [B:16:0x003b, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIZILJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r3.LIZIZ
            boolean r0 = r0.isSingleChat()
            java.lang.String r2 = ""
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r3.LIZIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo) r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.getFromUser()
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L3e
        L1e:
            return r2
        L1f:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r3.LIZIZ
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto L1e
            com.bytedance.im.core.model.Conversation r0 = r3.LIZ
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
            if (r0 == 0) goto L1e
            long r0 = r0.getOwner()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L3e
            return r2
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247821Crh.LJIIZILJ():java.lang.String");
    }

    public final void LJIJ() {
        long j;
        ViewGroup.LayoutParams layoutParams;
        View view = this.LJIIJJI;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.LJIIJJI;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            String strLJIIZILJ = LJIIZILJ();
            if (TextUtils.isEmpty(strLJIIZILJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the uid is empty sessionInfo type ");
                sb.append(this.LIZIZ.getChatType());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            if (this.LJIIL == null) {
                AhaUtil.Companion.getClass();
                this.LJIIL = C848150X8w.LIZ();
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            C561410LtI c561410LtI = this.LJIIL;
            if (c561410LtI != null) {
                j = c561410LtI.LIZ;
            } else {
                j = -1;
            }
            c1754050vdYLJ.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_last_shop_view_dot_show_time");
            sb2.append(strLJIIZILJ);
            c1754050vdYLJ.LIZ.storeLong(StringBuilderCache.release(sb2), j);
            DmtTextView dmtTextView = this.LJ;
            if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
                AhaUtil.Companion.getClass();
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(C1865690yXc.LIZ(2.0f), 0, C1865690yXc.LIZ(10.0f), 0);
            }
        }
    }

    @Override // X.C2247791Cre
    public final void LJIILJJIL(HashMap<String, String> extra) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(extra, "extra");
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            text = dmtTextView.getText();
        } else {
            text = null;
        }
        extra.put("notice_name", String.valueOf(text));
    }

    @Override // X.C2247791Cre
    public final void LJIILL(HashMap<String, String> extra) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(extra, "extra");
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            text = dmtTextView.getText();
        } else {
            text = null;
        }
        extra.put("notice_name", String.valueOf(text));
    }

    @Override // X.C2247791Cre, X.AbstractC2247781Crd
    public final void LJIIJJI(final DynamicAreaInfoResponse dynamicInfo) {
        View view;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        StringBuilder sb = new StringBuilder();
        if (this.LJIILIIL) {
            C1918950zvW c1918950zvWLJJLJ = dynamicInfo.LJJLJ();
            if (c1918950zvWLJJLJ != null) {
                strLIZIZ = c1918950zvWLJJLJ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
        } else {
            sb.append(dynamicInfo.getSchema());
        }
        if (this.LIZ.isGroupChat()) {
            sb.append("&entrance_location=fansgroup_icon");
        } else if (this.LIZ.isSingleChat()) {
            sb.append("&entrance_location=private_chat&enter_from=top_icon");
        }
        if (this.LJIILIIL && (view = this.LIZJ) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1Crj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtTextView dmtTextView;
                    C2247821Crh c2247821Crh = this.a;
                    c2247821Crh.LJIILIIL = false;
                    String strLJJZZI = dynamicInfo.LJJZZI();
                    if (!TextUtils.isEmpty(strLJJZZI) && (dmtTextView = c2247821Crh.LJ) != null) {
                        dmtTextView.setText(strLJJZZI);
                    }
                    this.a.LJIJ();
                }
            }, 500L);
        }
        C1726060uuP.LIZIZ(sb.toString(), "fans_group_dynamic_area");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247821Crh(Conversation conversation, SessionInfo sessionInfo) {
        super(conversation, sessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }

    @Override // X.AbstractC2247781Crd, X.AbstractC1722650uou
    public final void LIZ(DynamicAreaUI dynamicAreaUI, DynamicAreaInfoResponse dynamicAreaInfoResponse) {
        super.LIZ(dynamicAreaUI, dynamicAreaInfoResponse);
        Task.call(new ACallableS139S0200000_48(this, dynamicAreaInfoResponse, 8), ImThreadManager.LJFF()).continueWith(new AContinuationS323S0200000_48(dynamicAreaInfoResponse, this, 1), Task.UI_THREAD_EXECUTOR);
    }
}
