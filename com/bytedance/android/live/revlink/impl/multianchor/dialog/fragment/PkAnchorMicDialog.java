package com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1478810oTc;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1621630sBy;
import X.C1678206av;
import X.C170X;
import X.C170Z;
import X.C17G4;
import X.C20868816eh;
import X.C20888316hq;
import X.C20901716k0;
import X.C20901916k2;
import X.C20903316kG;
import X.C20921316nA;
import X.C20936016pX;
import X.C20983716xE;
import X.C20991216yR;
import X.C20991416yT;
import X.C20991716yW;
import X.C210016170h;
import X.C210078172r;
import X.C210241178y;
import X.C21198317qk;
import X.C267190ASk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC20862716di;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20888916hw;
import X.InterfaceC20912116lg;
import X.InterfaceC20941316qO;
import X.InterfaceC210019170k;
import X.InterfaceC210020170l;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS55S0110000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.PkAnchorMicDialog;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileClickPos;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileReportType;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class PkAnchorMicDialog extends CommonBottomDialog implements InterfaceC210019170k {
    public static final C210016170h Companion = new Object() { // from class: X.170h
    };
    public final C170X enlargeServiceProxy;
    public final C210241178y followHelper;
    public final C20888316hq handleTextLengthUtil;
    public final String linkerID;
    public C210078172r mPresenter;
    public final IRoom room;
    public final Function1<Boolean, Unit> setMute;
    public final String uid;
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

    public final String getLinkerID() {
        return this.linkerID;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final Function1<Boolean, Unit> getSetMute() {
        return this.setMute;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWindowFollowState() {
        return this.windowFollowState;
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
            c210078172r.LJJJJLI(this.uid, new AObjectS332S0100000_43(this, 77));
        }
    }

    public void onFollowOperationSuccess(IFollowPair iFollowPair) {
        dismiss();
    }

    public void onFollowOperationFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(getContext(), ((ApiServerException) th).getPrompt());
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f11a3b8, 0);
        }
    }

    public static final Unit onCreate$lambda$16$lambda$15(PkAnchorMicDialog pkAnchorMicDialog) {
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Vg0(pkAnchorMicDialog.uid, UserProfileClickPos.POSITION_LINKED_ANCHOR_MANAGE_SETTING, "anchor_linkmic", UserProfileReportType.DATA_TYPE_CARD_LINKED_ANCHOR, 0);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIIZILJ("profile", pkAnchorMicDialog.uid, "");
        }
        pkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IAnchorLinkUser guestInfo;
        String nickName;
        boolean z;
        boolean z2;
        final boolean z3;
        boolean zIsLiveTypeAudio;
        final boolean z4;
        String strLJJIII;
        int i;
        String strLJJIII2;
        int i2;
        C20991216yR c20991216yRLJLJLJ;
        C20991416yT c20991416yTLJJIFFI;
        C20991716yW c20991716yWLJIIIIZZ;
        int i3;
        InterfaceC1702406ep<InterfaceC210020170l> interfaceC1702406epZk1;
        InterfaceC210020170l value;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        ViewGroup viewGroup;
        int i4;
        int i5;
        C20901716k0 c20901716k0LIZJ;
        InterfaceC20872216fF interfaceC20872216fFLJJII;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String nickName2;
        IBaseUser user;
        InterfaceC20941316qO linkUserCenter2;
        super.onCreate(bundle);
        InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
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
        boolean z5 = false;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11a71b, strLIZ));
        }
        C20901716k0 c20901716k0LIZJ2 = C20901916k2.LIZJ();
        if (c20901716k0LIZJ2 != null && c20901716k0LIZJ2.LIZ(1) && (interfaceC20872216fFLJJII = C20901916k2.LJJII()) != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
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
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJFF() && (c20901716k0LIZJ = C20901916k2.LIZJ()) != null && c20901716k0LIZJ.LIZ(1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && interfaceC20912116lgLJJJJ.OJ0(this.linkerID)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && (viewGroup = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4)) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1678206av c1678206av = new C1678206av(context);
            if (z) {
                i4 = R.string.__res_0x7f11a703;
            } else {
                i4 = R.string.__res_0x7f11a706;
            }
            String strLJJIII3 = C1621630sBy.LJJIII(i4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            c1678206av.setDesc(strLJJIII3);
            if (z) {
                i5 = R.drawable.__res_0x7f086f4d;
            } else {
                i5 = R.drawable.__res_0x7f086f4e;
            }
            c1678206av.setIcon(i5);
            c1678206av.setOnClick(new AObjectS55S0110000_43(this, z, 0));
            viewGroup.addView(c1678206av);
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value2 = room.getValue()) != null) {
            zIsLiveTypeAudio = value2.isLiveTypeAudio();
        } else {
            zIsLiveTypeAudio = false;
        }
        C20901716k0 c20901716k0LIZJ3 = C20901916k2.LIZJ();
        if (((c20901716k0LIZJ3 != null && c20901716k0LIZJ3.LIZ(1)) || zIsLiveTypeAudio) && supportInterComment()) {
            InteractCommentDataContext.p.getClass();
            InteractCommentDataContext interactCommentDataContextLIZ = C170Z.LIZ();
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup2 != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1678206av c1678206av2 = new C1678206av(context2);
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119a9d);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                c1678206av2.setDesc(strLJJIII4);
                if (interactCommentDataContextLIZ != null && (interfaceC1702406epZk1 = interactCommentDataContextLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null && value.g0()) {
                    i3 = R.drawable.__res_0x7f086d62;
                } else {
                    i3 = R.drawable.__res_0x7f086d61;
                }
                c1678206av2.setIcon(i3);
                c1678206av2.setOnClick(new AObjectS345S0200000_43(this, interactCommentDataContextLIZ, 6));
                viewGroup2.addView(c1678206av2);
            }
        }
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null && (c20991416yTLJJIFFI = c20991216yRLJLJLJ.LJJIFFI()) != null && (c20991716yWLJIIIIZZ = c20991416yTLJJIFFI.LJIIIIZZ(this.linkerID)) != null && c20991716yWLJIIIIZZ.LJFF) {
            z4 = true;
        } else {
            z4 = false;
        }
        int i6 = this.windowFollowState;
        int i7 = C20983716xE.LIZIZ;
        if (i6 != 0) {
            if (i6 == 2) {
                z5 = true;
            }
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup3 != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1678206av c1678206av3 = new C1678206av(context3);
                if (z5) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a71d);
                } else {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a713);
                }
                Intrinsics.checkNotNull(strLJJIII2);
                c1678206av3.setDesc(strLJJIII2);
                if (z5) {
                    i2 = R.drawable.__res_0x7f086f54;
                } else {
                    i2 = R.drawable.__res_0x7f086f4f;
                }
                c1678206av3.setIcon(i2);
                c1678206av3.setOnClick(new AObjectS55S0110000_43(this, z5, 1));
                viewGroup3.addView(c1678206av3);
            }
        }
        ViewGroup viewGroup4 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup4 != null) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            C1678206av c1678206av4 = new C1678206av(context4);
            if (z4) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a720);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a718);
            }
            Intrinsics.checkNotNull(strLJJIII);
            c1678206av4.setDesc(strLJJIII);
            if (z3) {
                i = R.drawable.__res_0x7f086f53;
            } else if (z4) {
                i = R.drawable.__res_0x7f086f56;
            } else {
                i = R.drawable.__res_0x7f086f51;
            }
            c1678206av4.setIcon(i);
            c1678206av4.setOnClick(new Function0() { // from class: X.170e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PkAnchorMicDialog.onCreate$lambda$14$lambda$13(z3, strLIZ, this, z4);
                }
            });
            viewGroup4.addView(c1678206av4);
        }
        ViewGroup viewGroup5 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup5 != null) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            C1678206av c1678206av5 = new C1678206av(context5);
            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a721);
            Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
            c1678206av5.setDesc(strLJJIII5);
            c1678206av5.setIcon(R.drawable.__res_0x7f086f58);
            c1678206av5.setOnClick(new AObjectS521S0100000_43(this, 88));
            viewGroup5.addView(c1678206av5);
        }
        C210078172r c210078172r = new C210078172r();
        this.mPresenter = c210078172r;
        c210078172r.LJJJJL(this);
        tryQueryUser();
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIJ(getButtonType(z2, z), this.uid, "");
        }
    }

    public static final Unit tryQueryUser$lambda$20$lambda$18$lambda$17(boolean z, PkAnchorMicDialog pkAnchorMicDialog) {
        String str;
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str = "follow_cancel";
            } else {
                str = "follow";
            }
            c20921316nALJIL.LJIIZILJ(str, pkAnchorMicDialog.uid, "");
        }
        pkAnchorMicDialog.followHelper.LIZ(pkAnchorMicDialog.uid, !z);
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$12$lambda$11(PkAnchorMicDialog pkAnchorMicDialog, boolean z) {
        String str;
        pkAnchorMicDialog.followHelper.LIZ(pkAnchorMicDialog.uid, !z);
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str = "follow_cancel";
            } else {
                str = "follow";
            }
            c20921316nALJIL.LJIIZILJ(str, pkAnchorMicDialog.uid, "");
        }
        pkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$5$lambda$4(PkAnchorMicDialog pkAnchorMicDialog, boolean z) {
        C20901716k0 c20901716k0LIZJ;
        String str;
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJFF() && (c20901716k0LIZJ = C20901916k2.LIZJ()) != null && c20901716k0LIZJ.LIZ(1)) {
            C170X c170x = pkAnchorMicDialog.enlargeServiceProxy;
            if (c170x != null) {
                c170x.LLLLII(pkAnchorMicDialog.uid, !z);
            }
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                if (z) {
                    str = "average_all";
                } else {
                    str = "enlarge_all";
                }
                c20921316nALJIL.LJIIZILJ(str, pkAnchorMicDialog.uid, "");
            }
            pkAnchorMicDialog.dismiss();
            return Unit.INSTANCE;
        }
        pkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit tryQueryUser$lambda$20(PkAnchorMicDialog pkAnchorMicDialog, IBaseUser iBaseUser) {
        boolean zIsFollowing;
        String strLJJIII;
        int i;
        if (iBaseUser != null) {
            zIsFollowing = iBaseUser.isFollowing();
        } else {
            zIsFollowing = false;
        }
        Context context = pkAnchorMicDialog.getContext();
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
        c1678206av.setOnClick(new AObjectS55S0110000_43(pkAnchorMicDialog, zIsFollowing, 2));
        ViewGroup viewGroup = (ViewGroup) pkAnchorMicDialog.findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            ViewGroup viewGroup2 = (ViewGroup) pkAnchorMicDialog.findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup2 != null) {
                viewGroup2.addView(c1678206av, RangesKt___RangesKt.coerceAtLeast(childCount, 1) - 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$10$lambda$9(PkAnchorMicDialog pkAnchorMicDialog, InteractCommentDataContext interactCommentDataContext) {
        Map<String, String> mapEmptyMap;
        String str;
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
        String str2 = pkAnchorMicDialog.uid;
        if (str2 == null) {
            str2 = "";
        }
        map.put("click_anchor_id", str2);
        if (interactCommentDataContext != null && (interfaceC1702406epZk1 = interactCommentDataContext.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null && value.g0()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_open", str);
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
            pkAnchorMicDialog.dismiss();
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Unit onCreate$lambda$14$lambda$13(boolean z, String str, PkAnchorMicDialog pkAnchorMicDialog, boolean z2) {
        String str2;
        if (z) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac69, str), 0);
            return Unit.INSTANCE;
        }
        pkAnchorMicDialog.setMute.invoke(Boolean.valueOf(!z2));
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z2) {
                str2 = "mute_cancel";
            } else {
                str2 = "mute";
            }
            c20921316nALJIL.LJIIZILJ(str2, pkAnchorMicDialog.uid, "");
        }
        pkAnchorMicDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PkAnchorMicDialog(Context context, String str, String linkerID, IRoom iRoom, int i, Function1<? super Boolean, Unit> setMute, C170X c170x) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(setMute, "setMute");
        this.uid = str;
        this.linkerID = linkerID;
        this.room = iRoom;
        this.windowFollowState = i;
        this.setMute = setMute;
        this.enlargeServiceProxy = c170x;
        this.followHelper = new C210241178y(context);
        this.handleTextLengthUtil = new C20888316hq();
    }
}
