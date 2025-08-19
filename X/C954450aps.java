package X;

import Y.ACListenerS35S0200000_22;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.event.EventHub;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954450aps extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public ConstraintLayout LIZJ;
    public TextView LIZLLL;
    public ImageView LJ;
    public View LJFF;
    public View LJI;

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.SpreadMore.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public C954450aps(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d4050, true);
        this.LIZJ = (ConstraintLayout) LJIIJ(R.id.yvm);
        this.LIZLLL = (TextView) LJIIJ(R.id.yvn);
        this.LJ = (ImageView) LJIIJ(R.id.yvl);
        this.LJFF = LJIIJ(R.id.yvj);
        this.LJI = LJIIJ(R.id.yvk);
    }

    public final void LJIIJJI(boolean z) {
        if (z) {
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11afc6));
            }
            ImageView imageView = this.LJ;
            if (imageView != null) {
                imageView.setRotation(0.0f);
                return;
            }
            return;
        }
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11afc7));
        }
        ImageView imageView2 = this.LJ;
        if (imageView2 == null) {
            return;
        }
        imageView2.setRotation(180.0f);
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.HonorWallUI honorWallUI;
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        EventHub eventHub = this.LIZIZ.getEventHub();
        int i = C954470apu.LIZ[eventHub.LIZIZ.c.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJIIJJI(false);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            LJIIJJI(true);
        }
        ConstraintLayout constraintLayout = this.LIZJ;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS35S0200000_22(this, eventHub, 5));
        }
        try {
            ProfileSkin profileSkin = user.mProfileSkin;
            if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null && (str = honorWallUI.titleColor) != null && str.length() != 0) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                C953670aoc.LJI(Color.argb(31, Color.red(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Color.green(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Color.blue(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor)), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LJFF, this.LJI}));
                C953670aoc.LJI(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LIZLLL, this.LJ}));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.myl.pro218", "biusd", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load skin error: ");
            sb.append(e.getMessage());
            ALogger.e("ProfileSpreadMoreComponent", StringBuilderCache.release(sb));
        }
    }
}
