package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1073940dwb extends C818150VwQ {
    public Context a;
    public View b;
    public Fragment c;
    public VideoItemParams d;
    public FeedItemFragmentVM e;
    public C1655810t56 f;
    public String g = "";
    public Aweme h;
    public Aweme i;

    public void bind(VideoItemParams videoItemParams) {
    }

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void unBind() {
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        unBind();
    }

    public final Context T() {
        Context context = this.a;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    @Override // X.C818150VwQ
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.f = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.d = videoItemParams;
        Context context = getQContext().context();
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.a = context;
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.b = view;
        initView(getView());
        bind(this.d);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Fragment fragment;
        String eventType;
        Aweme aweme;
        super.mustBind(qModel, qUIManager);
        Aweme awemeLJJJJI = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.d = videoItemParams;
        VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
        if (videoItemParams2 != null) {
            fragment = videoItemParams2.fragment;
        } else {
            fragment = null;
        }
        this.c = fragment;
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        this.g = eventType;
        VideoItemParams videoItemParams3 = this.d;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        this.h = aweme;
        VideoItemParams videoItemParams4 = this.d;
        if (videoItemParams4 != null) {
            awemeLJJJJI = videoItemParams4.LJJJJI();
        }
        this.i = awemeLJJJJI;
    }
}
