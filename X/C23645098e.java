package X;

import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23645098e extends QPresenter {
    public final Fragment a;
    public boolean b;

    public C23645098e(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) {
        this.b = C23646098f.LIZ();
        final C05UZ c05uz = (C05UZ) ViewModelProviders.of(this.a).get(C05UZ.class);
        final MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
        if (morePanelCommonItemView != null) {
            morePanelCommonItemView.H1(this.b, new CompoundButton.OnCheckedChangeListener() { // from class: X.098d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    LandscapeFeedItem landscapeFeedItem;
                    C23645098e c23645098e = this.a;
                    if (c23645098e.b != z) {
                        c23645098e.b = z;
                        C23646098f.LIZ.storeBoolean("key_subtitle", z);
                        c05uz.n.setValue(Boolean.valueOf(this.a.b));
                        Lazy lazy = SubtitleAndTranslationMobHelper.LIZ;
                        QModel qModel2 = qModel;
                        Aweme aweme = null;
                        if ((qModel2 instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel2) != null) {
                            aweme = landscapeFeedItem.getAweme();
                        }
                        SubtitleAndTranslationMobHelper.LIZIZ(C23646098f.LIZIZ(), aweme, "landscape_mode", this.a.b);
                        DuxSwitch switchTail = morePanelCommonItemView.getSwitchTail();
                        if (switchTail != null) {
                            switchTail.setChecked(z);
                        }
                    }
                }
            });
        }
    }
}
