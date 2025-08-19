package com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1621630sBy;
import X.C170X;
import X.C20893516ig;
import X.C20900016jj;
import X.C20901716k0;
import X.C20901916k2;
import X.C20902216k5;
import X.C20903316kG;
import X.C20913816lx;
import X.C20921316nA;
import X.C20936016pX;
import X.C20982016wx;
import X.C210015170g;
import X.C21198317qk;
import X.InterfaceC20867216eR;
import Y.ACListenerS39S1100000_43;
import Y.ACListenerS4S1110000_43;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiLinkSelfAnchorMicDialog extends CommonBottomDialog {
    public static final C210015170g Companion = new Object() { // from class: X.170g
    };
    public final C170X enlargeServiceProxy;
    public final int scene;
    public final String uid;

    private final String getButtonType(boolean z, boolean z2) {
        return !z ? "" : z2 ? "average" : "enlarge";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fa6;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getUid() {
        return this.uid;
    }

    private final boolean canOpenFullLayoutDialog() {
        UILayout uILayoutLIZIZ;
        C20901716k0 c20901716k0LIZJ = C20901916k2.LIZJ();
        if (c20901716k0LIZJ == null || !c20901716k0LIZJ.LIZ(this.scene)) {
            C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
            if (c20902216k5LJJIIZ == null || (uILayoutLIZIZ = c20902216k5LJJIIZ.LIZIZ()) == null) {
                uILayoutLIZIZ = UILayout.Normal;
            }
            if (uILayoutLIZIZ != UILayout.FULL) {
                return false;
            }
        }
        return true;
    }

    private final boolean isOrganizerInLink() {
        if (this.scene == 7) {
            return C20982016wx.LJ();
        }
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJIJJLI()) {
            return C20982016wx.LJ();
        }
        C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL2 != null && c20903316kGLJJJJIZL2.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        boolean z;
        boolean z2;
        boolean z3;
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        String str;
        C20913816lx c20913816lxLJJIII;
        C20913816lx c20913816lxLJJIII2;
        float f;
        View viewFindViewById;
        C20913816lx c20913816lxLJJIII3;
        int i;
        int i2;
        super.onAttachedToWindow();
        C170X c170x = this.enlargeServiceProxy;
        if (c170x != null && c170x.LLLIL(this.uid)) {
            z = true;
        } else {
            z = false;
        }
        C170X c170x2 = this.enlargeServiceProxy;
        if (c170x2 != null && c170x2.LLLLJI(this.uid)) {
            z2 = true;
        } else {
            z2 = false;
        }
        TextView textView = (TextView) findViewById(R.id._0_b_res_0x7f0ab157);
        if (textView != null) {
            if (z) {
                i2 = R.string.__res_0x7f11a704;
            } else {
                i2 = R.string.__res_0x7f11a707;
            }
            textView.setText(C1621630sBy.LJJIII(i2));
        }
        TextView textView2 = (TextView) findViewById(R.id._0_a_res_0x7f0ab156);
        if (textView2 != null) {
            if (z2) {
                i = R.string.__res_0x7f11a703;
            } else {
                i = R.string.__res_0x7f11a706;
            }
            textView2.setText(C1621630sBy.LJJIII(i));
        }
        if (isOrganizerInLink() && (((c20913816lxLJJIII3 = C20901916k2.LJJIII()) != null && c20913816lxLJJIII3.LJFF()) || canOpenFullLayoutDialog())) {
            z3 = true;
            View viewFindViewById2 = findViewById(R.id._0_a_res_0x7f0ab156);
            if (viewFindViewById2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById2, true);
            }
        } else {
            z3 = false;
        }
        boolean zIsSelfBtnValid = isSelfBtnValid(z2);
        if (zIsSelfBtnValid && (viewFindViewById = findViewById(R.id._0_b_res_0x7f0ab157)) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById, true);
        }
        View viewFindViewById3 = findViewById(R.id._0_b_res_0x7f0ab157);
        float f2 = 1.0f;
        if (viewFindViewById3 != null) {
            C20913816lx c20913816lxLJJIII4 = C20901916k2.LJJIII();
            if ((c20913816lxLJJIII4 != null && c20913816lxLJJIII4.LIZIZ()) || ((c20913816lxLJJIII2 = C20901916k2.LJJIII()) != null && c20913816lxLJJIII2.LIZJ())) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            viewFindViewById3.setAlpha(f);
        }
        View viewFindViewById4 = findViewById(R.id._0_a_res_0x7f0ab156);
        if (viewFindViewById4 != null) {
            C20913816lx c20913816lxLJJIII5 = C20901916k2.LJJIII();
            if ((c20913816lxLJJIII5 != null && c20913816lxLJJIII5.LIZIZ()) || ((c20913816lxLJJIII = C20901916k2.LJJIII()) != null && c20913816lxLJJIII.LIZJ())) {
                f2 = 0.4f;
            }
            viewFindViewById4.setAlpha(f2);
        }
        String source = getSource(z, z2);
        View viewFindViewById5 = findViewById(R.id._0_b_res_0x7f0ab157);
        if (viewFindViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS4S1110000_43(this, source, z, 0));
        }
        View viewFindViewById6 = findViewById(R.id._0_a_res_0x7f0ab156);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS4S1110000_43(this, source, z2, 1));
        }
        View viewFindViewById7 = findViewById(R.id._1as_res_0x7f0ab1e0);
        if (viewFindViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, new ACListenerS39S1100000_43(this, source, 1));
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            String selfControlType = getButtonType(zIsSelfBtnValid, z);
            String allControlType = getButtonType(z3, z2);
            Intrinsics.checkNotNullParameter(selfControlType, "selfControlType");
            Intrinsics.checkNotNullParameter(allControlType, "allControlType");
            Intrinsics.checkNotNullParameter(source, "source");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20903316kG c20903316kGLJIIIZ = c20921316nALJIL.LJIIIZ();
            if (c20903316kGLJIIIZ != null) {
                mapEmptyMap = c20903316kGLJIIIZ.LJI();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            C20893516ig c20893516igLJI = c20921316nALJIL.LJI();
            Long lValueOf2 = null;
            if (c20893516igLJI != null) {
                lValueOf = Long.valueOf(c20893516igLJI.LIZ());
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("channel_id", String.valueOf(lValueOf));
            C20903316kG c20903316kGLJIIIZ2 = c20921316nALJIL.LJIIIZ();
            if (c20903316kGLJIIIZ2 != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
            }
            linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
            C20900016jj c20900016jjLJIIJJI = c20921316nALJIL.LJIIJJI();
            if (c20900016jjLJIIJJI != null) {
                c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
            }
            linkedHashMap.put("connection_anchor_cnt", c20921316nALJIL.LIZIZ());
            C20902216k5 c20902216k5LJIIIIZZ = c20921316nALJIL.LJIIIIZZ();
            if (c20902216k5LJIIIIZZ != null && C20902216k5.LJI(c20902216k5LJIIIIZZ)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_manager", str);
            linkedHashMap.put("self_control_type", selfControlType);
            linkedHashMap.put("all_control_type", allControlType);
            linkedHashMap.put("source", source);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_self_manage_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isSelfBtnValid(boolean r7) {
        /*
            r6 = this;
            X.16lx r0 = X.C20901916k2.LJJIII()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L39
            X.16k5 r0 = r0.LJ()
            if (r0 == 0) goto L37
            int r0 = r0.LJIIIZ()
        L12:
            boolean r0 = X.C20913816lx.LIZLLL(r0)
            if (r0 == 0) goto L39
            X.16s7 r3 = X.C20952016s7.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C20952016s7.LJI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20952016s7.LIZIZ
            r0 = 4
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L39
        L30:
            boolean r0 = r6.isOrganizerInLink()
            if (r0 != 0) goto L40
            return r5
        L37:
            r0 = 0
            goto L12
        L39:
            boolean r0 = r6.canOpenFullLayoutDialog()
            if (r0 != 0) goto L30
            return r4
        L40:
            if (r7 == 0) goto L43
            return r4
        L43:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog.isSelfBtnValid(boolean):boolean");
    }

    private final String getSource(boolean z, boolean z2) {
        UILayout uILayoutLLLLLJIL;
        if (!z && !z2) {
            C170X c170x = this.enlargeServiceProxy;
            if (c170x != null) {
                uILayoutLLLLLJIL = c170x.LLLLLJIL();
            } else {
                uILayoutLLLLLJIL = null;
            }
            if (uILayoutLLLLLJIL == UILayout.FULL) {
                return "connection_mini_window";
            }
            return "";
        }
        return "connection_info_area";
    }

    public static final void onAttachedToWindow$lambda$2(String str, MultiLinkSelfAnchorMicDialog multiLinkSelfAnchorMicDialog, View view) {
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIJI("cancel", str);
        }
        multiLinkSelfAnchorMicDialog.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkSelfAnchorMicDialog(Context context, String str, int i, C170X c170x) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.uid = str;
        this.scene = i;
        this.enlargeServiceProxy = c170x;
    }

    public static final void onAttachedToWindow$lambda$1(MultiLinkSelfAnchorMicDialog multiLinkSelfAnchorMicDialog, boolean z, String str, View view) {
        C20913816lx c20913816lxLJJIII;
        String str2;
        C20913816lx c20913816lxLJJIII2 = C20901916k2.LJJIII();
        if (c20913816lxLJJIII2 != null && c20913816lxLJJIII2.LIZIZ()) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a722, new Object[0]), 0);
            multiLinkSelfAnchorMicDialog.dismiss();
            return;
        }
        C20913816lx c20913816lxLJJIII3 = C20901916k2.LJJIII();
        if (c20913816lxLJJIII3 != null && c20913816lxLJJIII3.LIZJ()) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a708, new Object[0]), 0);
            multiLinkSelfAnchorMicDialog.dismiss();
            return;
        }
        if (multiLinkSelfAnchorMicDialog.isOrganizerInLink() && (((c20913816lxLJJIII = C20901916k2.LJJIII()) != null && c20913816lxLJJIII.LJFF()) || multiLinkSelfAnchorMicDialog.canOpenFullLayoutDialog())) {
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                if (z) {
                    str2 = "average_all";
                } else {
                    str2 = "enlarge_all";
                }
                c20921316nALJIL.LJIJI(str2, str);
            }
            C170X c170x = multiLinkSelfAnchorMicDialog.enlargeServiceProxy;
            if (c170x != null) {
                c170x.LLLLII(multiLinkSelfAnchorMicDialog.uid, !z);
            }
            multiLinkSelfAnchorMicDialog.dismiss();
            return;
        }
        multiLinkSelfAnchorMicDialog.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAttachedToWindow$lambda$0(boolean r4, java.lang.String r5, com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog r6, android.view.View r7) {
        /*
            X.16nA r1 = X.C20901916k2.LJIL()
            if (r1 == 0) goto Ld
            if (r4 == 0) goto L2b
            java.lang.String r0 = "average"
        La:
            r1.LJIJI(r0, r5)
        Ld:
            X.16lx r0 = X.C20901916k2.LJJIII()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2e
            boolean r0 = r0.LIZIZ()
            if (r0 != r3) goto L2e
            r1 = 2131863330(0x7f11a722, float:1.9360586E38)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r0 = X.C1419670mwE.LIZIZ(r1, r0)
            X.C21198317qk.LIZIZ(r0, r2)
            r6.dismiss()
            return
        L2b:
            java.lang.String r0 = "enlarge"
            goto La
        L2e:
            X.16lx r0 = X.C20901916k2.LJJIII()
            if (r0 == 0) goto L4a
            boolean r0 = r0.LIZJ()
            if (r0 != r3) goto L4a
            r1 = 2131863306(0x7f11a70a, float:1.9360538E38)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r0 = X.C1419670mwE.LIZIZ(r1, r0)
            X.C21198317qk.LIZIZ(r0, r2)
            r6.dismiss()
            return
        L4a:
            X.170X r1 = r6.enlargeServiceProxy
            if (r1 == 0) goto L5f
            r0 = 0
            boolean r0 = r1.LLLLJI(r0)
            if (r0 != r3) goto L5f
            r0 = 2131863305(0x7f11a709, float:1.9360536E38)
            X.C21198317qk.LIZ(r0, r2)
            r6.dismiss()
            return
        L5f:
            X.16lx r0 = X.C20901916k2.LJJIII()
            if (r0 == 0) goto L9e
            X.16k5 r0 = r0.LJ()
            if (r0 == 0) goto L9c
            int r0 = r0.LJIIIZ()
        L6f:
            boolean r0 = X.C20913816lx.LIZLLL(r0)
            if (r0 == 0) goto L9e
            X.16s7 r3 = X.C20952016s7.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C20952016s7.LJI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20952016s7.LIZIZ
            r0 = 4
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9e
        L8d:
            X.170X r2 = r6.enlargeServiceProxy
            if (r2 == 0) goto L98
            java.lang.String r1 = r6.uid
            r0 = r4 ^ 1
            r2.LLLLLILLIL(r1, r0)
        L98:
            r6.dismiss()
            return
        L9c:
            r0 = 0
            goto L6f
        L9e:
            boolean r0 = r6.canOpenFullLayoutDialog()
            if (r0 != 0) goto L8d
            r6.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog.onAttachedToWindow$lambda$0(boolean, java.lang.String, com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog, android.view.View):void");
    }
}
