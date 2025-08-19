package X;

import android.app.Activity;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0lXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1366090lXo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InfiniTemplateLoadingScene a;
    public final /* synthetic */ int b;

    public RunnableC1366090lXo(InfiniTemplateLoadingScene infiniTemplateLoadingScene, int i) {
        this.a = infiniTemplateLoadingScene;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a.getActivity();
        if (activity != null) {
            InfiniTemplateLoadingScene infiniTemplateLoadingScene = this.a;
            int i = this.b;
            TextView textView = (TextView) infiniTemplateLoadingScene.a.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("效果生成中 ");
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
            int iDip2Px = (int) ((i / 100.0f) * UIUtils.dip2Px(activity, 160.0f));
            int iDip2Px2 = (int) UIUtils.dip2Px(activity, 5.0f);
            if (i == 0) {
                IndicatorExternalsKt.LIZ(infiniTemplateLoadingScene.LLJJIJIL(), iDip2Px);
                infiniTemplateLoadingScene.LLJJIJIL().setProgress(0);
            } else if (i < 46) {
                IndicatorExternalsKt.LIZ(infiniTemplateLoadingScene.LLJJIJIL(), iDip2Px + iDip2Px2);
                infiniTemplateLoadingScene.LLJJIJIL().setProgress(i + 4);
            } else if (i < 51) {
                IndicatorExternalsKt.LIZ(infiniTemplateLoadingScene.LLJJIJIL(), (int) UIUtils.dip2Px(activity, 80.0f));
                infiniTemplateLoadingScene.LLJJIJIL().setProgress(50);
            } else {
                IndicatorExternalsKt.LIZ(infiniTemplateLoadingScene.LLJJIJIL(), iDip2Px);
                infiniTemplateLoadingScene.LLJJIJIL().setProgress(i);
            }
        }
    }
}
