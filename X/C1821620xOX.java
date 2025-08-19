package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821620xOX extends MemberInfoDisplayView {
    public final List<C1821510xOM> s;

    /* renamed from: t, reason: collision with root package name */
    public final XrRoomInfo f3766t;
    public final InterfaceC1822240xPX u;
    public Map<Integer, View> v;

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public final void LJ() {
    }

    public final InterfaceC1822240xPX getCallback() {
        return this.u;
    }

    public final List<C1821510xOM> getMemberList() {
        return this.s;
    }

    public final XrRoomInfo getRoomInfo() {
        return this.f3766t;
    }

    static {
        new Object() { // from class: X.0xKh
        };
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getAvatarContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.bcf);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getDisplayContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.qpa);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getTextureContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public int getUserAvatarSize() {
        return C1814130xCS.LIZ(56).intValue();
    }

    public final void LJIILIIL() {
        Long lValueOf;
        boolean z;
        CameraState cameraState;
        boolean z2;
        C1821510xOM currentModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFloatWindowView, uid=");
        C1821510xOM currentModel2 = getCurrentModel();
        CameraState cameraState2 = null;
        if (currentModel2 != null) {
            lValueOf = Long.valueOf(currentModel2.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", visiable = ");
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", currentModel?.cameraState = ");
        C1821510xOM currentModel3 = getCurrentModel();
        if (currentModel3 != null) {
            cameraState = currentModel3.LJFF;
        } else {
            cameraState = null;
        }
        sb.append(cameraState);
        sb.append(", currentModel?.textureView = ");
        C1821510xOM currentModel4 = getCurrentModel();
        if (currentModel4 != null && currentModel4.LIZJ != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(z2);
        StringBuilderCache.release(sb);
        if (getVisibility() != 0) {
            return;
        }
        C1821510xOM currentModel5 = getCurrentModel();
        if (currentModel5 != null) {
            cameraState2 = currentModel5.LJFF;
        }
        if (cameraState2 == CameraState.OPEN && (currentModel = getCurrentModel()) != null && currentModel.LIZJ != null) {
            if (this.s.size() == 2) {
                LJIIL(true, true);
                this.u.LIZJ(true);
                return;
            } else {
                LJIIL(true, false);
                this.u.LIZJ(false);
                return;
            }
        }
        LJIIL(false, false);
        this.u.LIZJ(false);
    }

    public final void LJIIIZ() {
        CameraState cameraState;
        boolean z;
        boolean z2;
        C1828450xZY c1828450xZY;
        View viewLJIIIIZZ;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCameraState, currentModel = ");
        sb.append(getCurrentModel());
        sb.append(", cameraState is open?: ");
        C1821510xOM currentModel = getCurrentModel();
        BizInfo bizInfoLIZJ = null;
        if (currentModel != null) {
            cameraState = currentModel.LJFF;
        } else {
            cameraState = null;
        }
        CameraState cameraState2 = CameraState.OPEN;
        boolean z3 = true;
        if (cameraState == cameraState2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", this.visible = ");
        sb.append(getVisibility());
        sb.append("bizInfo=");
        if (xrRoomInfoLIZ != null && (serverRoom = xrRoomInfoLIZ.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
            bizInfoLIZJ = roomMetaData.LIZJ();
        }
        sb.append(bizInfoLIZJ);
        StringBuilderCache.release(sb);
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null) {
            if (currentModel2.LJFF == cameraState2 && (c1828450xZY = currentModel2.LIZJ) != null) {
                try {
                    try {
                        C1822360xPj.LIZ(c1828450xZY);
                        c1828450xZY.setVisibility(0);
                        c1828450xZY.setAlpha(1.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                        ((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).addView(c1828450xZY, 0, new ViewGroup.LayoutParams(-1, -1));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.xrv", "chcamsta1", "java/lang/Exception", ProfileManager.VERSION);
                        c1828450xZY.setVisibility(0);
                        c1828450xZY.setAlpha(1.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                        ((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).addView(c1828450xZY, 0, new ViewGroup.LayoutParams(-1, -1));
                        if (LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                            if (LJIIIIZZ(R.id.bcf).getVisibility() == 0 && LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                                viewLJIIIIZZ = LJIIIIZZ(R.id.bcf);
                            }
                        }
                    }
                    if (LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                        if (LJIIIIZZ(R.id.bcf).getVisibility() == 0 && LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                            viewLJIIIIZZ = LJIIIIZZ(R.id.bcf);
                            viewLJIIIIZZ.setVisibility(8);
                        }
                        return;
                    }
                    LJIIJJI(LJIIIIZZ(R.id.bcf), LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                    return;
                } catch (Throwable th) {
                    c1828450xZY.setVisibility(0);
                    c1828450xZY.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                    ((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).addView(c1828450xZY, 0, new ViewGroup.LayoutParams(-1, -1));
                    if (LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                        if (LJIIIIZZ(R.id.bcf).getVisibility() == 0 && LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                            LJIIIIZZ(R.id.bcf).setVisibility(8);
                        }
                        throw th;
                    }
                    LJIIJJI(LJIIIIZZ(R.id.bcf), LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                    throw th;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCameraState, avatarContainer =");
            if (LJIIIIZZ(R.id.bcf).getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            sb2.append(", textureContainer = ");
            if (LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() != 0) {
                z3 = false;
            }
            sb2.append(z3);
            StringBuilderCache.release(sb2);
            if (LJIIIIZZ(R.id.bcf).getVisibility() != 0 && LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                LJIIJJI(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a), LJIIIIZZ(R.id.bcf));
            } else if (LJIIIIZZ(R.id.bcf).getVisibility() == 0 && LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getVisibility() == 0) {
                LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    public final View LJIIIIZZ(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.xrv", "com_bytedance_android_xr_group_commonpreview_XrVoipFloatWindowMemberInfoDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout
    public void setCornerRadius(float f) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCornerRadius, uid = ");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            lValueOf = Long.valueOf(currentModel.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(",cornerRadius=");
        sb.append(f);
        StringBuilderCache.release(sb);
        super.setCornerRadius(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(X.C1821510xOM r9) {
        /*
            r8 = this;
            java.lang.String r0 = "multiCallerModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setModel, multiCallerModel = "
            r7.append(r0)
            r7.append(r9)
            java.lang.String r0 = ", return = "
            r7.append(r0)
            X.0xOM r0 = r8.getCurrentModel()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            r6 = 0
            if (r0 == 0) goto L42
            X.0xOM r0 = r8.getCurrentModel()
            if (r0 == 0) goto L53
            X.0xZY r1 = r0.LIZJ
        L29:
            X.0xZY r0 = r9.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            X.0xOM r0 = r8.getCurrentModel()
            r5 = 1
            if (r0 == 0) goto L43
            long r3 = r0.LIZ
            long r1 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L43
        L42:
            r5 = 0
        L43:
            r7.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r7)
            boolean r0 = super.LJI(r9)
            if (r0 == 0) goto L52
            r8.LJIIJ(r6)
        L52:
            return r0
        L53:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821620xOX.LJI(X.0xOM):boolean");
    }

    public final void LJIIJ(boolean z) {
        Long lValueOf;
        boolean z2;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUiUpdate, uid=");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            lValueOf = Long.valueOf(currentModel.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", currentModel = ");
        sb.append(getCurrentModel());
        sb.append(", isSelf=");
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null && currentModel2.LIZ == XrUserManager.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", this.visible=");
        if (getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", needUpdateContainer = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        C1821510xOM currentModel3 = getCurrentModel();
        if (currentModel3 != null) {
            if (C1821970xP6.LIZ[currentModel3.LIZLLL.ordinal()] == 1) {
                LJIIIZ();
                if (z) {
                    LJIILIIL();
                }
            } else {
                C1822360xPj.LJFF(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                C1822360xPj.LJI(LJIIIIZZ(R.id.bcf));
                if (getVisibility() == 0) {
                    LJIIL(false, false);
                }
            }
            C1821510xOM currentModel4 = getCurrentModel();
            if (currentModel4 != null) {
                XrExternalUserInfo xrExternalUserInfo = currentModel4.LJI;
                if (xrExternalUserInfo != null) {
                    Intrinsics.checkNotNull(xrExternalUserInfo);
                    setAvatarUrl(xrExternalUserInfo.getAvatar());
                    MayaAsyncImageView mayaAsyncImageView = (MayaAsyncImageView) LJIIIIZZ(R.id.mgm);
                    XrExternalUserInfo xrExternalUserInfo2 = currentModel4.LJI;
                    Intrinsics.checkNotNull(xrExternalUserInfo2);
                    mayaAsyncImageView.LJI(Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), xrExternalUserInfo2.getAvatar());
                    return;
                }
                XrUserManager.LJI(currentModel4.LIZ, currentModel4.LIZIZ, new InterfaceC1818620xJh() { // from class: X.0xOz
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str) {
                    }

                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        String strLIZ;
                        Intrinsics.checkNotNullParameter(user, "user");
                        C1821620xOX c1821620xOX = this.LIZ;
                        C20956082t c20956082tLIZ = user.LIZ();
                        String strLIZ2 = null;
                        if (c20956082tLIZ != null) {
                            strLIZ = c20956082tLIZ.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        c1821620xOX.setAvatarUrl(strLIZ);
                        MayaAsyncImageView mayaAsyncImageView2 = (MayaAsyncImageView) this.LIZ.LJIIIIZZ(R.id.mgm);
                        C20956082t c20956082tLIZ2 = user.LIZ();
                        if (c20956082tLIZ2 != null) {
                            strLIZ2 = c20956082tLIZ2.LIZ();
                        }
                        mayaAsyncImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(this.LIZ.getUserAvatarSize()))), Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(this.LIZ.getUserAvatarSize()))), strLIZ2);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public void setTextureViewSize(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTextureViewSize ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFloat", StringBuilderCache.release(sb), 1);
        if (z) {
            C08GT.LIZ(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a), 0);
            ((RoundKornerFrameLayout) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).setWidth(C1814130xCS.LIZ(100).intValue());
            ((RoundKornerFrameLayout) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).setHeight(C1814130xCS.LIZ(Integer.valueOf(BalanceExecutionNormalLow.ID)).intValue());
            LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).setBackground(null);
            return;
        }
        C08GT.LIZ(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a), C1814130xCS.LIZ(11).intValue());
        ((RoundKornerFrameLayout) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).setWidth(C1814130xCS.LIZ(56).intValue());
        ((RoundKornerFrameLayout) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).setHeight(C1814130xCS.LIZ(56).intValue());
        LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f087510));
        RoundKornerFrameLayout roundKornerFrameLayout = (RoundKornerFrameLayout) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
        C1821630xOY.h.getClass();
        roundKornerFrameLayout.setCornerRadius(C1814130xCS.LIZ(Integer.valueOf(C1821630xOY.j)).intValue());
    }

    public static void LJIIJJI(final View view, final View view2) {
        if (view != null) {
            view.setVisibility(0);
        }
        view2.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(0L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04XY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    View view4 = view;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    View view4 = view;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                }
            });
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(240L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.04XZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view2.setVisibility(0);
                view2.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view2.setVisibility(0);
                view2.setAlpha(1.0f);
            }
        });
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public final void LJIIL(boolean z, boolean z2) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTextureShadow, uid=");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            lValueOf = Long.valueOf(currentModel.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", setBackground=");
        sb.append(z);
        sb.append(", useBigSize=");
        sb.append(z2);
        StringBuilderCache.release(sb);
        if (z) {
            if (z2) {
                this.u.LIZ(getContext().getResources().getDrawable(R.drawable.__res_0x7f087511));
                return;
            } else {
                this.u.LIZ(null);
                LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f087510));
                return;
            }
        }
        this.u.LIZ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821620xOX(Context context, List memberList, XrRoomInfo xrRoomInfo, C1821520xON callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.s = memberList;
        this.f3766t = xrRoomInfo;
        this.u = callback;
        this.v = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d454e, this);
        C1822360xPj.LJFF(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
        C1822360xPj.LJI(LJIIIIZZ(R.id.bcf));
    }
}
