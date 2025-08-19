package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.debug.DebugInfoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DebugInfoView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807810Vfk extends C818150VwQ {
    public DebugInfoView a;
    public Aweme b;

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new Observer() { // from class: X.0Vfl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String extra;
                Boolean bool = (Boolean) obj;
                DebugInfoModule.a.getClass();
                if (!DebugInfoModule.b) {
                    C807810Vfk c807810Vfk = this.a;
                    if (c807810Vfk.a != null && c807810Vfk.b != null && bool.booleanValue()) {
                        Aweme aweme = this.a.b;
                        String extra2 = null;
                        if (aweme != null) {
                            extra = aweme.getExtra();
                        } else {
                            extra = null;
                        }
                        if (TextUtils.isEmpty(extra)) {
                            ViewUtils.LJIILIIL(this.a.a, 8);
                            return;
                        }
                        ViewUtils.LJIILIIL(this.a.a, 0);
                        C807810Vfk c807810Vfk2 = this.a;
                        DebugInfoView debugInfoView = c807810Vfk2.a;
                        if (debugInfoView == null) {
                            return;
                        }
                        Aweme aweme2 = c807810Vfk2.b;
                        if (aweme2 != null) {
                            extra2 = aweme2.getExtra();
                        }
                        debugInfoView.setContent(extra2);
                    }
                }
            }
        });
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        if (qModel == null) {
            return;
        }
        this.a = (DebugInfoView) getQuery().find(R.id.fp5).view();
        this.b = ((VideoItemParams) qModel).getAweme();
    }
}
