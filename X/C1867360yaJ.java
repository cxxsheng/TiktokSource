package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.SpecActSessionRootApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1867360yaJ extends C1866680yZD implements InterfaceC2184161ATj {
    public static final /* synthetic */ int f = 0;
    public View c;
    public ImageView d;
    public SpecActSessionRootApi e;

    @Override // X.InterfaceC2184161ATj
    public final void LIZLLL() {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @Override // X.InterfaceC2184161ATj
    public final void LIZ() {
        Context context;
        ImageView imageView;
        PullExtendLayout pullExtendLayout = this.a;
        if (pullExtendLayout != null) {
            context = pullExtendLayout.getContext();
        } else {
            context = null;
        }
        if (this.d != null && context != null) {
            Resources resources = context.getResources();
            if (resources != null) {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "im_pull_down_tip_op", "drawable", AppContextManager.INSTANCE.getApplicationContext().getPackageName());
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 && (imageView = this.d) != null) {
                    imageView.setImageResource(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("access the resource : ");
                sb.append("im_pull_down_tip_op");
                sb.append(" drawable id is : ");
                sb.append(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                ALog.i("SpecActController", StringBuilderCache.release(sb));
                return;
            }
            ALog.d("SpecActController", "resources is null");
            return;
        }
        ALog.d("SpecActController", "mPullDownTip is null or context is null, return");
    }

    @Override // X.InterfaceC2184161ATj
    public final void LIZIZ(boolean z) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        SpecActSessionRootApi specActSessionRootApi = this.e;
        if (specActSessionRootApi != null) {
            specActSessionRootApi.onSpecActTipsShow(z);
        }
    }

    @Override // X.InterfaceC2184161ATj
    public final void LJ(RunnableC2184151ATi action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ImageView imageView = this.d;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(action, 2808));
        }
    }

    @Override // X.C1866680yZD, X.InterfaceC1866130yYK
    public boolean LIZJ(View fragmentRootView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        boolean zLIZJ = super.LIZJ(fragmentRootView, lifecycleOwner);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.u7t);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.u7u);
        Context context = fragmentRootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = (SpecActSessionRootApi) RipsDslKt.getRipsService(context, SpecActSessionRootApi.class, RipsScene.SessionList);
        SpecActServiceImpl.LJIILJJIL().LJIIJJI(lifecycleOwner);
        SpecActServiceImpl.LJIILJJIL().LJIIL(this);
        return zLIZJ;
    }
}
