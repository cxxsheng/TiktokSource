package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.view.render.controller.common.YataPerfLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355920Dqd extends AbstractC356530Drc {
    public static final C355920Dqd LIZ = new C355920Dqd();

    public final C355560Dq3 LIZ(ConstraintLayout rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int iGenerateViewId = ViewCompat.generateViewId();
        LinearLayout linearLayout = new LinearLayout(rootView.getContext());
        linearLayout.setId(iGenerateViewId);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.bytedance.android.shopping.abscontainer.arch.core.layout.DefaultPageStructLayout.composeLayout()");
        linearLayout.setOrientation(1);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.topToTop = 0;
        rootView.addView(linearLayout, layoutParams);
        int iGenerateViewId2 = ViewCompat.generateViewId();
        LinearLayout linearLayout2 = new LinearLayout(rootView.getContext());
        linearLayout2.setId(iGenerateViewId2);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.shopping.abscontainer.arch.core.layout.DefaultPageStructLayout.composeLayout()");
        linearLayout2.setOrientation(1);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams2.bottomToBottom = 0;
        rootView.addView(linearLayout2, layoutParams2);
        RecyclerView recyclerView = new RecyclerView(rootView.getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(rootView.getContext()));
        recyclerView.setClipChildren(false);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, 0);
        layoutParams3.topToBottom = iGenerateViewId;
        layoutParams3.bottomToTop = iGenerateViewId2;
        rootView.addView(recyclerView, layoutParams3);
        int iGenerateViewId3 = ViewCompat.generateViewId();
        LinearLayout linearLayout3 = new LinearLayout(rootView.getContext());
        linearLayout3.setId(iGenerateViewId3);
        SceneContextHookUtil.setViewInvokePoint(linearLayout3, "com.bytedance.android.shopping.abscontainer.arch.core.layout.DefaultPageStructLayout.composeLayout()");
        linearLayout3.setOrientation(1);
        linearLayout3.setVisibility(8);
        rootView.addView(linearLayout3, new ConstraintLayout.LayoutParams(-2, -2));
        int iGenerateViewId4 = ViewCompat.generateViewId();
        LinearLayout linearLayout4 = new LinearLayout(rootView.getContext());
        linearLayout4.setId(iGenerateViewId4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout4, "com.bytedance.android.shopping.abscontainer.arch.core.layout.DefaultPageStructLayout.composeLayout()");
        linearLayout4.setOrientation(1);
        linearLayout4.setVisibility(8);
        rootView.addView(linearLayout4, new ConstraintLayout.LayoutParams(-2, -2));
        int iGenerateViewId5 = ViewCompat.generateViewId();
        LinearLayout linearLayout5 = new LinearLayout(rootView.getContext());
        linearLayout5.setId(iGenerateViewId5);
        SceneContextHookUtil.setViewInvokePoint(linearLayout5, "com.bytedance.android.shopping.abscontainer.arch.core.layout.DefaultPageStructLayout.composeLayout()");
        linearLayout5.setOrientation(1);
        linearLayout5.setVisibility(8);
        rootView.addView(linearLayout5, new ConstraintLayout.LayoutParams(-2, -2));
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View yataPerfLinearLayout = new YataPerfLinearLayout(context, null, 6);
        yataPerfLinearLayout.setVisibility(8);
        rootView.addView(yataPerfLinearLayout, new ConstraintLayout.LayoutParams(-1, -1));
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C355930Dqe c355930Dqe = new C355930Dqe(context2);
        View view = c355930Dqe.LIZIZ;
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, -1);
        layoutParams4.topToTop = 0;
        layoutParams4.bottomToBottom = 0;
        rootView.addView(view, layoutParams4);
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dialog", yataPerfLinearLayout), TuplesKt.to("footer", linearLayout2), TuplesKt.to("header", linearLayout), TuplesKt.to("top", linearLayout3), TuplesKt.to("header_ceiling", linearLayout4), TuplesKt.to("guide", linearLayout5));
        final Context context3 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        return new C355560Dq3(recyclerView, mapMapOf, null, false, c355930Dqe, new AbstractC355910Dqc(context3) { // from class: X.0Dq9
            public final TextView LIZIZ;

            @Override // X.AbstractC356380DrN
            public final View LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context3);
                Intrinsics.checkNotNullParameter(context3, "context");
                this.LIZIZ = new TextView(context3);
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZIZ(Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZJ(Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZLLL(C354960Dp5 viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
        }, MapsKt__MapsKt.emptyMap());
    }
}
