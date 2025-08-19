package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.RecommendWordsOptimizeEnabledExperiment;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YN4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN4 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (LIZ(itemView)) {
            LinearLayout linearLayout = new LinearLayout(itemView.getContext());
            LIZJ(linearLayout, itemView);
            return linearLayout;
        }
        return itemView;
    }

    public static boolean LIZ(View view) {
        if (!RecommendWordsOptimizeEnabledExperiment.LIZ() || view.getParent() != null || Intrinsics.areEqual(view.getTag(R.id.xi__res_0x7f0a99e3), (Object) 1)) {
            return false;
        }
        return true;
    }

    public static View LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (RecommendWordsOptimizeEnabledExperiment.LIZ()) {
            Intrinsics.checkNotNullParameter(1, "value");
            LinkedList linkedList = new LinkedList();
            View view2 = view;
            while (!Intrinsics.areEqual(view2.getTag(R.id.xdg), (Object) 1)) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        linkedList.offer(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    }
                }
                view2 = (View) linkedList.poll();
                if (view2 != null) {
                }
            }
            return view2;
        }
        return view;
    }

    public static void LIZJ(LinearLayout linearLayout, View view) {
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.MarginLayoutParams(-1, -2));
        linearLayout.setTag(R.id.xi__res_0x7f0a99e3, 1);
        view.setTag(R.id.xdg, 1);
        linearLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
        ViewStub viewStub = new ViewStub(view.getContext());
        viewStub.setId(R.id.zay);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.helper.SearchRecyclerViewHelper.innerWrapperItemView()");
        linearLayout.addView(viewStub, new ViewGroup.LayoutParams(-1, -2));
    }
}
