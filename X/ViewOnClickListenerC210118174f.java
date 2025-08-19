package X;

import Y.ACListenerS80S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IInviterRivalExtra;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC210118174f extends AbstractC210099173m implements View.OnClickListener {
    public static final /* synthetic */ int Q = 0;
    public View A;
    public TextView B;
    public HSImageView C;
    public HSImageView D;
    public TextView E;
    public View F;
    public View G;
    public LinearLayout H;
    public IBattleLinkerInviteMessageExtra I;

    /* renamed from: J, reason: collision with root package name */
    public View f4351J;
    public ViewOnClickListenerC210129174q K;
    public boolean L;
    public ILinkerMessage M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public final C20903816kL f4352O;
    public InterfaceC20941316qO P;
    public PkTagsContainerView f;
    public final CompositeDisposable g = new CompositeDisposable();
    public ViewGroup h;
    public ViewGroup j;
    public TextView k;
    public IBaseUser l;

    /* renamed from: m, reason: collision with root package name */
    public IBaseUser f4353m;
    public long n;
    public long o;
    public TextView p;
    public ConstraintLayout q;
    public String r;
    public IRoom s;

    /* renamed from: t, reason: collision with root package name */
    public int f4354t;
    public IInviterRivalExtra u;
    public List<? extends IBattleRivalTag> v;
    public View w;
    public View x;
    public LiveDialog y;
    public final IRoom z;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPKBeInviteFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPKBeInviteFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return 270.0f;
    }

    @Override // X.InterfaceC210132174t
    public final boolean wk() {
        return this.L;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.setOutsideCancelable(true);
        this.g.dispose();
    }

    @Override // X.InterfaceC210132174t
    public final void Wv() {
        ((AbstractC210098173l) this.e).LJI(2, this.n, this.o, this.f4353m);
        ((AbstractC210098173l) this.e).LJFF();
    }

    public ViewOnClickListenerC210118174f() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.z = room;
        this.f4352O = C20901916k2.LJIIIZ();
    }

    public final int IV() {
        if (C270180Abd.LIZ(((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode(), 32) && ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj() != null) {
            C210137174y c210137174yNj = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj();
            Intrinsics.checkNotNull(c210137174yNj);
            return c210137174yNj.LJIILLIIL();
        }
        return 0;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC20899716jg perfManager;
        super.onDestroyView();
        ((AbstractC210098173l) this.e).LJFF();
        IRoom iRoom = this.z;
        if (iRoom != null && !iRoom.isLiveTypeAudio() && (perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager()) != null) {
            perfManager.LJII();
        }
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkRecoverForNative("anchor_invited_panel", "dismiss");
    }

    @Override // X.AnonymousClass1754
    public final View zV() throws Throwable {
        View view = this.f4351J;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d420c, (ViewGroup) getView(), false);
        if (AnonymousClass1768.LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bms).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS80S0100000_43(this, 75));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b6  */
    @Override // X.AnonymousClass1754
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View xV() throws java.lang.Throwable {
        /*
            r13 = this;
            android.content.Context r0 = r13.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = r13.getView()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = 2131575480(0x7f0d42b8, float:1.8776757E38)
            r9 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r1, r9)
            r0 = 2131386854(0x7f0a61e6, float:1.8394178E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            java.lang.String r3 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = 2131396592(0x7f0a87f0, float:1.841393E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            r0 = 8
            r2.setVisibility(r0)
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = X.C20901916k2.LJJJI()
            if (r0 == 0) goto Lbc
            com.bytedance.android.livesdk.link.model.ILinkerMessage r0 = r13.M
            if (r0 == 0) goto Lbc
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = X.C20887516hi.LIZ(r0)
            if (r0 == 0) goto Lbc
            int r0 = r0.getSwitchPlayMode()
        L47:
            r12 = 0
            if (r0 != 0) goto Lb6
            java.lang.String r5 = r13.r
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r6 = 2131857223(0x7f118f47, float:1.93482E38)
            java.lang.String r3 = X.C1621630sBy.LJJIII(r6)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r3, r9, r0, r12)
            if (r0 == 0) goto Lb6
            android.text.SpannableString r5 = new android.text.SpannableString
            java.lang.String r0 = r13.r
            r5.<init>(r0)
            java.lang.String r7 = r13.r
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.String r8 = X.C1621630sBy.LJJIII(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            r11 = 6
            r10 = r9
            int r3 = kotlin.text.StringsKt.indexOf$default(r7, r8, r9, r10, r11, r12)
            r0 = -1
            if (r3 == r0) goto L96
            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
            r0 = 2131107136(0x7f061d40, float:1.7826843E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r2.<init>(r0)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r6)
            int r0 = r0.length()
            int r0 = r0 + r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r5, r2, r3, r0, r9)
        L96:
            r4.setText(r5)
        L99:
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r13.I
            if (r0 == 0) goto Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getActivityName()
            if (r0 == 0) goto Lbe
            com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r0 = r13.I
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getActivityName()
            int r0 = r0.length()
            if (r0 == 0) goto Lbe
            return r12
        Lb6:
            java.lang.String r0 = r13.r
            r4.setText(r0)
            goto L99
        Lbc:
            r0 = 0
            goto L47
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210118174f.xV():android.view.View");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            HV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC210118174f.class.getName());
            HV(this, view);
        }
    }

    @Override // X.AbstractC210099173m
    public final void EV(int i) {
        boolean z;
        ViewOnClickListenerC210129174q viewOnClickListenerC210129174q;
        if (i == 5) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        if (z && (viewOnClickListenerC210129174q = this.K) != null) {
            Intrinsics.checkNotNull(viewOnClickListenerC210129174q);
            if (viewOnClickListenerC210129174q.isShow()) {
                C21198317qk.LIZIZ("已拒绝对方邀请", 0);
                return;
            }
        }
        this.c.dismiss();
    }

    public final void JV(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        map.put("button_clicked", str);
        map.put("end_reason", "anchor_pk");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.GAME_PARAM_ITEM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_little_game_share_screen_switch_to_interact", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210118174f.GV(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0330  */
    @Override // X.AbstractC210099173m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void FV(int r15) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210118174f.FV(int):void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkDegradeForNative("anchor_invited_panel");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x049a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void HV(X.ViewOnClickListenerC210118174f r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 1283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210118174f.HV(X.174f, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x025f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r16, android.view.ViewGroup r17, android.os.Bundle r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC210118174f.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
