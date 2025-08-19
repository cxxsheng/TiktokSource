package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821650xOa extends MemberInfoDisplayView {
    public final List<C1821510xOM> s;

    /* renamed from: t, reason: collision with root package name */
    public final XrRoomInfo f3767t;
    public final Function0<ViewGroup> u;
    public Map<Integer, View> v;

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public final void LJ() {
    }

    public final Function0<ViewGroup> getGetContainerView() {
        return this.u;
    }

    public final List<C1821510xOM> getMemberList() {
        return this.s;
    }

    public final XrRoomInfo getRoomInfo() {
        return this.f3767t;
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getAvatarContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.pbz);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getDisplayContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.pbz);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getTextureContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.pbz);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public int getUserAvatarSize() {
        return C1814130xCS.LIZ(28).intValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.fee193", "com_bytedance_android_xr_group_commonpreview_FeedShareFloatWindowMemberInfoDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(X.C1821510xOM r10) {
        /*
            r9 = this;
            java.lang.String r0 = "multiCallerModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setModel, multiCallerModel = "
            r5.append(r0)
            r5.append(r10)
            java.lang.String r0 = ", return = "
            r5.append(r0)
            X.0xOM r0 = r9.getCurrentModel()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            r8 = 0
            r6 = 1
            if (r0 == 0) goto L42
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto Lbb
            X.0xZY r1 = r0.LIZJ
        L2a:
            X.0xZY r0 = r10.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto Lb9
            long r3 = r0.LIZ
            long r1 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lb9
        L42:
            r0 = 0
        L43:
            r5.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r5)
            boolean r7 = super.LJI(r10)
            if (r7 == 0) goto Lb6
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkUiUpdate, uid="
            r5.append(r0)
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto L64
            long r0 = r0.LIZ
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L64:
            r5.append(r8)
            java.lang.String r0 = ", currentModel = "
            r5.append(r0)
            X.0xOM r0 = r9.getCurrentModel()
            r5.append(r0)
            java.lang.String r0 = ", isSelf="
            r5.append(r0)
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto Lb7
            long r3 = r0.LIZ
            long r1 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lb7
            r0 = 1
        L89:
            r5.append(r0)
            java.lang.String r0 = ", this.visible="
            r5.append(r0)
            int r0 = r9.getVisibility()
            if (r0 == 0) goto L98
            r6 = 0
        L98:
            r5.append(r6)
            com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto Lb6
            X.0xOM r0 = r9.getCurrentModel()
            if (r0 == 0) goto Lb6
            long r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            X.0xOy r0 = new X.0xOy
            r0.<init>()
            com.bytedance.android.xr.business.user.XrUserManager.LJI(r2, r1, r0)
        Lb6:
            return r7
        Lb7:
            r0 = 0
            goto L89
        Lb9:
            r0 = 1
            goto L43
        Lbb:
            r1 = r8
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821650xOa.LJI(X.0xOM):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1821650xOa(Context context, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo, Function0<? extends ViewGroup> getContainerView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(getContainerView, "getContainerView");
        this.s = memberList;
        this.f3767t = xrRoomInfo;
        this.u = getContainerView;
        this.v = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4537, this);
    }
}
