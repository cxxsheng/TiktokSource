package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment;
import com.bytedance.android.livesdk.livecommerce.playback.list.PlaybackPromotionListRootModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* renamed from: X.0OG9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG9 extends PrerenderDialogFragment implements QViewModelOwner, C0OGQ {
    public static final /* synthetic */ int j = 0;
    public C0OGK d;
    public C620420OEz g;
    public boolean h;
    public final /* synthetic */ C0OGA c = new C0OGA();
    public final C0OG8 e = new ViewModelProvider.Factory() { // from class: X.0OG8
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (modelClass.isAssignableFrom(C0OGK.class)) {
                C0OG9 c0og9 = this.a;
                C620420OEz c620420OEz = c0og9.g;
                if (c620420OEz != null) {
                    return new C0OGK(c620420OEz, c0og9);
                }
                modelClass.newInstance();
            }
            T tNewInstance = modelClass.newInstance();
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        }
    };
    public final QUIManager f = new QUIManager();

    @Override // X.C0OGQ
    public final void LJLLILLLL() {
        this.c.LJLLILLLL();
    }

    @Override // X.C0OGQ
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/playback/list/PlaybackPromotionListFragment";
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlaybackPromotionListFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final Integer getDialogStyle() {
        return Integer.valueOf(R.style.__res_0x7f12046f);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.h = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        LJLLILLLL();
        C0OGK c0ogk = this.d;
        if (c0ogk != null) {
            c0ogk.LJLLILLLL();
        }
        this.f.unbind(PlaybackPromotionListRootModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        AppCompatDialog dialog = getDialog();
        if (dialog != null && this.h && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120219);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        if (this.g == null) {
            dismiss();
            return;
        }
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b351259", string);
        setContentHeight(SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT());
        AppCompatDialog dialog = getDialog();
        if (dialog != null) {
            dialog.supportRequestWindowFeature(1);
        }
        setWindowAnimation(R.style.__res_0x7f120218, 300L);
        this.d = (C0OGK) new ViewModelProvider(this, this.e).get(C0OGK.class);
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f.bind(PlaybackPromotionListRootModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.f;
        PlaybackPromotionListRootModule playbackPromotionListRootModule = new PlaybackPromotionListRootModule(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init((QUIModule) playbackPromotionListRootModule, contextRequireContext, true);
        this.f.setFragment(this);
        return this.f.rootView();
    }
}
