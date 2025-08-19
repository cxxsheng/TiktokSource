package X;

import X.C0MM6;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveMsgCardSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS177S1100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2396851IlU<T extends C0MM6> extends BasicViewHolder<T> {
    public RemoteImageView M4;
    public DuxTextView N4;
    public DuxTextView O4;
    public DuxTextView P4;
    public View Q4;
    public DmtTextView R4;
    public View S4;
    public RemoteImageView T4;

    public void r4(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    public void t4(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean s4() {
        C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855070yGU.LIZIZ.LJI().LJJIII().getValue();
        if (c1750870vYQ != null) {
            C1855180yGf c1855180yGf = c1750870vYQ.LJ;
            if ((c1750870vYQ == null || !c1750870vYQ.LIZIZ(false)) && c1855180yGf != null && c1855180yGf.LJI() != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2396851IlU(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void q4(C1844510xzS<C0KA0> c1844510xzS) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (c1844510xzS != null && (numValueOf = Integer.valueOf(c1844510xzS.LIZIZ())) != null) {
            if (numValueOf.intValue() == 170013) {
                r4("2147483647");
            } else if (numValueOf.intValue() == 170014) {
                r4("7");
            }
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        if (conversationLJII == null) {
            return;
        }
        String strValueOf = String.valueOf(Z2().getSender());
        String strLJII = C11A6.LJII(conversationLJII);
        String conversationId = conversationLJII.getConversationId();
        if (c1844510xzS != null) {
            numValueOf2 = Integer.valueOf(c1844510xzS.LIZIZ());
        }
        C1855030yGQ.LJFF(strValueOf, strLJII, conversationId, String.valueOf(numValueOf2), false);
    }

    public static void u4(DuxTextView duxTextView, String str) {
        if (str == null) {
            duxTextView.setVisibility(8);
        } else {
            duxTextView.setVisibility(0);
            duxTextView.setText(str);
        }
    }

    public final void p4(String configName, C1854570yFg c1854570yFg) {
        IncentiveContent incentiveContent;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(configName, "configName");
        Map<String, C1854570yFg> map = IncentiveMsgCardSetting.LIZ;
        BaseContent baseContent = this.C1;
        if (baseContent instanceof IncentiveContent) {
            incentiveContent = (IncentiveContent) baseContent;
        } else {
            incentiveContent = null;
        }
        C1854570yFg c1854570yFgLIZ = IncentiveMsgCardSetting.LIZ(incentiveContent, configName, c1854570yFg);
        if (this.u2) {
            DuxTextView duxTextView = this.N4;
            if (duxTextView != null) {
                u4(duxTextView, c1854570yFgLIZ.LJI());
            }
            DuxTextView duxTextView2 = this.O4;
            if (duxTextView2 != null) {
                u4(duxTextView2, c1854570yFgLIZ.LJFF());
            }
            DuxTextView duxTextView3 = this.P4;
            if (duxTextView3 != null) {
                u4(duxTextView3, c1854570yFgLIZ.LJ());
            }
        } else {
            DuxTextView duxTextView4 = this.N4;
            if (duxTextView4 != null) {
                u4(duxTextView4, c1854570yFgLIZ.LIZJ());
            }
            DuxTextView duxTextView5 = this.O4;
            if (duxTextView5 != null) {
                u4(duxTextView5, c1854570yFgLIZ.LIZIZ());
            }
            DuxTextView duxTextView6 = this.P4;
            if (duxTextView6 != null) {
                u4(duxTextView6, c1854570yFgLIZ.LIZ());
            }
        }
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (!IMIncentiveMangoControlSettings.LIZ().LJ()) {
            return;
        }
        if (this.u2) {
            strLIZLLL = c1854570yFgLIZ.LJII();
        } else {
            strLIZLLL = c1854570yFgLIZ.LIZLLL();
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
            DuxTextView duxTextView7 = this.O4;
            if (duxTextView7 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView7, new ALambdaS177S1100000_53((C2396851IlU) this, (C2396851IlU<C0MM6>) strLIZLLL, (String) 0));
            }
            View view = this.S4;
            if (view != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS177S1100000_53((C2396851IlU) this, (C2396851IlU<C0MM6>) strLIZLLL, (String) 1));
            }
            View view2 = this.S4;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextView8 = this.O4;
        if (duxTextView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView8, null);
        }
        View view3 = this.S4;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, null);
        }
        View view4 = this.S4;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[Catch: all -> 0x00f3, TryCatch #1 {all -> 0x00f3, blocks: (B:3:0x0015, B:5:0x0022, B:7:0x0028, B:9:0x002c, B:18:0x0044, B:20:0x004a, B:22:0x004e, B:23:0x0051, B:25:0x0055, B:31:0x0069, B:33:0x006f, B:35:0x0073, B:36:0x0076, B:38:0x007a, B:39:0x007f, B:41:0x0085, B:50:0x00a9, B:49:0x009f, B:51:0x00ac, B:53:0x00b2, B:64:0x00eb, B:63:0x00e1, B:65:0x00ef, B:27:0x005e, B:29:0x0062, B:10:0x0031, B:12:0x0037, B:14:0x003b, B:55:0x00b8, B:57:0x00c0, B:58:0x00c3, B:60:0x00c7, B:61:0x00dc, B:43:0x008b, B:45:0x008f, B:46:0x0098), top: B:72:0x0015, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069 A[Catch: all -> 0x00f3, TryCatch #1 {all -> 0x00f3, blocks: (B:3:0x0015, B:5:0x0022, B:7:0x0028, B:9:0x002c, B:18:0x0044, B:20:0x004a, B:22:0x004e, B:23:0x0051, B:25:0x0055, B:31:0x0069, B:33:0x006f, B:35:0x0073, B:36:0x0076, B:38:0x007a, B:39:0x007f, B:41:0x0085, B:50:0x00a9, B:49:0x009f, B:51:0x00ac, B:53:0x00b2, B:64:0x00eb, B:63:0x00e1, B:65:0x00ef, B:27:0x005e, B:29:0x0062, B:10:0x0031, B:12:0x0037, B:14:0x003b, B:55:0x00b8, B:57:0x00c0, B:58:0x00c3, B:60:0x00c7, B:61:0x00dc, B:43:0x008b, B:45:0x008f, B:46:0x0098), top: B:72:0x0015, inners: #0, #2 }] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r2(T r11, int r12, java.util.List<java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2396851IlU.r2(X.0MM6, int, java.util.List):void");
    }
}
