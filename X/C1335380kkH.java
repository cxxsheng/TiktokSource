package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailBottomController;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.TrendsInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335380kkH {
    public final TrendsDetailBottomController LIZ;
    public final TrendsDetailActivityPageData LIZIZ;
    public final LifecycleOwner LIZJ;
    public final View LIZLLL;
    public final FrameLayout LJ;
    public final FrameLayout LJFF;
    public final FrameLayout LJI;
    public final ImageView LJII;
    public final DmtTextView LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public final CheckableImageView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final TrendsDetailViewModel LJIIL;
    public final FrameLayout LJIILIIL;
    public final LinearLayout LJIILJJIL;
    public final CheckableImageView LJIILL;
    public final DmtTextView LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;

    public final C1335420kkL LIZ() {
        return (C1335420kkL) this.LJIIZILJ.getValue();
    }

    public final void LIZIZ(boolean z) {
        TrendsInfo trendsInfo;
        TrendsInfo trendsInfo2;
        if (z) {
            TrendsDetailActivityPageData trendsDetailActivityPageData = this.LIZIZ;
            if (trendsDetailActivityPageData != null && (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                trendsInfo2.collectStatus = 2;
            }
            LIZ().LIZJ(FlashMobCollectStatus.COLLECTED);
            this.LJIIJ.setImageResource(R.drawable.__res_0x7f08262a);
            this.LJIIJJI.setText(R.string.__res_0x7f1130c0);
            return;
        }
        TrendsDetailActivityPageData trendsDetailActivityPageData2 = this.LIZIZ;
        if (trendsDetailActivityPageData2 != null && (trendsInfo = trendsDetailActivityPageData2.getTrendsInfo()) != null) {
            trendsInfo.collectStatus = 1;
        }
        LIZ().LIZJ(FlashMobCollectStatus.NOT_COLLECTED);
        this.LJIIJJI.setText(R.string.__res_0x7f118d54);
        this.LJIIJ.setImageResource(R.drawable.__res_0x7f08262b);
    }

    public C1335380kkH(View trendsView, TrendsDetailBottomController controller, String str, TrendsDetailActivityPageData trendsDetailActivityPageData, ViewModelProvider viewModelProvider, FragmentActivity lifecycleOwner) {
        String useSameAction;
        MutableLiveData<TrendsDetail> mutableLiveData;
        Intrinsics.checkNotNullParameter(trendsView, "trendsView");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = controller;
        this.LIZIZ = trendsDetailActivityPageData;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = trendsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.i5q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.iw__res_0x7f0a3d29);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.yy3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        final FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJI = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.nfb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.vpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIIZZ = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.pfa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIZ = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id._0m9_res_0x7f0aad79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJ = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id._1yn_res_0x7f0ab5a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIJJI = dmtTextView2;
        TrendsDetailViewModel trendsDetailViewModel = (TrendsDetailViewModel) viewModelProvider.get(TrendsDetailViewModel.class);
        this.LJIIL = trendsDetailViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.i3l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILIIL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.pnf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILJJIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id.sis);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILL = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trendsView, R.id._2s__res_0x7f0abb15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILLIIL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 1001));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(696));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 1000));
        dmtTextView.setText(R.string.__res_0x7f118d5b);
        frameLayout.setContentDescription(dmtTextView.getText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.trends.ui.TrendsDetailBottomView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, TrendsDetailBottomView$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:135:0x02ac  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:188:0x0375  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:258:0x0473  */
            /* JADX WARN: Removed duplicated region for block: B:300:0x0520 A[Catch: Exception -> 0x053d, TryCatch #2 {Exception -> 0x053d, blocks: (B:86:0x0194, B:87:0x0199, B:89:0x01a3, B:90:0x01ff, B:94:0x0217, B:96:0x0225, B:98:0x022b, B:101:0x0233, B:103:0x0241, B:105:0x0247, B:107:0x024d, B:109:0x0253, B:111:0x0259, B:113:0x0261, B:115:0x0265, B:116:0x0269, B:118:0x026f, B:120:0x0280, B:121:0x0284, B:123:0x028a, B:125:0x028e, B:127:0x0294, B:129:0x029a, B:130:0x029f, B:131:0x02a2, B:136:0x02ae, B:138:0x02bc, B:140:0x02c2, B:142:0x02c8, B:144:0x02ce, B:145:0x02d2, B:147:0x02de, B:149:0x02e4, B:151:0x02f2, B:153:0x02f8, B:155:0x02fe, B:157:0x0304, B:158:0x0308, B:160:0x0314, B:162:0x031c, B:164:0x0322, B:166:0x032a, B:168:0x032e, B:169:0x0332, B:171:0x0338, B:173:0x0349, B:174:0x034d, B:176:0x0353, B:178:0x0357, B:180:0x035d, B:182:0x0363, B:183:0x0368, B:184:0x036b, B:190:0x0379, B:192:0x037f, B:194:0x0385, B:196:0x038b, B:198:0x0391, B:200:0x0397, B:202:0x039d, B:204:0x03a3, B:206:0x03b8, B:208:0x03be, B:209:0x03c2, B:211:0x03ca, B:213:0x03d0, B:214:0x03d4, B:215:0x03da, B:217:0x03e8, B:219:0x03ee, B:224:0x03fa, B:226:0x0408, B:228:0x040e, B:230:0x0414, B:232:0x041a, B:234:0x0420, B:236:0x0428, B:238:0x042c, B:239:0x0430, B:241:0x0436, B:243:0x0447, B:244:0x044b, B:246:0x0451, B:248:0x0455, B:250:0x045b, B:252:0x0461, B:253:0x0466, B:254:0x0469, B:259:0x0475, B:261:0x0483, B:263:0x0489, B:265:0x048f, B:267:0x0495, B:268:0x04a9, B:270:0x04b7, B:272:0x04bd, B:274:0x04c3, B:276:0x04c9, B:278:0x04cf, B:280:0x04d7, B:282:0x04db, B:283:0x04df, B:285:0x04e5, B:287:0x04f6, B:288:0x04fa, B:290:0x0500, B:292:0x0504, B:294:0x050a, B:296:0x0510, B:297:0x0515, B:298:0x0518, B:300:0x0520), top: B:340:0x0194 }] */
            /* JADX WARN: Removed duplicated region for block: B:304:0x0539  */
            /* JADX WARN: Removed duplicated region for block: B:309:0x0545  */
            /* JADX WARN: Removed duplicated region for block: B:314:0x0589  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
            /* JADX WARN: Removed duplicated region for block: B:326:0x05c1 A[Catch: Exception -> 0x0607, TryCatch #4 {Exception -> 0x0607, blocks: (B:324:0x05bb, B:326:0x05c1, B:328:0x05c9, B:330:0x05ec, B:331:0x05f4), top: B:343:0x05bb }] */
            /* JADX WARN: Removed duplicated region for block: B:359:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00e8  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.trends.ui.TrendsDetailBottomView$1$1 r51, android.view.View r52) {
                /*
                    Method dump skipped, instructions count: 1550
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.ui.TrendsDetailBottomView$1$1.LIZ(com.ss.android.ugc.aweme.trends.ui.TrendsDetailBottomView$1$1, android.view.View):void");
            }
        });
        frameLayout.setVisibility(8);
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        TrendsDetail trendsDetailLIZLLL = controller.LIZLLL();
        if (trendsDetailLIZLLL != null) {
            useSameAction = trendsDetailLIZLLL.getUseSameAction();
        } else {
            useSameAction = null;
        }
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.TRENDS_DETAIL;
        if (iSocialCameraFollowShootServiceLJ.LJI(str, useSameAction, null, null, page)) {
            c2252381Cz3.LJ().LIZJ(frameLayout, page);
        }
        viewGroup.setVisibility(8);
        dmtTextView2.setText(R.string.__res_0x7f118d54);
        checkableImageView.setActualImageResource(R.drawable.__res_0x7f082732);
        if (trendsDetailViewModel != null && (mutableLiveData = trendsDetailViewModel.b) != null) {
            mutableLiveData.observe(lifecycleOwner, new C1652606Sj(new ALambdaS912S0100000_28(this, 622)));
        }
    }
}
