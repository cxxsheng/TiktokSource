package X;

import Y.ACListenerS63S0100000_26;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0huC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226210huC extends C20517915Ag {
    public DuxButton c;
    public final Map<Integer, List<Integer>> d;

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d158d;
    }

    @Override // X.C20517915Ag
    public final String LJ() {
        return "登录";
    }

    public final View LJIILIIL() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.z1(LJI());
        }
        return null;
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        DuxButton duxButton;
        View viewPB0;
        ViewGroup.LayoutParams layoutParams;
        int i;
        DuxButton duxButton2;
        ImageView imageViewKG;
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null && (imageViewKG = topCornerAbility.kG(LJI())) != null) {
            imageViewKG.setVisibility(8);
        }
        View viewLJIILIIL = LJIILIIL();
        if (viewLJIILIIL != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILIIL, R.id._0y__res_0x7f0aaf72);
        } else {
            duxButton = null;
        }
        this.c = duxButton;
        InterfaceC853660XUb topCornerAbility2 = EzHomePage.getTopCornerAbility();
        if (topCornerAbility2 != null && (viewPB0 = topCornerAbility2.PB0(LJI())) != null && (layoutParams = viewPB0.getLayoutParams()) != null && (i = layoutParams.height) > 0 && (duxButton2 = this.c) != null) {
            duxButton2.setCornerRadius(i / 2);
        }
        DuxButton duxButton3 = this.c;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS63S0100000_26(this, 22));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, layout id is ");
        sb.append(IPadCommonServiceDelegate.INSTANCE.isPad());
        sb.append(", style is ");
        sb.append(C1226270huI.LIZIZ.getStyle());
        ALog.i("LoginEntrance", StringBuilderCache.release(sb));
        C1BTA c1bta = C1BTA.LIZIZ;
        Context context = this.a.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c1bta.LJJ((ComponentActivity) context, new AObjectS164S0100000_26(this, 93));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0huD
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LoginEntrance";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i2, boolean z, int i3, User user) {
                C1226270huI c1226270huI = C1226270huI.LIZIZ;
                if (c1226270huI.LIZ()) {
                    if (AccountProxyService.userService().isLogin()) {
                        c1226270huI.LIZLLL();
                        View viewLJIILIIL2 = this.a.LJIILIIL();
                        if (viewLJIILIIL2 != null) {
                            viewLJIILIIL2.setVisibility(4);
                        }
                        C1226210huC c1226210huC = this.a;
                        c1226210huC.getClass();
                        InterfaceC853660XUb topCornerAbility3 = EzHomePage.getTopCornerAbility();
                        if (topCornerAbility3 != null) {
                            topCornerAbility3.GE(c1226210huC.LJI());
                        }
                    }
                    c1226270huI.LJI();
                    return;
                }
                if (AccountProxyService.userService().isLogin()) {
                    c1226270huI.LIZLLL();
                    View viewLJIILIIL3 = this.a.LJIILIIL();
                    if (viewLJIILIIL3 != null) {
                        viewLJIILIIL3.setVisibility(4);
                    }
                    c1226270huI.LJI();
                    C1226210huC c1226210huC2 = this.a;
                    c1226210huC2.getClass();
                    InterfaceC853660XUb topCornerAbility4 = EzHomePage.getTopCornerAbility();
                    if (topCornerAbility4 != null) {
                        topCornerAbility4.GE(c1226210huC2.LJI());
                        return;
                    }
                    return;
                }
                c1226270huI.LJI();
            }
        });
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DuxButton duxButton = this.c;
        if (duxButton != null) {
            duxButton.performClick();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1226210huC(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        Integer numValueOf = Integer.valueOf(R.style.__res_0x7f120359);
        this.d = MapsKt__MapsKt.mapOf(TuplesKt.to(0, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, numValueOf})), TuplesKt.to(1, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.style.__res_0x7f1203a1), Integer.valueOf(R.style.__res_0x7f12039e)})));
    }
}
