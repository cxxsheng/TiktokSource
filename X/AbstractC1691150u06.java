package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1691150u06 {
    public final IFeedBottomBtnAbility a;
    public Aweme b;
    public VideoItemParams c;
    public QContext d;

    public final LifecycleOwner LIZ() {
        FragmentActivity fragmentActivityActivity;
        QUIManager uiManager;
        Fragment fragment;
        Fragment fragment2;
        Fragment fragment3;
        Fragment fragment4;
        QUIManager uiManager2;
        QUIManager uiManager3;
        QUIManager uiManager4;
        QUIManager uiManager5;
        QUIManager uiManager6;
        QContext qContext = this.d;
        Fragment fragment5 = null;
        if (qContext != null) {
            fragmentActivityActivity = qContext.activity();
        } else {
            fragmentActivityActivity = null;
        }
        QContext qContext2 = this.d;
        if (qContext2 != null && (uiManager = qContext2.getUiManager()) != null && uiManager.getFragment() != null) {
            QContext qContext3 = this.d;
            if (qContext3 != null && (uiManager6 = qContext3.getUiManager()) != null) {
                fragment = uiManager6.getFragment();
            } else {
                fragment = null;
            }
            Intrinsics.checkNotNull(fragment);
            if (fragment.isAdded()) {
                QContext qContext4 = this.d;
                if (qContext4 != null && (uiManager5 = qContext4.getUiManager()) != null) {
                    fragment2 = uiManager5.getFragment();
                } else {
                    fragment2 = null;
                }
                Intrinsics.checkNotNull(fragment2);
                if (!fragment2.isDetached()) {
                    QContext qContext5 = this.d;
                    if (qContext5 != null && (uiManager4 = qContext5.getUiManager()) != null) {
                        fragment3 = uiManager4.getFragment();
                    } else {
                        fragment3 = null;
                    }
                    Intrinsics.checkNotNull(fragment3);
                    if (!fragment3.isRemoving()) {
                        QContext qContext6 = this.d;
                        if (qContext6 != null && (uiManager3 = qContext6.getUiManager()) != null) {
                            fragment4 = uiManager3.getFragment();
                        } else {
                            fragment4 = null;
                        }
                        Intrinsics.checkNotNull(fragment4);
                        if (fragment4.getActivity() != null) {
                            QContext qContext7 = this.d;
                            if (qContext7 != null && (uiManager2 = qContext7.getUiManager()) != null) {
                                fragment5 = uiManager2.getFragment();
                            }
                            Intrinsics.checkNotNull(fragment5);
                            if (fragment5.getViewLifecycleOwnerLiveData().getValue() != null) {
                                LifecycleOwner value = fragment5.getViewLifecycleOwnerLiveData().getValue();
                                Intrinsics.checkNotNull(value);
                                return value;
                            }
                            return fragment5;
                        }
                        return fragmentActivityActivity;
                    }
                    return fragmentActivityActivity;
                }
                return fragmentActivityActivity;
            }
            return fragmentActivityActivity;
        }
        return fragmentActivityActivity;
    }

    public AbstractC1691150u06(IFeedBottomBtnAbility feedBottomActionAbility) {
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
        this.a = feedBottomActionAbility;
    }

    public void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.b = aweme;
        this.c = videoItemParams;
        this.d = qContext;
    }
}
