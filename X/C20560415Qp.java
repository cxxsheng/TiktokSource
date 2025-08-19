package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.AbsFragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.base.CommentApiCenter;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentCacheManagerNew;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.root.CommentRootUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20560415Qp extends AbsFragment {
    public C15PQ c;
    public CommentParams d;
    public final CommentViewModelV2 e = new CommentViewModelV2();
    public CommentCacheManagerOld f;
    public CommentCacheManagerNew g;

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/commentv2/CommentFragmentV2";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentFragmentV2";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        CommentCacheManagerNew commentCacheManagerNew;
        super.onDestroy();
        C20561115Qw.LIZ.clear();
        CommentViewModelV2 commentViewModelV2 = this.e;
        CommentParams commentParams = commentViewModelV2.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = commentViewModelV2.s;
            if (commentDataManagerNew != null && (commentCacheManagerNew = commentDataManagerNew.LJFF) != null) {
                ((CompositeDisposable) commentCacheManagerNew.LIZ.getValue()).dispose();
                ((LinkedHashMap) commentCacheManagerNew.LIZJ).clear();
            }
        } else {
            C15SF c15sf = commentViewModelV2.r;
            CommentCacheManagerOld commentCacheManagerOld = c15sf.LJFF;
            if (commentCacheManagerOld != null && !C359220Dvx.LIZ()) {
                commentCacheManagerOld.LIZLLL.clear();
                commentCacheManagerOld.LJI = true;
                commentCacheManagerOld.LJFF = true;
                commentCacheManagerOld.LJ = true;
            }
            ECommerceLogUtil.INSTANCE.iForCommentScene(c15sf.LIZIZ, "clearCache()");
        }
        ECommerceLogUtil.INSTANCE.iForCommentScene("CommentFragmentV2", "onDestroy");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object obj;
        CommentParams commentParams;
        CommentCacheManagerOld commentCacheManagerOld;
        int marginBottom;
        Context context;
        DoubleColorBallStatusView doubleColorBallStatusView;
        CommentQuestionnaireLayout commentQuestionnaireLayout;
        CommentApiCenter commentApiCenter;
        BaseCommentLogic baseCommentLogic;
        CommentApiCenter commentApiCenter2;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECommerceLogUtil.INSTANCE.iForCommentScene("CommentFragmentV2", "onViewCreated");
        Bundle arguments = getArguments();
        LinearLayout linearLayout = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (obj instanceof CommentParams) {
            commentParams = (CommentParams) obj;
        } else {
            commentParams = null;
        }
        this.d = commentParams;
        if (commentParams != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0DFG.LIZ(contextRequireContext, C0DMW.LIZ(commentParams));
        }
        Context context2 = getContext();
        if (context2 != null) {
            CommentViewModelV2 commentViewModelV2 = this.e;
            commentViewModelV2.getClass();
            commentViewModelV2.o = context2;
        }
        CommentViewModelV2 commentViewModelV22 = this.e;
        CommentParams commentParams2 = this.d;
        CommentCacheManagerOld commentCacheManagerOld2 = this.f;
        CommentCacheManagerNew commentCacheManagerNew = this.g;
        commentViewModelV22.u = commentParams2;
        boolean z = true;
        if (commentParams2 != null && commentParams2.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = new CommentDataManagerNew(commentViewModelV22);
            commentViewModelV22.s = commentDataManagerNew;
            if (commentCacheManagerNew == null) {
                commentCacheManagerNew = new CommentCacheManagerNew();
            }
            commentDataManagerNew.LJFF = commentCacheManagerNew;
        } else {
            C15SF c15sf = commentViewModelV22.r;
            c15sf.getClass();
            if (!C0DSK.LIZIZ() && (commentCacheManagerOld = c15sf.LJFF) != null) {
                String currentMonitorName = c15sf.LIZ.LIZJ();
                Intrinsics.checkNotNullParameter(currentMonitorName, "currentMonitorName");
                commentCacheManagerOld.LJII = currentMonitorName;
            }
            C15SF c15sf2 = commentViewModelV22.r;
            if (commentCacheManagerOld2 != null) {
                c15sf2.LJFF = commentCacheManagerOld2;
            } else {
                c15sf2.getClass();
                c15sf2.LJFF = new CommentCacheManagerOld();
            }
        }
        this.e.b = C02YD.LIZ();
        this.e.g = SettingKeys.getEC_COMMERCE_COMMENT_LOAD_MORE();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        CommentParams commentParams3 = this.d;
        if (commentParams3 != null) {
            marginBottom = commentParams3.getMarginBottom();
        } else {
            marginBottom = 0;
        }
        layoutParams2.bottomMargin = marginBottom;
        CommentParams commentParams4 = this.d;
        if (commentParams4 == null || !commentParams4.isTagRevisionPlusStyle3()) {
            z = false;
        }
        if (z) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            view.setBackgroundColor(companion.getColor(context3, R.color.white));
        } else {
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            view.setBackgroundColor(companion2.getColor(context4, R.color.__res_0x7f060ad3));
        }
        View viewLIZ = C0DYR.LIZ(R.layout.__res_0x7f0d0c75, "CommentFragmentV2", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmz));
        CommentApiCenter commentApiCenter3 = new CommentApiCenter();
        commentApiCenter3.LIZ(this.e);
        this.c = new C15PQ(commentApiCenter3, this);
        CommentRootUI commentRootUI = new CommentRootUI();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C15PQ c15pq = this.c;
        commentRootUI.j = lifecycle;
        commentRootUI.d = viewLIZ;
        commentRootUI.h = c15pq;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        commentRootUI.e = context;
        C15PQ c15pq2 = commentRootUI.h;
        if (c15pq2 != null && (commentApiCenter2 = c15pq2.LIZ) != null) {
            for (C11KZ c11kz : commentApiCenter2.LIZIZ()) {
                if (c11kz instanceof CommentViewModelV2) {
                    break;
                }
            }
            c11kz = null;
        } else {
            c11kz = null;
        }
        if (!(c11kz instanceof CommentViewModelV2)) {
            c11kz = null;
        }
        commentRootUI.f = (CommentViewModelV2) c11kz;
        if (viewLIZ != null) {
            doubleColorBallStatusView = (DoubleColorBallStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.gsp);
        } else {
            doubleColorBallStatusView = null;
        }
        commentRootUI.k = doubleColorBallStatusView;
        if (viewLIZ != null) {
            commentQuestionnaireLayout = (CommentQuestionnaireLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.gta);
        } else {
            commentQuestionnaireLayout = null;
        }
        commentRootUI.l = commentQuestionnaireLayout;
        if (viewLIZ != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ozw);
        }
        commentRootUI.f7016m = linearLayout;
        BaseCommentLogic baseCommentLogic2 = commentRootUI.b;
        if ((baseCommentLogic2 instanceof BaseCommentLogic) && (baseCommentLogic = baseCommentLogic2) != null) {
            baseCommentLogic.LIZJ = c15pq;
        }
        C15PQ c15pq3 = commentRootUI.h;
        if (c15pq3 != null && (commentApiCenter = c15pq3.LIZ) != null) {
            commentApiCenter.LIZ(commentRootUI);
        }
        getLifecycle().addObserver(commentRootUI);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C0DSK.LIZLLL()) {
            view = (View) ((ConcurrentHashMap) CommentPreloadHelper.LIZ.getValue()).remove(Integer.valueOf(R.layout.__res_0x7f0d0c73));
        } else {
            view = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentFragmentV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated, hasCacheView: ");
        boolean z2 = true;
        if (view != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", getViewCost: ");
        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb.append(j);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C15UM c15um = C15UM.LIZ;
        if (view == null) {
            z2 = false;
        }
        Context context = getContext();
        c15um.getClass();
        C0DYS c0dys = new C0DYS();
        c0dys.a = z2;
        c0dys.b = -1L;
        c0dys.c = j;
        C0DMV.LIZIZ(c0dys, context, null);
        if (view == null) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return companion.get(contextRequireContext).getView(R.layout.__res_0x7f0d0c73, viewGroup, false);
        }
        return view;
    }
}
