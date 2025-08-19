package X;

import Y.ACListenerS25S0200000_12;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.module.VisualSpeechTextModule;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Kz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539480Kz1 extends Fragment implements SceneInterface {
    public C19VI c;
    public C19VF d;
    public DoubleColorBallAnimationView e;
    public View f;
    public QUIManager g;
    public VisualSpeechTextModule h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/visual_speech/ui/VisualSpeechTextFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSpeechTextFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        QUIManager qUIManager;
        super.onDestroyView();
        if (this.h != null && (qUIManager = this.g) != null) {
            qUIManager.unbind(VisualSpeechTextModule.class);
        }
    }

    public final void vV(boolean z) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        if (this.e == null) {
            View view = getView();
            if (view != null) {
                doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py8);
            } else {
                doubleColorBallAnimationView = null;
            }
            this.e = doubleColorBallAnimationView;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.e;
        if (doubleColorBallAnimationView2 != null) {
            ViewExtensionsKt.LJIIJJI(doubleColorBallAnimationView2, z);
        }
    }

    public final void uV(boolean z) {
        View view = getView();
        if (view == null) {
            return;
        }
        if (this.f == null) {
            View viewLIZJ = C1077180e1p.LIZJ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._47e_res_0x7f0ac9f1));
            if (viewLIZJ != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.cqi);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS25S0200000_12(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 7));
            } else {
                viewLIZJ = null;
            }
            this.f = viewLIZJ;
        }
        View view2 = this.f;
        if (view2 != null) {
            ViewExtensionsKt.LJIIJJI(view2, z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        QUIManager qUIManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV(true);
        VisualSpeechRepository visualSpeechRepository = VisualSpeechRepository.LIZ;
        VisualSpeechRepository.LIZ(this.c, new C539470Kz0(this, false));
        if (this.h != null && (qUIManager = this.g) != null) {
            qUIManager.bind(VisualSpeechTextModule.class, this.c);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d09ec, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e2v);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        VisualSpeechTextModule visualSpeechTextModule = new VisualSpeechTextModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        QUIManager qUIManager = new QUIManager();
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(visualSpeechTextModule, context);
        this.g = qUIManager;
        this.h = visualSpeechTextModule;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
