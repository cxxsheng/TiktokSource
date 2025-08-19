package X;

import Y.ACallableS12S1100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.settings.SearchFeedbackTips;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Xop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864400Xop extends AbstractC870630Xys<SearchCardParams, C864390Xoo> {
    public ImageView d;
    public final C869700XxN e;
    public C864390Xoo f;
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XxN] */
    public C864400Xop(InterfaceC864550Xp4<SearchCardParams, C864390Xoo> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.e = new AbstractViewOnClickListenerC869710XxO() { // from class: X.0XxN
            @Override // X.AbstractViewOnClickListenerC869710XxO
            public final void LIZ(View view) {
                String str;
                if (Intrinsics.areEqual(view, this.b.d)) {
                    C864400Xop c864400Xop = this.b;
                    c864400Xop.getClass();
                    if (SearchFeedbackTips.LIZ()) {
                        Rect rect = new Rect();
                        C864390Xoo c864390Xoo = c864400Xop.f;
                        if (c864390Xoo != null && (str = c864390Xoo.a) != null) {
                            ImageView imageView = c864400Xop.d;
                            if (imageView != null) {
                                imageView.getGlobalVisibleRect(rect);
                            }
                            C874960YDz c874960YDz = new C874960YDz();
                            int i = rect.top;
                            Lazy lazy = SearchTools.LIZ;
                            c874960YDz.LJII(SearchDensityTool.LIZJ(i));
                            c874960YDz.LJI(SearchDensityTool.LIZJ(rect.left));
                            c874960YDz.LJIIIIZZ(SearchDensityTool.LIZJ(rect.width()));
                            c874960YDz.LJFF(SearchDensityTool.LIZJ(rect.height()));
                            C0YE0.LIZ(str, c874960YDz, null);
                            c864400Xop.W("search_feedback_click");
                            c864400Xop.W("search_feedback_module_click");
                        }
                    }
                }
            }
        };
    }

    public final void W(String str) {
        if (SearchVideoCardPerformanceOptimize.LIZ()) {
            Task.callInBackground(new ACallableS12S1100000_21(this, str, 5));
        } else {
            V(str);
        }
    }

    public final void V(String str) {
        Map<String, String> map;
        Map<String, String> map2;
        IFeedbackEntrance.Event event = new IFeedbackEntrance.Event(str);
        C864390Xoo c864390Xoo = this.f;
        if (c864390Xoo != null && (map2 = c864390Xoo.d) != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                event.LJJI(entry.getKey(), entry.getValue());
            }
        }
        C864390Xoo c864390Xoo2 = this.f;
        if (c864390Xoo2 != null && (map = c864390Xoo2.e) != null) {
            event.appendExtraParams(map);
        }
        event.post();
    }

    @Override // X.AbstractC870630Xys
    public final void T(C864390Xoo c864390Xoo) {
        int i;
        C864390Xoo moduleModel = c864390Xoo;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        this.g = true;
        this.f = moduleModel;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mi2);
        this.d = imageView;
        C864390Xoo c864390Xoo2 = this.f;
        if (c864390Xoo2 != null && imageView != null) {
            Intrinsics.checkNotNull(c864390Xoo2);
            if (c864390Xoo2.b) {
                ImageView imageView2 = this.d;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ImageView imageView3 = this.d;
                if (imageView3 != null) {
                    Intrinsics.checkNotNull(imageView3);
                    Context context = imageView3.getContext();
                    C864390Xoo c864390Xoo3 = this.f;
                    Intrinsics.checkNotNull(c864390Xoo3);
                    if (c864390Xoo3.c) {
                        i = R.drawable.__res_0x7f08559b;
                    } else {
                        i = R.drawable.__res_0x7f085592;
                    }
                    imageView3.setImageDrawable(ContextCompat.getDrawable(context, i));
                }
                if (this.g) {
                    this.g = false;
                    W("search_feedback_show");
                    W("search_feedback_module_show");
                }
            } else {
                ImageView imageView4 = this.d;
                if (imageView4 != null) {
                    imageView4.setVisibility(4);
                }
            }
        }
        ImageView imageView5 = this.d;
        if (imageView5 != null) {
            Lazy lazy = SearchTools.LIZ;
            imageView5.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f117885));
        }
        ImageView imageView6 = this.d;
        if (imageView6 != null) {
            TimonTransmit.android_view_View_post(imageView6, new Runnable() { // from class: X.0Xoq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchTouchDelegate searchTouchDelegate;
                    int iLIZ = SearchTools.LIZ(40.0f);
                    C864400Xop c864400Xop = this.a;
                    C864390Xoo c864390Xoo4 = c864400Xop.f;
                    if (c864390Xoo4 != null && (searchTouchDelegate = c864390Xoo4.f) != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegate, c864400Xop.d, iLIZ, iLIZ, null, "feedback", 8);
                    }
                }
            });
        }
        ImageView imageView7 = this.d;
        if (imageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, this.e);
        }
    }
}
