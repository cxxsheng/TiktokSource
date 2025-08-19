package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.playback.interaction.ExplainPlaybackInteractionRequest;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* renamed from: X.0OFM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFM extends AbsFragment implements QViewModelOwner, IExplainPlaybackFragment {
    public static String k = "";
    public ExplainPlaybackUIModule d;
    public ExplainPlaybackViewModel e;
    public ExplainPlaybackVideoViewModel f;
    public C0OFL g;
    public boolean h;
    public final QUIManager c = new QUIManager();
    public final C620540OFl j = new ViewModelProvider.Factory() { // from class: X.0OFl
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [X.0OGZ] */
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (modelClass.isAssignableFrom(ExplainPlaybackViewModel.class)) {
                return new ExplainPlaybackViewModel(new InterfaceC620350OEs() { // from class: X.0OGZ
                    public InterfaceC620690OGa LIZ = C0OH6.LIZ(C2400341Ir7.LIZ().LJII.LJI);

                    @Override // X.InterfaceC620350OEs
                    public final ExplainReplayResponse LIZ(ExplainPlaybackRequest explainPlaybackRequest) {
                        C620210OEe.LIZIZ("ExplainPlaybackRepository", "getPromotionCommentaryResponseV2");
                        if (explainPlaybackRequest == null) {
                            return null;
                        }
                        FilterNullArrayList filterNullArrayListLIZ = ExplainPlaybackUtils.LIZ(explainPlaybackRequest);
                        InterfaceC620690OGa interfaceC620690OGa = this.LIZ;
                        if (interfaceC620690OGa == null) {
                            return null;
                        }
                        String URL_API_PROMOTION_COMMENTARY_V2 = C0OYD.LJJJJJ;
                        Intrinsics.checkNotNullExpressionValue(URL_API_PROMOTION_COMMENTARY_V2, "URL_API_PROMOTION_COMMENTARY_V2");
                        Observable observableLIZ = interfaceC620690OGa.LIZ(filterNullArrayListLIZ, null, ExplainReplayResponse.class, URL_API_PROMOTION_COMMENTARY_V2);
                        if (observableLIZ == null) {
                            return null;
                        }
                        return (ExplainReplayResponse) observableLIZ.blockingFirst();
                    }

                    @Override // X.InterfaceC620350OEs
                    public final C1902520zV1 LIZIZ(ExplainPlaybackInteractionRequest requestParams) {
                        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                        C620210OEe.LIZIZ("ExplainPlaybackRepository", "getCommentaryInteractionResponse");
                        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                        if (C624970OWm.LJFF()) {
                            filterNullArrayList.add(new C19884812kN("author_id", "0"));
                            filterNullArrayList.add(new C19884812kN("author_open_id", requestParams.getAuthorId()));
                        } else {
                            filterNullArrayList.add(new C19884812kN("author_id", requestParams.getAuthorId()));
                        }
                        filterNullArrayList.add(new C19884812kN("promotion_id", requestParams.getPromotionId()));
                        filterNullArrayList.add(new C19884812kN("product_id", requestParams.getProductId()));
                        filterNullArrayList.add(new C19884812kN("room_id", requestParams.getRoomId()));
                        filterNullArrayList.add(new C19884812kN("shop_id", requestParams.getShopId()));
                        filterNullArrayList.add(new C19884812kN("author_id", requestParams.getAuthorId()));
                        filterNullArrayList.add(new C19884812kN("source_page", requestParams.getSourcePage()));
                        InterfaceC620690OGa interfaceC620690OGa = this.LIZ;
                        if (interfaceC620690OGa == null) {
                            return null;
                        }
                        String URL_API_PROMOTION_COMMENTARY_INTERACTION = C0OYD.LJJJJJL;
                        Intrinsics.checkNotNullExpressionValue(URL_API_PROMOTION_COMMENTARY_INTERACTION, "URL_API_PROMOTION_COMMENTARY_INTERACTION");
                        Observable observableLIZIZ = interfaceC620690OGa.LIZIZ(filterNullArrayList, null, C1902520zV1.class, URL_API_PROMOTION_COMMENTARY_INTERACTION);
                        if (observableLIZIZ == null) {
                            return null;
                        }
                        return (C1902520zV1) observableLIZIZ.blockingFirst();
                    }
                }, this.a.getArguments(), new C0OF1(0));
            }
            T tNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        }
    };

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/playback/main/ExplainPlaybackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExplainPlaybackFragment";
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final void onHolderPause() {
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final Fragment self() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.j;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(C0OFM.class, "a1.b3390", true);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final void onPageSelected() {
        if (this.g != null && isViewValid()) {
            this.c.bind(ExplainPlaybackUIModule.class, null);
            C0OFL c0ofl = this.g;
            if (c0ofl != null) {
                c0ofl.LIZ();
                return;
            }
            return;
        }
        this.h = true;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final void onViewHolderUnSelected() {
        C0OFL c0ofl = this.g;
        if (c0ofl != null) {
            C620210OEe.LIZIZ("ExplainPlaybackSearchActions", "onViewHolderUnSelected");
            ExplainPlaybackViewModel explainPlaybackViewModel = c0ofl.LIZ;
            if (explainPlaybackViewModel != null) {
                C2330211G3c.LIZLLL(explainPlaybackViewModel, C620500OFh.LIZ);
            }
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final void resumeVideoPlayback() {
        C0OFL c0ofl = this.g;
        if (c0ofl != null) {
            C620210OEe.LIZIZ("ExplainPlaybackSearchActions", "resumeVideoPlayback");
            ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = c0ofl.LIZIZ;
            if (explainPlaybackVideoViewModel != null) {
                C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, C0OF8.LIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 java.lang.Long) = (r2v0 java.lang.Long), (r2v3 java.lang.Long) binds: [B:10:0x001a, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHolderResume() {
        /*
            r4 = this;
            boolean r0 = r4.isViewValid()
            if (r0 == 0) goto L36
            X.0OFL r3 = r4.g
            if (r3 == 0) goto L36
            java.lang.String r1 = "ExplainPlaybackSearchActions"
            java.lang.String r0 = "onHolderResume"
            X.C620210OEe.LIZIZ(r1, r0)
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r0 = r3.LIZ
            r2 = 0
            if (r0 == 0) goto L39
            com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams r0 = r0.i
        L18:
            X.0OG0 r1 = X.C0OG0.LIZ
            if (r0 == 0) goto L37
            java.lang.Long r2 = r0.getReplayViewNum()
            com.bytedance.android.ec.model.playback.ReplayCards r0 = r0.getReplayCards()
            if (r0 == 0) goto L37
            int r0 = r0.getProductReplayCnt()
        L2a:
            r1.LJII(r0, r2)
            com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel r1 = r3.LIZIZ
            if (r1 == 0) goto L36
            X.0OF8 r0 = X.C0OF8.LIZ
            X.C2330211G3c.LIZLLL(r1, r0)
        L36:
            return
        L37:
            r0 = 0
            goto L2a
        L39:
            r0 = r2
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OFM.onHolderResume():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ExplainPlaybackViewModel explainPlaybackViewModel = this.e;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, new C620470OFe(true));
        }
        if (this.g != null) {
            if (this.h) {
                this.c.bind(ExplainPlaybackUIModule.class, null);
                C0OFL c0ofl = this.g;
                if (c0ofl != null) {
                    c0ofl.LIZ();
                }
                this.h = false;
                return;
            }
            return;
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.f;
        if (explainPlaybackVideoViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, C0OFA.LIZ);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final Surface getSurface() {
        List<QUIModule> subModules;
        ExplainPlaybackVideoUIModule explainPlaybackVideoUIModule;
        ExplainPlaybackUIModule explainPlaybackUIModule = this.d;
        if (explainPlaybackUIModule == null || (subModules = explainPlaybackUIModule.getSubModules()) == null) {
            return null;
        }
        for (QUIModule qUIModule : subModules) {
            if ((qUIModule instanceof ExplainPlaybackVideoUIModule) && (explainPlaybackVideoUIModule = (ExplainPlaybackVideoUIModule) qUIModule) != null) {
                ExplainPlaybackVideoPresenter explainPlaybackVideoPresenter = explainPlaybackVideoUIModule.b;
                if (explainPlaybackVideoPresenter == null) {
                    return null;
                }
                C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "getSurface");
                C0OFP c0ofp = explainPlaybackVideoPresenter.a;
                if (c0ofp == null) {
                    return null;
                }
                Surface surface = c0ofp.LIZIZ.getSurface();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSurface:");
                sb.append(surface);
                C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
                return surface;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final TextureView getVideoView() {
        List<QUIModule> subModules;
        ExplainPlaybackVideoUIModule explainPlaybackVideoUIModule;
        ExplainPlaybackUIModule explainPlaybackUIModule = this.d;
        if (explainPlaybackUIModule == null || (subModules = explainPlaybackUIModule.getSubModules()) == null) {
            return null;
        }
        for (QUIModule qUIModule : subModules) {
            if ((qUIModule instanceof ExplainPlaybackVideoUIModule) && (explainPlaybackVideoUIModule = (ExplainPlaybackVideoUIModule) qUIModule) != null) {
                ExplainPlaybackVideoPresenter explainPlaybackVideoPresenter = explainPlaybackVideoUIModule.b;
                if (explainPlaybackVideoPresenter == null) {
                    return null;
                }
                C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "getTextureView");
                C0OFP c0ofp = explainPlaybackVideoPresenter.a;
                if (c0ofp == null) {
                    return null;
                }
                TextureView textureView = c0ofp.LIZIZ.getTextureView();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTextureView:");
                sb.append(textureView);
                C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
                return textureView;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        this.c.unbind(ExplainPlaybackUIModule.class);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.e;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, new C620470OFe(false));
        }
        if (!C0OFF.LJ) {
            if (!C0OFF.LJFF) {
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C0OFF.LIZ);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZ("render_start");
                }
                C0OFF.LJFF = true;
            }
            C0OFF.LIZJ();
            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(C0OFF.LIZ);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.LIZIZ("destroy_view", "not_complete_load_reason");
            }
            C0OFF.LJ(false);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment
    public final void onProgressChange(float f) {
        C0OFL c0ofl = this.g;
        if (c0ofl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressChange:");
            sb.append(f);
            C620210OEe.LIZIZ("ExplainPlaybackSearchActions", StringBuilderCache.release(sb));
            ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = c0ofl.LIZIZ;
            if (explainPlaybackVideoViewModel != null) {
                C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, new C0OF5(f));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00be A[PHI: r5 r6
      0x00be: PHI (r5v2 java.lang.String) = 
      (r5v1 java.lang.String)
      (r5v4 java.lang.String)
      (r5v4 java.lang.String)
      (r5v4 java.lang.String)
      (r5v4 java.lang.String)
     binds: [B:67:0x0159, B:47:0x00ae, B:49:0x00b4, B:50:0x00b6, B:52:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r6v4 java.lang.String) = 
      (r6v0 java.lang.String)
      (r6v6 java.lang.String)
      (r6v6 java.lang.String)
      (r6v6 java.lang.String)
      (r6v6 java.lang.String)
     binds: [B:67:0x0159, B:47:0x00ae, B:49:0x00b4, B:50:0x00b6, B:52:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OFM.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String enterScene;
        C620530OFk c620530OFk;
        LogExtraData logExtraData;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.c.setFragment(this);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.e;
        if (explainPlaybackViewModel != null && (c620530OFk = explainPlaybackViewModel.h) != null && (logExtraData = c620530OFk.LIZLLL) != null) {
            enterScene = logExtraData.getEnterScene();
        } else {
            enterScene = null;
        }
        ExplainPlaybackUIModule explainPlaybackUIModule = new ExplainPlaybackUIModule(this, enterScene);
        QUIManager qUIManager = this.c;
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init((QUIModule) explainPlaybackUIModule, context, true);
        if (this.g == null) {
            this.c.bind(ExplainPlaybackUIModule.class, null);
        }
        this.d = explainPlaybackUIModule;
        return this.c.rootView();
    }
}
