package X;

import Y.ACallableS12S1100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.feedback.FeedBackCommonStyle;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.performance.DispatchOnLayoutEventLinearLayout;
import com.ss.android.ugc.aweme.search.settings.SearchFeedbackTips;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C869760XxT extends IFeedbackEntrance {
    public final String LIZIZ;
    public final C869750XxS LIZJ;
    public final SearchTouchDelegate LIZLLL;
    public FeedbackData LJ;
    public boolean LJFF;
    public ImageView LJI;
    public WeakReference<View> LJII;
    public WeakReference<View> LJIIIIZZ;
    public WeakReference<View> LJIIIZ;
    public boolean LJIIJ;
    public Function0<Unit> LJIIJJI;
    public final C869800XxX LJIIL;

    @Override // com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance
    public final boolean LIZJ() {
        FeedbackData feedbackData = this.LJ;
        if (feedbackData != null) {
            return feedbackData.isShowFeedback();
        }
        return false;
    }

    public final void LJ() {
        WeakReference<View> weakReference;
        View view;
        WeakReference<View> weakReference2;
        View view2;
        WeakReference<View> weakReference3;
        View view3;
        LinearLayout.LayoutParams layoutParams;
        ImageView imageView = this.LJI;
        if (imageView != null && (weakReference = this.LJII) != null && (view = weakReference.get()) != null && (weakReference2 = this.LJIIIZ) != null && (view2 = weakReference2.get()) != null && (weakReference3 = this.LJIIIIZZ) != null && (view3 = weakReference3.get()) != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 48;
            }
            C1214150hak.LJIIIIZZ(imageView, ((view.getMeasuredHeight() - view3.getMeasuredHeight()) / 2) + ((view2.getMeasuredHeight() - imageView.getLayoutParams().height) / 2));
            if (view instanceof DispatchOnLayoutEventLinearLayout) {
                DispatchOnLayoutEventLinearLayout dispatchOnLayoutEventLinearLayout = (DispatchOnLayoutEventLinearLayout) view;
                C869800XxX c869800XxX = this.LJIIL;
                if (c869800XxX != null) {
                    dispatchOnLayoutEventLinearLayout.a.remove(c869800XxX);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance
    public final void LIZLLL(FeedbackData feedbackData) {
        this.LJ = feedbackData;
        this.LJFF = true;
    }

    public final void LJII(String str) {
        ItemMobParam itemMobParamLJJJIL;
        String str2;
        String str3;
        String str4;
        String str5;
        SearchMixFeed searchMixFeed;
        String str6;
        FeedbackData feedbackData = this.LJ;
        if (feedbackData == null) {
            return;
        }
        InterfaceC869950Xxm interfaceC869950Xxm = this.LIZ;
        String strLIZIZ = null;
        if (interfaceC869950Xxm != null) {
            itemMobParamLJJJIL = interfaceC869950Xxm.LJJJIL();
        } else {
            itemMobParamLJJJIL = null;
        }
        IFeedbackEntrance.Event event = new IFeedbackEntrance.Event(str);
        if (itemMobParamLJJJIL != null) {
            str2 = itemMobParamLJJJIL.LJIILLIIL;
        } else {
            str2 = null;
        }
        event.LJJLIIIJL(str2);
        if (itemMobParamLJJJIL != null) {
            str3 = itemMobParamLJJJIL.LJII;
        } else {
            str3 = null;
        }
        event.LJJIJIIJI(str3);
        if (itemMobParamLJJJIL != null) {
            str4 = itemMobParamLJJJIL.LJIILJJIL;
        } else {
            str4 = null;
        }
        event.LJJLIIIJ(str4);
        if (itemMobParamLJJJIL != null) {
            str5 = itemMobParamLJJJIL.LJIIL;
        } else {
            str5 = null;
        }
        event.LJJLL(str5);
        FeedbackData feedbackData2 = this.LJ;
        if (feedbackData2 instanceof SearchMixFeed) {
            searchMixFeed = (SearchMixFeed) feedbackData2;
        } else {
            searchMixFeed = null;
        }
        event.LJLI(C0YOC.LIZ(searchMixFeed));
        if (itemMobParamLJJJIL != null) {
            str6 = itemMobParamLJJJIL.LJFF;
        } else {
            str6 = null;
        }
        event.LJJZ(str6);
        event.LJJI("search_content_type", this.LIZIZ);
        InterfaceC869200XwZ searchCardInfo_ = feedbackData.getSearchCardInfo_();
        if (searchCardInfo_ != null) {
            strLIZIZ = ((C887790YlS) searchCardInfo_).LIZIZ();
        }
        event.LJJI("token_type", strLIZIZ);
        event.post();
    }

    public final void LJIIIIZZ(String str) {
        ItemMobParam itemMobParamLJJJIL;
        String str2;
        String str3;
        String str4;
        String str5;
        SearchMixFeed searchMixFeed;
        String str6;
        String str7;
        FeedbackData feedbackData = this.LJ;
        if (feedbackData == null) {
            return;
        }
        InterfaceC869950Xxm interfaceC869950Xxm = this.LIZ;
        String strLIZIZ = null;
        if (interfaceC869950Xxm != null) {
            itemMobParamLJJJIL = interfaceC869950Xxm.LJJJIL();
        } else {
            itemMobParamLJJJIL = null;
        }
        IFeedbackEntrance.Event event = new IFeedbackEntrance.Event(str);
        if (itemMobParamLJJJIL != null) {
            str2 = itemMobParamLJJJIL.LJIILLIIL;
        } else {
            str2 = null;
        }
        event.LJJLIIIJL(str2);
        if (itemMobParamLJJJIL != null) {
            str3 = itemMobParamLJJJIL.LJII;
        } else {
            str3 = null;
        }
        event.LJJIJIIJI(str3);
        if (itemMobParamLJJJIL != null) {
            str4 = itemMobParamLJJJIL.LJIILJJIL;
        } else {
            str4 = null;
        }
        event.LJJLIIIJ(str4);
        if (itemMobParamLJJJIL != null) {
            str5 = itemMobParamLJJJIL.LJIIL;
        } else {
            str5 = null;
        }
        event.LJJLL(str5);
        FeedbackData feedbackData2 = this.LJ;
        if (feedbackData2 instanceof SearchMixFeed) {
            searchMixFeed = (SearchMixFeed) feedbackData2;
        } else {
            searchMixFeed = null;
        }
        event.LJLI(C0YOC.LIZ(searchMixFeed));
        if (itemMobParamLJJJIL != null) {
            str6 = itemMobParamLJJJIL.LJFF;
        } else {
            str6 = null;
        }
        event.LJJZ(str6);
        InterfaceC869200XwZ searchCardInfo_ = feedbackData.getSearchCardInfo_();
        if (searchCardInfo_ != null) {
            strLIZIZ = ((C887790YlS) searchCardInfo_).LIZIZ();
        }
        event.LJJI("token_type", strLIZIZ);
        if (itemMobParamLJJJIL == null || (str7 = itemMobParamLJJJIL.LJJLI) == null) {
            str7 = "0";
        }
        event.LJJI("is_aladdin", str7);
        event.post();
    }

    @Override // com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance
    public final boolean LIZIZ(Context context) {
        WeakReference<View> weakReference;
        WeakReference<View> weakReference2;
        WeakReference<View> weakReference3;
        SearchCardUiInfo searchCardUiInfo;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZIZ = super.LIZIZ(context);
        if (zLIZIZ) {
            if (FeedBackCommonStyle.LIZ()) {
                ImageView imageView = this.LJI;
                if (imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
                    layoutParams2.width = C869770XxU.LIZIZ;
                }
                ImageView imageView2 = this.LJI;
                if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
                    layoutParams.height = C869770XxU.LIZIZ;
                }
            }
            ImageView imageView3 = this.LJI;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.LJI;
            View view = null;
            if (imageView4 != null) {
                C869840Xxb c869840Xxb = SearchCardUiInfo.Companion;
                FeedbackData feedbackData = this.LJ;
                if (feedbackData != null) {
                    searchCardUiInfo = feedbackData.getSearchCardUiInfo();
                } else {
                    searchCardUiInfo = null;
                }
                c869840Xxb.getClass();
                boolean zLIZ = C869840Xxb.LIZ(searchCardUiInfo);
                if (FeedBackCommonStyle.LIZ()) {
                    if (zLIZ) {
                        i = R.drawable.__res_0x7f08559c;
                    } else {
                        i = R.drawable.__res_0x7f085596;
                    }
                } else if (zLIZ) {
                    i = R.drawable.__res_0x7f08559a;
                } else {
                    i = R.drawable.__res_0x7f085591;
                }
                imageView4.setImageDrawable(ContextCompat.getDrawable(context, i));
            }
            if (this.LJIIJ && FeedBackCommonStyle.LIZ() && (weakReference = this.LJII) != null && weakReference.get() != null && (weakReference2 = this.LJIIIIZZ) != null && weakReference2.get() != null && (weakReference3 = this.LJIIIZ) != null && weakReference3.get() != null && this.LJI != null) {
                WeakReference<View> weakReference4 = this.LJII;
                if (weakReference4 != null) {
                    view = weakReference4.get();
                }
                if (SearchRequestLayoutOptimize.LIZ() && (view instanceof DispatchOnLayoutEventLinearLayout)) {
                    DispatchOnLayoutEventLinearLayout dispatchOnLayoutEventLinearLayout = (DispatchOnLayoutEventLinearLayout) view;
                    C869800XxX c869800XxX = this.LJIIL;
                    if (c869800XxX != null) {
                        dispatchOnLayoutEventLinearLayout.a.add(c869800XxX);
                    } else {
                        dispatchOnLayoutEventLinearLayout.getClass();
                    }
                } else {
                    WeakReference<View> weakReference5 = this.LJIIIZ;
                    Intrinsics.checkNotNull(weakReference5);
                    View view2 = weakReference5.get();
                    Intrinsics.checkNotNull(view2);
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0XxW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJ();
                            ImageView imageView5 = this.a.LJI;
                            if (imageView5 != null) {
                                imageView5.requestLayout();
                            }
                        }
                    });
                }
            }
            if (this.LJFF) {
                this.LJFF = false;
                if (SearchVideoCardPerformanceOptimize.LIZ()) {
                    Task.callInBackground(new ACallableS12S1100000_21(this, "search_feedback_show", 4));
                } else {
                    LJII("search_feedback_show");
                }
                LJIIIIZZ("search_feedback_module_show");
            }
        } else {
            ImageView imageView5 = this.LJI;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
                return zLIZIZ;
            }
        }
        return zLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XxS] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XxX] */
    public C869760XxT(InterfaceC869950Xxm interfaceC869950Xxm, String contentType) {
        super(interfaceC869950Xxm);
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.LIZIZ = contentType;
        this.LIZJ = new AbstractViewOnClickListenerC869710XxO() { // from class: X.0XxS
            @Override // X.AbstractViewOnClickListenerC869710XxO
            public final void LIZ(View view) {
                String feedbackUrl;
                if (Intrinsics.areEqual(view, this.b.LJI)) {
                    C869760XxT c869760XxT = this.b;
                    c869760XxT.getClass();
                    if (SearchFeedbackTips.LIZ()) {
                        Rect rect = new Rect();
                        FeedbackData feedbackData = c869760XxT.LJ;
                        if (feedbackData != null && (feedbackUrl = feedbackData.getFeedbackUrl()) != null) {
                            ImageView imageView = c869760XxT.LJI;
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
                            C0YE0.LIZ(feedbackUrl, c874960YDz, null);
                            if (SearchVideoCardPerformanceOptimize.LIZ()) {
                                Task.callInBackground(new ACallableS12S1100000_21(c869760XxT, "search_feedback_click", 4));
                            } else {
                                c869760XxT.LJII("search_feedback_click");
                            }
                            c869760XxT.LJIIIIZZ("search_feedback_module_click");
                        }
                    }
                    Function0<Unit> function0 = this.b.LJIIJJI;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        };
        this.LIZLLL = new SearchTouchDelegate();
        this.LJIIL = new InterfaceC1057403y5() { // from class: X.0XxX
            @Override // X.InterfaceC1057403y5
            public final void LIZ() {
                this.LIZ.LJ();
            }
        };
    }

    @Override // X.InterfaceC887030YkE
    public final boolean LIZ(MotionEvent event, C887370Ykm view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LIZLLL.LIZ(event, view);
    }

    public final void LJI(ImageView imageView, boolean z, Function0<Unit> function0) {
        ImageView imageView2;
        if (imageView != null) {
            Lazy lazy = SearchTools.LIZ;
            imageView.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f117885));
            imageView2 = imageView;
        } else {
            imageView2 = null;
        }
        this.LJI = imageView2;
        if (z && imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this.LIZJ);
        }
        this.LJIIJJI = function0;
    }

    public final void LJIIIZ(WeakReference<View> parent, WeakReference<View> hlContainer, WeakReference<View> userName) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(hlContainer, "hlContainer");
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.LJIIJ = true;
        this.LJII = parent;
        this.LJIIIIZZ = hlContainer;
        this.LJIIIZ = userName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(final C869760XxT c869760XxT, final ImageView imageView, Function0 function0, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        c869760XxT.LJI(imageView, z, function0);
        if (imageView != null) {
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0XxV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLIZ = SearchTools.LIZ(40.0f);
                    SearchTouchDelegate.LIZJ(this.a.LIZLLL, imageView, iLIZ, iLIZ, null, "feedback", 8);
                }
            });
        }
    }
}
