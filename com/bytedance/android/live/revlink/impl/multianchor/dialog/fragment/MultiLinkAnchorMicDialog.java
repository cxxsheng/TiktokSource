package com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1678206av;
import X.C170G;
import X.C170X;
import X.C170Z;
import X.C17CZ;
import X.C20868816eh;
import X.C20888316hq;
import X.C20893516ig;
import X.C20897916jO;
import X.C20900016jj;
import X.C20900116jk;
import X.C20901716k0;
import X.C20901916k2;
import X.C20902216k5;
import X.C20903316kG;
import X.C20903816kL;
import X.C20909416lF;
import X.C20913816lx;
import X.C20921316nA;
import X.C20936016pX;
import X.C20951716s4;
import X.C20982016wx;
import X.C20983716xE;
import X.C20986716xi;
import X.C20991216yR;
import X.C20991416yT;
import X.C20991716yW;
import X.C210014170f;
import X.C210078172r;
import X.C21198317qk;
import X.C267190ASk;
import X.C658270Pl8;
import X.C670470QBm;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC20862716di;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20888916hw;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20902416k7;
import X.InterfaceC20912116lg;
import X.InterfaceC20941316qO;
import X.InterfaceC20951616s3;
import X.InterfaceC210019170k;
import X.InterfaceC210020170l;
import Y.ACListenerS39S1100000_43;
import Y.AObjectS104S1100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS55S0110000_43;
import Y.AObjectS6S1110000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerKickOutContent;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileClickPos;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileReportType;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class MultiLinkAnchorMicDialog extends CommonBottomDialog implements InterfaceC210019170k {
    public static final C210014170f Companion = new Object() { // from class: X.170f
    };
    public final DataCenter dataCenter;
    public final C170X enlargeServiceProxy;
    public final C20888316hq handleTextLengthUtil;
    public final String linkerID;
    public C210078172r mPresenter;
    public final String uid;
    public final int windowCount;
    public final int windowFollowState;

    private final String getButtonType(boolean z, boolean z2) {
        return !z ? "" : z2 ? "average" : "enlarge";
    }

    private final boolean supportInterComment() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fa3;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final String getLinkerID() {
        return this.linkerID;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWindowCount() {
        return this.windowCount;
    }

    public final int getWindowFollowState() {
        return this.windowFollowState;
    }

    private final C20901716k0 getAnchorLinkFullEnlargeUtils() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.I2();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C210078172r c210078172r = this.mPresenter;
        if (c210078172r != null) {
            c210078172r.detachView();
        }
    }

    private final void tryQueryUser() {
        C210078172r c210078172r;
        int i = this.windowFollowState;
        int i2 = C20983716xE.LIZIZ;
        if (i == 0 && (c210078172r = this.mPresenter) != null) {
            c210078172r.LJJJJLI(this.uid, new AObjectS332S0100000_43(this, 71));
        }
    }

    public void onFollowOperationSuccess(IFollowPair iFollowPair) {
        dismiss();
    }

    private final String getSource(boolean z) {
        UILayout uILayoutLLLLLJIL;
        if (z) {
            return "connection_info_area";
        }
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

    public void onFollowOperationFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(getContext(), ((ApiServerException) th).getPrompt());
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f11a3b8, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IAnchorLinkUser guestInfo;
        String nickName;
        boolean z;
        boolean z2;
        final boolean z3;
        boolean z4;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final boolean zOJ0;
        int i;
        String strLJJIII;
        int i2;
        String strLJJIII2;
        int i3;
        C20991216yR c20991216yRLJLJLJ;
        C20991416yT c20991416yTLJJIFFI;
        C20991716yW c20991716yWLJIIIIZZ;
        int i4;
        InterfaceC1702406ep<InterfaceC210020170l> interfaceC1702406epZk1;
        InterfaceC210020170l value;
        C20902216k5 c20902216k5LJJIIZ;
        ViewGroup viewGroup;
        int i5;
        int i6;
        ViewGroup viewGroup2;
        int i7;
        LiveMode streamType;
        int i8;
        C20913816lx c20913816lxLJJIII;
        float f;
        C20913816lx c20913816lxLJJIII2;
        C20901716k0 anchorLinkFullEnlargeUtils;
        InterfaceC20872216fF interfaceC20872216fFLJJII;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String nickName2;
        IBaseUser user;
        InterfaceC20941316qO linkUserCenter2;
        super.onCreate(bundle);
        InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
        final C20951716s4 c20951716s4R5 = null;
        if (interfaceC20872216fFLJJII2 != null && (linkUserCenter2 = interfaceC20872216fFLJJII2.getLinkUserCenter()) != null) {
            guestInfo = linkUserCenter2.getGuestInfo(this.uid, null);
        } else {
            guestInfo = null;
        }
        C20888316hq c20888316hq = this.handleTextLengthUtil;
        if (guestInfo == null || (user = guestInfo.getUser()) == null || (nickName = user.getNickName()) == null) {
            nickName = "";
        }
        c20888316hq.getClass();
        final String strLIZ = C20888316hq.LIZ(nickName);
        TextView textView = (TextView) findViewById(R.id._1ah_res_0x7f0ab1d5);
        boolean z8 = false;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11a71b, strLIZ));
        }
        C20901716k0 anchorLinkFullEnlargeUtils2 = getAnchorLinkFullEnlargeUtils();
        if (anchorLinkFullEnlargeUtils2 != null && anchorLinkFullEnlargeUtils2.LIZ(7) && (interfaceC20872216fFLJJII = C20901916k2.LJJII()) != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : onlineUserList) {
                if (C267190ASk.LIZ((IAnchorLinkUser) obj) == IListUserLinkmicContent.IAnchorAuthRole.AnchorAuthRoleOrganizer.ordinal()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                TextView textView2 = (TextView) findViewById(R.id.rn7);
                Object[] objArr = new Object[1];
                IBaseUser user2 = ((IPkLinkUserInfo) arrayList.get(0)).getUser();
                if (user2 != null && (nickName2 = user2.getNickName()) != null) {
                    if (nickName2.length() > 6) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) nickName2.subSequence(0, 5));
                        sb.append("...");
                        nickName2 = StringBuilderCache.release(sb);
                    }
                } else {
                    nickName2 = null;
                }
                objArr[0] = nickName2;
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a70f, objArr));
            }
        }
        C170X c170x = this.enlargeServiceProxy;
        if (c170x != null && c170x.LLLLJI(this.uid)) {
            z = true;
        } else {
            z = false;
        }
        final String source = getSource(z);
        if (C20982016wx.LJ() && (((c20913816lxLJJIII2 = C20901916k2.LJJIII()) != null && c20913816lxLJJIII2.LJFF()) || ((anchorLinkFullEnlargeUtils = getAnchorLinkFullEnlargeUtils()) != null && anchorLinkFullEnlargeUtils.LIZ(7)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (viewGroup2 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4)) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1678206av c1678206av = new C1678206av(context);
            if (z) {
                i7 = R.string.__res_0x7f11a703;
            } else {
                i7 = R.string.__res_0x7f11a706;
            }
            String strLJJIII3 = C1621630sBy.LJJIII(i7);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            c1678206av.setDesc(strLJJIII3);
            IRoom iRoomLIZ = C20986716xi.LIZ();
            if (iRoomLIZ != null) {
                streamType = iRoomLIZ.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.SCREEN_RECORD) {
                i8 = R.drawable.__res_0x7f086f49;
            } else if (z) {
                i8 = R.drawable.__res_0x7f086f4d;
            } else {
                i8 = R.drawable.__res_0x7f086f4e;
            }
            c1678206av.setIcon(i8);
            C20913816lx c20913816lxLJJIII3 = C20901916k2.LJJIII();
            if ((c20913816lxLJJIII3 != null && c20913816lxLJJIII3.LIZIZ()) || ((c20913816lxLJJIII = C20901916k2.LJJIII()) != null && c20913816lxLJJIII.LIZJ())) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            c1678206av.setAlpha(f);
            c1678206av.setOnClick(new AObjectS6S1110000_43(this, z, source, 0));
            viewGroup2.addView(c1678206av);
        }
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null && (c20951716s4R5 = interfaceC20902416k7LJJ.R5()) != null && c20951716s4R5.LJIIJJI()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C170G.LIZ && (c20902216k5LJJIIZ = C20901916k2.LJJIIZ()) != null && c20902216k5LJJIIZ.LIZLLL() && (viewGroup = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4)) != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1678206av c1678206av2 = new C1678206av(context2);
            if (z3) {
                i5 = R.string.__res_0x7f11a71e;
            } else {
                i5 = R.string.__res_0x7f11a716;
            }
            String strLJJIII4 = C1621630sBy.LJJIII(i5);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            c1678206av2.setDesc(strLJJIII4);
            if (z3) {
                i6 = R.drawable.__res_0x7f086f55;
            } else {
                i6 = R.drawable.__res_0x7f086f50;
            }
            c1678206av2.setIcon(i6);
            c1678206av2.setOnClick(new Function0() { // from class: X.170b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MultiLinkAnchorMicDialog.onCreate$lambda$7$lambda$6(c20951716s4R5, z3, this, source);
                }
            });
            viewGroup.addView(c1678206av2);
        }
        C20901716k0 anchorLinkFullEnlargeUtils3 = getAnchorLinkFullEnlargeUtils();
        if (anchorLinkFullEnlargeUtils3 != null && anchorLinkFullEnlargeUtils3.LIZ(7)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 && this.windowCount == 2 && supportInterComment()) {
            InteractCommentDataContext.p.getClass();
            final InteractCommentDataContext interactCommentDataContextLIZ = C170Z.LIZ();
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup3 != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1678206av c1678206av3 = new C1678206av(context3);
                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f119a9d);
                Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                c1678206av3.setDesc(strLJJIII5);
                if (interactCommentDataContextLIZ != null && (interfaceC1702406epZk1 = interactCommentDataContextLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null && value.g0()) {
                    i4 = R.drawable.__res_0x7f086d62;
                } else {
                    i4 = R.drawable.__res_0x7f086d61;
                }
                c1678206av3.setIcon(i4);
                c1678206av3.setOnClick(new Function0() { // from class: X.170c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MultiLinkAnchorMicDialog.onCreate$lambda$12$lambda$11(this.a, interactCommentDataContextLIZ, source);
                    }
                });
                viewGroup3.addView(c1678206av3);
            }
        }
        if (c20951716s4R5 != null && c20951716s4R5.LJI(this.uid, this.linkerID)) {
            z5 = true;
        } else {
            z5 = false;
        }
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null && (c20991416yTLJJIFFI = c20991216yRLJLJLJ.LJJIFFI()) != null && (c20991716yWLJIIIIZZ = c20991416yTLJJIFFI.LJIIIIZZ(this.linkerID)) != null && c20991716yWLJIIIIZZ.LJIIIIZZ) {
            z6 = true;
        } else {
            z6 = false;
        }
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        if (chorusService != null && chorusService.LIZLLL() == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null) {
            zOJ0 = interfaceC20912116lgLJJJJ.OJ0(this.linkerID);
        } else {
            zOJ0 = false;
        }
        int i9 = this.windowFollowState;
        int i10 = C20983716xE.LIZIZ;
        if (i9 != 0) {
            if (i9 == 2) {
                z8 = true;
            }
            ViewGroup viewGroup4 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup4 != null) {
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C1678206av c1678206av4 = new C1678206av(context4);
                if (z8) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a71d);
                } else {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a713);
                }
                Intrinsics.checkNotNull(strLJJIII2);
                c1678206av4.setDesc(strLJJIII2);
                if (z8) {
                    i3 = R.drawable.__res_0x7f086f54;
                } else {
                    i3 = R.drawable.__res_0x7f086f4f;
                }
                c1678206av4.setIcon(i3);
                c1678206av4.setOnClick(new AObjectS6S1110000_43(this, z8, source, 1));
                viewGroup4.addView(c1678206av4);
            }
        }
        ViewGroup viewGroup5 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup5 != null) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            C1678206av c1678206av5 = new C1678206av(context5);
            if (z5 || (this.windowCount == 2 && z7 && z6)) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a720);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a718);
            }
            Intrinsics.checkNotNull(strLJJIII);
            c1678206av5.setDesc(strLJJIII);
            if (zOJ0) {
                i2 = R.drawable.__res_0x7f086f53;
            } else if (z5 || (this.windowCount == 2 && z7 && z6)) {
                i2 = R.drawable.__res_0x7f086f56;
            } else {
                i2 = R.drawable.__res_0x7f086f51;
            }
            c1678206av5.setIcon(i2);
            i = R.id._1ag_res_0x7f0ab1d4;
            final C20951716s4 c20951716s4 = c20951716s4R5;
            c1678206av5.setOnClick(new Function0() { // from class: X.170d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MultiLinkAnchorMicDialog.onCreate$lambda$16$lambda$15(zOJ0, strLIZ, this, z6, z5, z7, c20951716s4, source);
                }
            });
            viewGroup5.addView(c1678206av5);
        } else {
            i = R.id._1ag_res_0x7f0ab1d4;
        }
        ViewGroup viewGroup6 = (ViewGroup) findViewById(i);
        if (viewGroup6 != null) {
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            C1678206av c1678206av6 = new C1678206av(context6);
            String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11a721);
            Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
            c1678206av6.setDesc(strLJJIII6);
            c1678206av6.setIcon(R.drawable.__res_0x7f086f58);
            c1678206av6.setOnClick(new AObjectS104S1100000_43(this, source, 2));
            viewGroup6.addView(c1678206av6);
        }
        if (C20982016wx.LJ() && this.windowCount > 2) {
            View viewFindViewById = findViewById(R.id._1ai_res_0x7f0ab1d6);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS39S1100000_43(this, source, 0));
            }
            View viewFindViewById2 = findViewById(R.id._1ai_res_0x7f0ab1d6);
            if (viewFindViewById2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById2, true);
            }
        }
        C210078172r c210078172r = new C210078172r();
        this.mPresenter = c210078172r;
        c210078172r.LJJJJL(this);
        tryQueryUser();
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIJ(getButtonType(z2, z), this.uid, source);
        }
    }

    public static final Unit onCreate$lambda$18$lambda$17(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, String str) {
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Vg0(multiLinkAnchorMicDialog.uid, UserProfileClickPos.POSITION_LINKED_ANCHOR_MANAGE_SETTING, "anchor_linkmic", UserProfileReportType.DATA_TYPE_CARD_LINKED_ANCHOR, 0);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIIZILJ("profile", multiLinkAnchorMicDialog.uid, str);
        }
        multiLinkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit tryQueryUser$lambda$23$lambda$21$lambda$20(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, boolean z) {
        boolean z2;
        String str;
        C170X c170x = multiLinkAnchorMicDialog.enlargeServiceProxy;
        if (c170x != null && c170x.LLLLJI(multiLinkAnchorMicDialog.uid)) {
            z2 = true;
        } else {
            z2 = false;
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str = "follow_cancel";
            } else {
                str = "follow";
            }
            c20921316nALJIL.LJIIZILJ(str, multiLinkAnchorMicDialog.uid, multiLinkAnchorMicDialog.getSource(z2));
        }
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.r8(multiLinkAnchorMicDialog.uid, !z);
        }
        return Unit.INSTANCE;
    }

    public static final Unit tryQueryUser$lambda$23(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, IBaseUser iBaseUser) {
        boolean zIsFollowing;
        String strLJJIII;
        int i;
        if (iBaseUser != null) {
            zIsFollowing = iBaseUser.isFollowing();
        } else {
            zIsFollowing = false;
        }
        Context context = multiLinkAnchorMicDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1678206av c1678206av = new C1678206av(context);
        if (zIsFollowing) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a71d);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a713);
        }
        Intrinsics.checkNotNull(strLJJIII);
        c1678206av.setDesc(strLJJIII);
        if (zIsFollowing) {
            i = R.drawable.__res_0x7f086f54;
        } else {
            i = R.drawable.__res_0x7f086f4f;
        }
        c1678206av.setIcon(i);
        c1678206av.setOnClick(new AObjectS55S0110000_43(multiLinkAnchorMicDialog, zIsFollowing, 3));
        ViewGroup viewGroup = (ViewGroup) multiLinkAnchorMicDialog.findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            ViewGroup viewGroup2 = (ViewGroup) multiLinkAnchorMicDialog.findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup2 != null) {
                viewGroup2.addView(c1678206av, RangesKt___RangesKt.coerceAtLeast(childCount, 1) - 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$14$lambda$13(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, boolean z, String str) {
        String str2;
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.r8(multiLinkAnchorMicDialog.uid, !z);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str2 = "follow_cancel";
            } else {
                str2 = "follow";
            }
            c20921316nALJIL.LJIIZILJ(str2, multiLinkAnchorMicDialog.uid, str);
        }
        multiLinkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$12$lambda$11(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, InteractCommentDataContext interactCommentDataContext, String str) {
        Map<String, String> mapEmptyMap;
        String str2;
        InterfaceC1616790s4A interfaceC1616790s4A;
        InterfaceC1702406ep<InterfaceC210020170l> interfaceC1702406epZk1;
        InterfaceC210020170l value;
        HashMap map = new HashMap();
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        String str3 = multiLinkAnchorMicDialog.uid;
        if (str3 == null) {
            str3 = "";
        }
        map.put("click_anchor_id", str3);
        if (interactCommentDataContext != null && (interfaceC1702406epZk1 = interactCommentDataContext.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null && value.g0()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_open", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_comment_exchange_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            InteractCommentDataContext.p.getClass();
            InteractCommentDataContext interactCommentDataContextLIZ = C170Z.LIZ();
            if (interactCommentDataContextLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) interactCommentDataContextLIZ.i.LIZ(interactCommentDataContextLIZ, InteractCommentDataContext.q[1])) != null) {
                interfaceC1616790s4A.LIZ(Boolean.TRUE);
            }
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                c20921316nALJIL.LJIIZILJ("comment_exchange", multiLinkAnchorMicDialog.uid, str);
            }
            multiLinkAnchorMicDialog.dismiss();
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onCreate$lambda$19(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, String str, View view) {
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.Ms(multiLinkAnchorMicDialog.uid, ILinkerKickOutContent.KickOutSource.FromOrganizer);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            String str2 = multiLinkAnchorMicDialog.uid;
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
            linkedHashMap.put("to_anchor_id", String.valueOf(str2));
            linkedHashMap.put("connection_anchor_cnt", c20921316nALJIL.LIZIZ());
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_kickout_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        C20921316nA c20921316nALJIL2 = C20901916k2.LJIL();
        if (c20921316nALJIL2 != null) {
            c20921316nALJIL2.LJIIZILJ("out", multiLinkAnchorMicDialog.uid, str);
        }
        multiLinkAnchorMicDialog.dismiss();
    }

    public static final Unit onCreate$lambda$5$lambda$4(MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, boolean z, String str) {
        LiveMode streamType;
        C20913816lx c20913816lxLJJIII;
        C20901716k0 anchorLinkFullEnlargeUtils;
        String str2;
        C20913816lx c20913816lxLJJIII2 = C20901916k2.LJJIII();
        if (c20913816lxLJJIII2 != null && c20913816lxLJJIII2.LIZIZ()) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a722, new Object[0]), 0);
            return Unit.INSTANCE;
        }
        C20913816lx c20913816lxLJJIII3 = C20901916k2.LJJIII();
        if (c20913816lxLJJIII3 != null && c20913816lxLJJIII3.LIZJ()) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a708, new Object[0]), 0);
            return Unit.INSTANCE;
        }
        IRoom iRoomLIZ = C20986716xi.LIZ();
        if (iRoomLIZ != null) {
            streamType = iRoomLIZ.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType == LiveMode.SCREEN_RECORD) {
            C21198317qk.LIZ(R.string.__res_0x7f11b3fe, 0);
            return Unit.INSTANCE;
        }
        if (C20982016wx.LJ() && (((c20913816lxLJJIII = C20901916k2.LJJIII()) != null && c20913816lxLJJIII.LJFF()) || ((anchorLinkFullEnlargeUtils = multiLinkAnchorMicDialog.getAnchorLinkFullEnlargeUtils()) != null && anchorLinkFullEnlargeUtils.LIZ(7)))) {
            C170X c170x = multiLinkAnchorMicDialog.enlargeServiceProxy;
            if (c170x != null) {
                c170x.LLLLII(multiLinkAnchorMicDialog.uid, !z);
            }
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                if (z) {
                    str2 = "average_all";
                } else {
                    str2 = "enlarge_all";
                }
                c20921316nALJIL.LJIIZILJ(str2, multiLinkAnchorMicDialog.uid, str);
            }
            multiLinkAnchorMicDialog.dismiss();
            return Unit.INSTANCE;
        }
        multiLinkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$7$lambda$6(InterfaceC20951616s3 interfaceC20951616s3, boolean z, MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, String str) {
        String str2;
        Map<String, String> mapEmptyMap;
        String strLIZJ;
        String str3;
        String string;
        String str4;
        C20900116jk c20900116jkI;
        InterfaceC20941316qO linkUserCenter;
        C20897916jO c20897916jOYF0;
        String linkAnchorCount;
        if (interfaceC20951616s3 != null) {
            interfaceC20951616s3.LIZJ(!z, C20909416lF.LIZ, false);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20903316kG c20903316kGLJIIIZ = c20921316nALJIL.LJIIIZ();
            if (c20903316kGLJIIIZ != null) {
                mapEmptyMap = c20903316kGLJIIIZ.LJI();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            C20900016jj c20900016jjLJIIJJI = c20921316nALJIL.LJIIJJI();
            String str5 = "";
            if (c20900016jjLJIIJJI == null) {
                strLIZJ = "";
            } else {
                strLIZJ = c20900016jjLJIIJJI.LIZJ();
            }
            linkedHashMap.put("connection_type", strLIZJ);
            InterfaceC20897816jN interfaceC20897816jN = c20921316nALJIL.LIZLLL;
            if (interfaceC20897816jN != null && (c20897916jOYF0 = interfaceC20897816jN.YF0()) != null && (linkAnchorCount = c20897916jOYF0.getLinkAnchorCount()) != null) {
                str5 = linkAnchorCount;
            }
            linkedHashMap.put("anchor_cnt", str5);
            if (z) {
                str3 = "open";
            } else {
                str3 = "close";
            }
            linkedHashMap.put("mute_type", str3);
            InterfaceC20872216fF interfaceC20872216fFLJII = c20921316nALJIL.LJII();
            if (interfaceC20872216fFLJII == null || (linkUserCenter = interfaceC20872216fFLJII.getLinkUserCenter()) == null || (string = Integer.valueOf(linkUserCenter.LLILZ()).toString()) == null) {
                string = "2";
            }
            linkedHashMap.put("anchor_connect_status", string);
            InterfaceC20901816k1 interfaceC20901816k1 = c20921316nALJIL.LIZJ;
            if (interfaceC20901816k1 != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LJI()) {
                str4 = "pk";
            } else {
                str4 = "connection";
            }
            linkedHashMap.put("room_status", str4);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            C20903816kL c20903816kLLJFF = c20921316nALJIL.LJFF();
            if (c20903816kLLJFF != null) {
                c20903816kLLJFF.LIZ(c20936016pX);
            }
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_mute_all_button_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        C20921316nA c20921316nALJIL2 = C20901916k2.LJIL();
        if (c20921316nALJIL2 != null) {
            if (z) {
                str2 = "mute_all_cancel";
            } else {
                str2 = "mute_all";
            }
            c20921316nALJIL2.LJIIZILJ(str2, multiLinkAnchorMicDialog.uid, str);
        }
        multiLinkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAnchorMicDialog(Context context, String str, String linkerID, DataCenter dataCenter, int i, int i2, C170X c170x) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.uid = str;
        this.linkerID = linkerID;
        this.dataCenter = dataCenter;
        this.windowFollowState = i;
        this.windowCount = i2;
        this.enlargeServiceProxy = c170x;
        this.handleTextLengthUtil = new C20888316hq();
    }

    public static final Unit onCreate$lambda$16$lambda$15(boolean z, String str, MultiLinkAnchorMicDialog multiLinkAnchorMicDialog, boolean z2, boolean z3, boolean z4, InterfaceC20951616s3 interfaceC20951616s3, String str2) {
        boolean z5;
        String str3;
        C20951716s4 c20951716s4R5;
        C20951716s4 c20951716s4R52;
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        boolean z6 = false;
        if (chorusService != null && chorusService.LJ()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac69, str), 0);
            return Unit.INSTANCE;
        }
        if (z5 && multiLinkAnchorMicDialog.windowCount == 2) {
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                c20921316nALJIL.LJJIIJ(z2);
            }
            InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
            if (interfaceC20902416k7LJJ != null && (c20951716s4R52 = interfaceC20902416k7LJJ.R5()) != null) {
                c20951716s4R52.LJIIL(multiLinkAnchorMicDialog.uid, true ^ z2, false, z3, z4);
            }
            multiLinkAnchorMicDialog.dismiss();
            return Unit.INSTANCE;
        }
        if (interfaceC20951616s3 != null) {
            interfaceC20951616s3.LJFF(multiLinkAnchorMicDialog.uid, multiLinkAnchorMicDialog.linkerID, !z3, C20909416lF.LIZ, false);
        }
        C20921316nA c20921316nALJIL2 = C20901916k2.LJIL();
        if (c20921316nALJIL2 != null) {
            InterfaceC20902416k7 interfaceC20902416k7LJJ2 = C20901916k2.LJJ();
            if (interfaceC20902416k7LJJ2 != null && (c20951716s4R5 = interfaceC20902416k7LJJ2.R5()) != null && c20951716s4R5.LJI(multiLinkAnchorMicDialog.uid, multiLinkAnchorMicDialog.linkerID)) {
                z6 = true;
            }
            c20921316nALJIL2.LJJIIJ(z6);
        }
        C20921316nA c20921316nALJIL3 = C20901916k2.LJIL();
        if (c20921316nALJIL3 != null) {
            if (z3) {
                str3 = "mute_cancel";
            } else {
                str3 = "mute";
            }
            c20921316nALJIL3.LJIIZILJ(str3, multiLinkAnchorMicDialog.uid, str2);
        }
        multiLinkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }
}
