package X;

import X.C554370Lhw;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;

/* renamed from: X.0u8V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1696360u8V<T, K extends C554370Lhw<T>, VM extends BaseDataFlowViewModel<T, K>> extends InterfaceC1696870u9K<T, K, VM> {
    void addOnDialogAppearanceCallback(InterfaceC1698140uBN interfaceC1698140uBN);

    void hide();

    void removeOnDialogAppearanceCallback(InterfaceC1698140uBN interfaceC1698140uBN);

    void show(FragmentManager fragmentManager, PocketDialogShowType pocketDialogShowType);

    void show(FragmentManager fragmentManager, Aweme aweme, PocketDialogShowType pocketDialogShowType);

    void updateCurrentAweme(Aweme aweme);
}
