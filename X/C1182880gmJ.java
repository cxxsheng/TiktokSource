package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0100000_3;
import Y.AObserverS256S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.model.AiProductSearchModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182880gmJ extends C0OBJ {
    public final ECAiSearchResultFragment a;
    public C1183260gmv b;
    public ViewGroup c;
    public View d;
    public DuxTextView e;
    public ViewGroup f;
    public ViewGroup g;
    public SmartImageView h;
    public DuxTextView i;
    public DuxTextView j;
    public View k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Object] */
    public final void LLJJL() {
        String originAiProductInfo;
        String mainPicUrl;
        String title;
        DuxTextView duxTextView;
        String originAiProductInfo2;
        C1183260gmv c1183260gmv = this.b;
        String keyword = null;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        ECSearchParam eCSearchParam = c1183260gmv.c;
        if (eCSearchParam != null) {
            originAiProductInfo = eCSearchParam.getOriginAiProductInfo();
        } else {
            originAiProductInfo = null;
        }
        if (originAiProductInfo != null) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                C1183260gmv c1183260gmv2 = this.b;
                if (c1183260gmv2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1183260gmv2 = null;
                }
                Gson gson = c1183260gmv2.b;
                C1183260gmv c1183260gmv3 = this.b;
                if (c1183260gmv3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1183260gmv3 = null;
                }
                ECSearchParam eCSearchParam2 = c1183260gmv3.c;
                if (eCSearchParam2 != null) {
                    originAiProductInfo2 = eCSearchParam2.getOriginAiProductInfo();
                } else {
                    originAiProductInfo2 = null;
                }
                objectRef.element = gson.fromJson(originAiProductInfo2, AiProductSearchModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchTopBarPresenter", "biv", "java/lang/Exception", ProfileManager.VERSION);
            }
            AiProductSearchModel aiProductSearchModel = (AiProductSearchModel) objectRef.element;
            if (aiProductSearchModel != null && (title = aiProductSearchModel.getTitle()) != null && (duxTextView = this.i) != null) {
                duxTextView.setText(title);
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                AiProductSearchModel aiProductSearchModel2 = (AiProductSearchModel) objectRef.element;
                if (aiProductSearchModel2 == null || (mainPicUrl = aiProductSearchModel2.getMainPicUrl()) == null) {
                    mainPicUrl = "";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(mainPicUrl);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            DuxTextView duxTextView2 = this.j;
            if (duxTextView2 != null) {
                C1183260gmv c1183260gmv4 = this.b;
                if (c1183260gmv4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1183260gmv4 = null;
                }
                ECSearchParam eCSearchParam3 = c1183260gmv4.c;
                if (eCSearchParam3 != null) {
                    keyword = eCSearchParam3.getKeyword();
                }
                duxTextView2.setText(keyword);
            }
            View view = this.k;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 279));
            }
            ViewGroup viewGroup3 = this.g;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new ACListenerS16S0200000_2(objectRef, this, 306));
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        ViewGroup viewGroup5 = this.f;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(8);
        }
        DuxTextView duxTextView3 = this.e;
        if (duxTextView3 != null) {
            C1183260gmv c1183260gmv5 = this.b;
            if (c1183260gmv5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1183260gmv5 = null;
            }
            ECSearchParam eCSearchParam4 = c1183260gmv5.c;
            if (eCSearchParam4 != null) {
                keyword = eCSearchParam4.getKeyword();
            }
            duxTextView3.setText(keyword);
        }
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 280));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1182880gmJ(ECAiSearchResultFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        this.a = baseFragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = (C1183260gmv) getQContext().vmOfFragment(C1183260gmv.class);
        this.c = (ViewGroup) getQuery().find(R.id.sah).viewNullable();
        this.d = getQuery().find(R.id.an__res_0x7f0a08d2).viewNullable();
        this.e = (DuxTextView) getQuery().find(R.id.tv_title).viewNullable();
        this.f = (ViewGroup) getQuery().find(R.id.uu3).viewNullable();
        this.g = (ViewGroup) getQuery().find(R.id.usk).viewNullable();
        this.h = (SmartImageView) getQuery().find(R.id.uso).viewNullable();
        this.i = (DuxTextView) getQuery().find(R.id.uuj).viewNullable();
        this.j = (DuxTextView) getQuery().find(R.id.uux).viewNullable();
        this.k = getQuery().find(R.id.cy4).viewNullable();
        LLJJL();
        C1183260gmv c1183260gmv = this.b;
        if (c1183260gmv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1183260gmv = null;
        }
        c1183260gmv.f.observe(C0OBO.LIZJ(getQContext()), new AObserverS256S0100000_26(this, 6));
    }
}
