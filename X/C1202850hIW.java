package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BasicInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.module.SearchAiInputRootModule;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceMaskModule;
import com.ss.android.ugc.aweme.search.component.ui.presenter.AiInputHandleScrollHideKeyboardPresenter;
import com.ss.android.ugc.aweme.search.component.ui.presenter.AiInputHandleVoiceInterruptPresenter;
import com.ss.android.ugc.aweme.search.component.ui.presenter.CommunicationPresenter;
import com.ss.android.ugc.aweme.search.component.ui.presenter.HideInputContentWhenKeyboardHidePresenter;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202850hIW extends AbstractC1075090dyS {
    public static final /* synthetic */ int f = 0;
    public InterfaceC1195530h6i e;

    @Override // X.AbstractC1075090dyS
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2f06;
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/component/ui/CommonSearchInputFragment";
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommonSearchInputFragment";
    }

    @Override // X.AbstractC1075090dyS
    public final C895710YyE vV() {
        final Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        return new C895710YyE(this, arguments) { // from class: X.0Z1A
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "owner");
                Intrinsics.checkNotNullParameter(arguments, "bundle");
            }
        };
    }

    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        Serializable serializable;
        BaseAiInputConfig basicInputConfig;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("config_key");
        } else {
            serializable = null;
        }
        if (serializable instanceof BaseAiInputConfig) {
            basicInputConfig = (BaseAiInputConfig) serializable;
        } else {
            basicInputConfig = null;
        }
        if (basicInputConfig == null) {
            basicInputConfig = new BasicInputConfig(R.layout.__res_0x7f0d021a, null);
        }
        return CollectionsKt__CollectionsKt.mutableListOf(new AiInputVoiceMaskModule(basicInputConfig.getVoiceConfig()), new SearchAiInputRootModule(new C1208680hRv(new C1207550hQ6(), null), basicInputConfig));
    }

    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        BaseAiInputConfig basicInputConfig;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("config_key");
        }
        if (!(serializable instanceof BaseAiInputConfig) || (basicInputConfig = (BaseAiInputConfig) serializable) == null) {
            basicInputConfig = new BasicInputConfig(R.layout.__res_0x7f0d021a, null);
        }
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CommunicationPresenter(this.e, basicInputConfig));
        qGroupPresenter2.add(new AiInputHandleScrollHideKeyboardPresenter());
        qGroupPresenter2.add(new AiInputHandleVoiceInterruptPresenter(this, basicInputConfig.getGetAsrState()));
        if (basicInputConfig.getShouldUseAutoHideWhenFold()) {
            qGroupPresenter2.add(new HideInputContentWhenKeyboardHidePresenter());
        }
        return qGroupPresenter2;
    }
}
