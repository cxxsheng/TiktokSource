package com.bytedance.android.live.liveinteract.view;

import X.C0BP5;
import X.C0CID;
import X.C0Q6W;
import X.C0Q7B;
import X.C0XNL;
import X.C1621630sBy;
import X.C297820Bf7;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C308770Bwm;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C844503Bo;
import X.InterfaceC1162204Zt;
import X.InterfaceC314510CEk;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PositionNameTv extends AppCompatTextView {
    public static String e = "#33000000";
    public final Context a;
    public final C844503Bo b;
    public boolean c;
    public boolean d;

    public final boolean getViewIsTeamFightMode() {
        return this.c;
    }

    public final boolean LJJIFFI() {
        if (!this.c && !C308770Bwm.LJ()) {
            return false;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (C309430Bxq.LJIILL()) {
            LJJII();
        }
    }

    public final void LJJIIJZLJL() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIJ(10));
        setBackground(gradientDrawable);
    }

    public final void LJJII() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        if (this.a instanceof AppCompatActivity) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                themeManager.LJIILIIL(2, (LifecycleOwner) this.a, this.b);
            }
        }
    }

    public final void LJJIII() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        if (this.a instanceof AppCompatActivity) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                themeManager.LJFF(this.b, 2);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (C309430Bxq.LJIILL() && ((Boolean) C0Q6W.X2.getValue(null, C0Q6W.LIZ[436])).booleanValue()) {
            LJJIII();
        }
    }

    public final void setViewIsTeamFightMode(boolean z) {
        this.c = z;
    }

    public static boolean LJJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        long tagTypeId;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IMicPosTagInfo micPosTagInfo;
        if (iLinkPlayerInfoBridge != null && (micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo()) != null) {
            tagTypeId = micPosTagInfo.getTagTypeId();
        } else {
            tagTypeId = 0;
        }
        if (tagTypeId > 0 || ((interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService()) != null && interfaceC314510CEkDynamicService.n5("adventure"))) {
            return true;
        }
        return false;
    }

    public final void LJJIIJ(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        e = color;
        if (this.d) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIJ(10));
        setBackground(gradientDrawable);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.v.PositionNameTv", "com_bytedance_android_live_liveinteract_view_PositionNameTv_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean LJJI(LinkmicPositionItem linkmicPositionItem) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object next;
        int position;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            Iterator it = onlineUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    int userPositionFlex = ((ILinkPlayerInfoBridge) next).getUserPositionFlex();
                    if (linkmicPositionItem != null) {
                        position = (int) linkmicPositionItem.getPosition();
                    } else {
                        position = -1;
                    }
                    if (userPositionFlex == position) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PositionNameTv(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PositionNameTv(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = C844503Bo.a;
        setPadding(C1621630sBy.LIZJ(2.0f), C1621630sBy.LIZJ(1.0f), C1621630sBy.LIZJ(2.0f), C1621630sBy.LIZJ(1.0f));
        LJJIIJ(e);
        setTextSize(9.0f);
    }

    public final boolean LJIL(ILinkPlayerInfoBridge guestInfo, int i, List<Integer> playModes, boolean z) {
        Integer numLJI;
        String idString;
        IRoom value;
        Intrinsics.checkNotNullParameter(guestInfo, "guestInfo");
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        if (guestInfo.getUser() != null) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                return false;
            }
        }
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII() && guestInfo.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
            if (!C297820Bf7.LIZJ() && !z) {
                return false;
            }
        } else {
            if (C297820Bf7.LIZ() || C297820Bf7.LIZIZ(i, playModes, z, false)) {
                String ownerUserIdString = null;
                if ((!LJJIFFI() || C308510BwM.LJI(null)) && !LJJ(guestInfo) && !C309430Bxq.LJJIJLIJ() && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    Integer numLJI2 = C309430Bxq.LJI();
                    if ((numLJI2 != null && numLJI2.intValue() == 6) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 3)) {
                        IBaseUser user = guestInfo.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                        if (room != null && (value = room.getValue()) != null) {
                            ownerUserIdString = value.getOwnerUserIdString();
                        }
                        if (!Intrinsics.areEqual(idString, ownerUserIdString)) {
                        }
                    }
                    Integer numLJI3 = C309430Bxq.LJI();
                    if (numLJI3 == null || numLJI3.intValue() != 28) {
                        Integer numLJI4 = C309430Bxq.LJI();
                        if (numLJI4 != null && numLJI4.intValue() == 30) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static void LJIJJLI(PositionNameTv positionNameTv, LinkmicPositionItem linkmicPositionItem, boolean z, int i, List playModes, boolean z2) {
        Integer numLJI;
        Integer numLJI2;
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        InteractiveSongContext.x.getClass();
        if (C0CID.LJFF() && LJJI(linkmicPositionItem)) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        if (i == 25) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        if (i == 29) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        if (i == 15) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        boolean z3 = false;
        if (C0BP5.LIZ(0, Integer.valueOf(i))) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII() && linkmicPositionItem != null && linkmicPositionItem.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
            if (!C297820Bf7.LIZJ() && !z2) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
        } else if ((!C297820Bf7.LIZ() && !C297820Bf7.LIZIZ(i, playModes, z2, false)) || linkmicPositionItem == null || ((positionNameTv.LJJIFFI() && !C308510BwM.LJI(null)) || LJJ(null) || i == 7 || i == 110 || (((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 28) || ((numLJI2 = C309430Bxq.LJI()) != null && numLJI2.intValue() == 30)))) {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            return;
        }
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        if (linkmicPositionItem != null && linkmicPositionItem.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
            z3 = true;
        }
        positionNameTv.d = z3;
        if ((z || zIsAdmin) && linkmicPositionItem.getVerifyStatus() == 1) {
            positionNameTv.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d75));
            UtilityKotlinExtentionsKt.LJIL(positionNameTv);
        } else if (!TextUtils.isEmpty(linkmicPositionItem.getActiveName())) {
            positionNameTv.setText(linkmicPositionItem.getActiveName());
            UtilityKotlinExtentionsKt.LJIL(positionNameTv);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
        }
        if (positionNameTv.getVisibility() != 0) {
            return;
        }
        if (positionNameTv.d) {
            positionNameTv.LJJIIJZLJL();
        } else {
            positionNameTv.LJJIIJ(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0180, code lost:
    
        if (r0.intValue() == 30) goto L114;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(com.bytedance.android.live.liveinteract.view.PositionNameTv r5, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r6, boolean r7, int r8, java.util.List r9, boolean r10, int r11) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.view.PositionNameTv.LJIJJ(com.bytedance.android.live.liveinteract.view.PositionNameTv, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, boolean, int, java.util.List, boolean, int):void");
    }
}
