package X;

import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams;
import com.ss.android.ugc.aweme.share.improve.ui.NormalShareDialog;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20683915py extends C297980BfN {
    public final Aweme LIZJ;
    public final SharePackage LIZLLL;
    public final String LJ;
    public final AbstractC20673315oG LJFF;
    public final InterfaceC1094210eTI LJI;
    public final boolean LJII;
    public DmtTextView LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public ImageView LJIIJ;
    public FrameLayout LJIIJJI;
    public final C20728915xE LJIIL;

    public abstract void LJFF(FrameLayout frameLayout);

    public abstract void LJIIIIZZ(boolean z);

    public int LJIIJ() {
        return R.layout.__res_0x7f0d3364;
    }

    public boolean LJIILIIL() {
        return true;
    }

    public void LJIIJJI() {
        this.LIZIZ = new NormalShareDialog(this.LIZ, this);
    }

    @Override // X.C297980BfN
    public void LIZLLL() {
        LIZJ().requestWindowFeature(1);
        LIZJ().setContentView(R.layout.__res_0x7f0d3363);
        LIZJ().setCanceledOnTouchOutside(false);
        LJIIL();
    }

    public String LJIIIZ() throws Resources.NotFoundException {
        String string = this.LIZ.getResources().getString(R.string.__res_0x7f118079);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIL() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC20683915py.LJIIL():void");
    }

    public final void LJII(boolean z) {
        if (z) {
            C20728915xE c20728915xE = this.LJIIL;
            if (c20728915xE != null) {
                c20728915xE.LJIJJ(this.LIZJ);
            }
        } else {
            C20728915xE c20728915xE2 = this.LJIIL;
            if (c20728915xE2 != null) {
                Aweme aweme = this.LIZJ;
                c20728915xE2.LJJLIIIJILLIZJL = -1;
                c20728915xE2.LJIJJ(aweme);
            }
        }
        String enterFrom = this.LJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        C1289380jY5.LJFF(3, "feed", "share", jSONObject);
    }

    public void LJI(FrameLayout operationContainer) {
        Intrinsics.checkNotNullParameter(operationContainer, "operationContainer");
        LinearLayout linearLayout = new LinearLayout(this.LIZ);
        linearLayout.setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), LJIIJ(), linearLayout, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.prr);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.niq);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ShareDownloadExtensionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        imageView.setImageResource(ShareDownloadExtensionsKt.LIZ(this.LJI, true));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.LIZ, 2.0f));
        gradientDrawable.setColor(ShareDownloadExtensionsKt.LIZIZ(this.LJI, this.LIZ));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS79S0100000_42(this, 68));
        LJIILL(true, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        operationContainer.addView(linearLayout);
    }

    public final void LJIILJJIL(String shareScene) {
        ShareInfo shareInfo;
        boolean z;
        Intrinsics.checkNotNullParameter(shareScene, "shareScene");
        Serializable serializableLIZIZ = this.LJFF.LIZIZ("share_info");
        if ((serializableLIZIZ instanceof ShareInfo) && (shareInfo = (ShareInfo) serializableLIZIZ) != null) {
            String strLIZJ = this.LJFF.LIZJ("desc");
            if (strLIZJ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (strLIZJ = shareInfo.getShareTitle()) == null) {
                strLIZJ = "";
            }
            this.LIZLLL.getExtras().putString("click_button", this.LJI.key());
            C1094660eU1 c1094660eU1 = new C1094660eU1();
            c1094660eU1.LJII = CommandServiceImpl.LIZJ().LIZIZ(this.LIZJ);
            VideoShareCommandParams videoShareCommandParams = VideoShareCommandParams.INSTANCE;
            CommandMessage commandMessage = videoShareCommandParams.LJIIJ(this.LIZLLL);
            Intrinsics.checkNotNullParameter(commandMessage, "commandMessage");
            c1094660eU1.LJIIIIZZ = commandMessage;
            c1094660eU1.LJIIIZ = shareScene;
            c1094660eU1.LJFF = true;
            c1094660eU1.LJIIJJI = videoShareCommandParams.LJIILIIL(this.LIZLLL, "");
            c1094660eU1.LIZ(CollectionsKt__CollectionsJVMKt.listOf(strLIZJ));
            c1094660eU1.LJIILJJIL = this.LIZLLL.getIdentifier();
            c1094660eU1.LJIIL = this.LIZLLL.getExtras().getString("enter_from");
            ShareCommandManager.LIZLLL(new C1094720eU7(c1094660eU1), this.LIZ, new C1094630eTy() { // from class: X.15pz
                @Override // X.C1094630eTy
                public final void LIZJ(String desc) {
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(this.LIZ.LJI.key()), this.LIZ.LIZ, C20657915lm.LIZ(), true);
                }
            });
        }
    }

    public final void LJIILL(boolean z, boolean z2) {
        C20670715nq c20670715nqLIZJ;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        if (this.LJIIIZ != null && (c20670715nqLIZJ = ShareHelper.LIZJ(this.LJI.key(), ShareHelper.LIZLLL())) != null) {
            if (z) {
                if (z2) {
                    if (c20670715nqLIZJ.LJI() != null) {
                        String strLJI = c20670715nqLIZJ.LJI();
                        Intrinsics.checkNotNull(strLJI);
                        if (strLJI.length() > 0 && (dmtTextView3 = this.LJIIIZ) != null) {
                            dmtTextView3.setText(c20670715nqLIZJ.LJI());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c20670715nqLIZJ.LJII() == null) {
                    return;
                }
                String strLJII = c20670715nqLIZJ.LJII();
                Intrinsics.checkNotNull(strLJII);
                if (strLJII.length() <= 0 || (dmtTextView2 = this.LJIIIZ) == null) {
                    return;
                }
                dmtTextView2.setText(c20670715nqLIZJ.LJII());
                return;
            }
            if (c20670715nqLIZJ.LJFF() == null) {
                return;
            }
            String strLJFF = c20670715nqLIZJ.LJFF();
            Intrinsics.checkNotNull(strLJFF);
            if (strLJFF.length() <= 0 || (dmtTextView = this.LJIIIZ) == null) {
                return;
            }
            dmtTextView.setText(c20670715nqLIZJ.LJFF());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20683915py(Aweme aweme, SharePackage sharePackage, String enterFrom, AbstractC20673315oG content, Activity activity, InterfaceC1094210eTI channel, boolean z) {
        C20728915xE c20728915xE;
        super(activity);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZJ = aweme;
        this.LIZLLL = sharePackage;
        this.LJ = enterFrom;
        this.LJFF = content;
        this.LJI = channel;
        this.LJII = z;
        if (z) {
            c20728915xE = new C20728915xE(activity, sharePackage.getExtras().getInt("page_type"), sharePackage, channel.key());
        } else {
            c20728915xE = null;
        }
        this.LJIIL = c20728915xE;
        LJIIJJI();
    }
}
