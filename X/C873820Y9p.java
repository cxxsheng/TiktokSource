package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.ParagraphTextComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.SearchWordMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Y9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C873820Y9p extends ViewOnClickListenerC1042180d7N implements C0Y1N {
    public FrameLayout B;
    public C0Y1Q C;

    @Override // X.ViewOnClickListenerC1042180d7N
    public int i2() {
        return 4;
    }

    public static boolean D2() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isCommentParagraphComponentEnable();
    }

    @Override // X.ViewOnClickListenerC1042180d7N
    public final boolean u2() {
        if (D2()) {
            if (this.B == null) {
                return true;
            }
            return false;
        }
        return super.u2();
    }

    public final String C2() {
        String text;
        Comment comment = this.d;
        Intrinsics.checkNotNull(comment);
        int i = C1042140d7J.LIZIZ;
        String text2 = comment.getText();
        if (text2 == null) {
            text2 = "";
        }
        String strLJIILJJIL = C1042140d7J.LJIILJJIL(comment, text2);
        Comment comment2 = this.d;
        if ((comment2 == null || (text = comment2.getText()) == null || text.length() == 0) && C1044620dBJ.LJJI(this.d)) {
            return "";
        }
        return strLJIILJJIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.ViewOnClickListenerC1042180d7N
    public final void v2() {
        QLiveData<C873850Y9s> qLiveData;
        C0Y1Q c0y1q = this.C;
        if (c0y1q != null) {
            new Object() { // from class: X.0Y9t
            };
            C861500Xk9 c861500Xk9 = (C861500Xk9) C09CR.LIZ(((C0Y1M) c0y1q).LIZ, C861500Xk9.class);
            if (c861500Xk9 != null && (qLiveData = c861500Xk9.g) != 0) {
                qLiveData.postValue(new Object() { // from class: X.0Y9s
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0149  */
    @Override // X.ViewOnClickListenerC1042180d7N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C873820Y9p.x2():void");
    }

    @Override // X.C0Y1N
    public final void LLJJJJ(C0Y1P event) {
        Intrinsics.checkNotNullParameter(event, "event");
        q2();
    }

    @Override // X.ViewOnClickListenerC1042180d7N
    public final void t2(boolean z) {
        if (D2()) {
            z2(this.B);
        } else {
            super.t2(z);
        }
    }

    @Override // X.ViewOnClickListenerC1042180d7N, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        ParagraphTextComponentModule<C866260Xrp> paragraphTextComponentModule;
        SearchWordMobEventPresenter<C866260Xrp> searchWordMobEventPresenter;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C0Y1Q c0y1q = this.C;
        if (c0y1q != null) {
            ((ArrayList) ((C0Y1M) c0y1q).LIZIZ).add(this);
        }
        C0Y1Q c0y1q2 = this.C;
        if (c0y1q2 != null && (paragraphTextComponentModule = ((C0Y1M) c0y1q2).LIZJ) != null && (searchWordMobEventPresenter = paragraphTextComponentModule.l) != null && SearchMaskMobConfig.LIZLLL() && searchWordMobEventPresenter.j) {
            searchWordMobEventPresenter.V().Yk1().observe(searchWordMobEventPresenter.getQContext().activity(), (Observer) searchWordMobEventPresenter.i.getValue(), true);
        }
    }

    @Override // X.ViewOnClickListenerC1042180d7N, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) throws JSONException {
        ParagraphTextComponentModule<C866260Xrp> paragraphTextComponentModule;
        SearchWordMobEventPresenter<C866260Xrp> searchWordMobEventPresenter;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        C0Y1Q c0y1q = this.C;
        if (c0y1q != null) {
            ((ArrayList) ((C0Y1M) c0y1q).LIZIZ).remove(this);
        }
        C0Y1Q c0y1q2 = this.C;
        if (c0y1q2 != null) {
            ((C0Y1M) c0y1q2).LIZ.unbind(ParagraphTextComponentModule.class);
        }
        C0Y1Q c0y1q3 = this.C;
        if (c0y1q3 != null && (paragraphTextComponentModule = ((C0Y1M) c0y1q3).LIZJ) != null && (searchWordMobEventPresenter = paragraphTextComponentModule.l) != null && SearchMaskMobConfig.LIZLLL()) {
            searchWordMobEventPresenter.V().Yk1().removeObserver((Observer) searchWordMobEventPresenter.i.getValue());
        }
    }

    @Override // X.C0Y1N
    public final void L1(C0Y1O event) throws JSONException {
        List listLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        String strC2 = C2();
        int type = event.LIZIZ.getType();
        String str = "";
        if (type != 0) {
            if (type != 5) {
                if (type == 16) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TextExtraStruct textExtraStruct = event.LIZIZ;
                    String str2 = this.l;
                    if (str2 != null) {
                        str = str2;
                    }
                    C1058150dX8.LIZ(context, textExtraStruct, str, this.f2838m);
                    return;
                }
                return;
            }
            C1056320dUB.LIZIZ(event.LIZIZ, strC2, this.d, this.l, this.k, this.f2838m, this.n, false);
            return;
        }
        C644350P9a c644350P9a = this.a;
        Aweme aweme = this.o;
        View itemView = event.LIZJ;
        TextExtraStruct textExtraStruct2 = event.LIZIZ;
        String str3 = this.k;
        if (str3 != null) {
            str = str3;
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("previous_page", str));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (c644350P9a == null || (listLIZ = c644350P9a.LIZ(InterfaceC873830Y9q.class)) == null || listLIZ.isEmpty()) {
            return;
        }
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC873830Y9q) it.next()).LJI(itemView, aweme, textExtraStruct2);
        }
    }

    @Override // X.ViewOnClickListenerC1042180d7N
    public final void s2(View view) {
        FrameLayout frameLayout;
        TextView textView;
        Context context;
        View viewRootView;
        FrameLayout frameLayout2;
        ComponentActivity componentActivity;
        QLiveData<C863190Xms> qLiveData;
        QLiveData<C861230Xji> qLiveData2;
        super.s2(view);
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ixg);
        } else {
            frameLayout = null;
        }
        this.B = frameLayout;
        if (D2()) {
            FrameLayout frameLayout3 = this.B;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(0);
            }
            CommentTextView commentTextView = this.i;
            if (commentTextView != null) {
                commentTextView.setVisibility(8);
            }
            if (view != null && (context = view.getContext()) != null) {
                if (this.C == null) {
                    this.C = ISearchService.Companion.LIZ(ISearchService.LIZ).l();
                }
                C0Y1Q c0y1q = this.C;
                if (c0y1q != null) {
                    C0Y1M c0y1m = (C0Y1M) c0y1q;
                    QUIManager qUIManager = c0y1m.LIZ;
                    ParagraphTextComponentModule<C866260Xrp> paragraphTextComponentModule = new ParagraphTextComponentModule<>(new C864500Xoz(new InterfaceC864560Xp5<C866260Xrp, C865660Xqr>() { // from class: X.0Xro
                        @Override // X.InterfaceC864560Xp5
                        public final C865660Xqr LIZ(C866260Xrp c866260Xrp) {
                            C866260Xrp sourceModel = c866260Xrp;
                            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                            CharSequence charSequence = sourceModel.a;
                            List<? extends TextExtraStruct> list = sourceModel.c;
                            float f = sourceModel.b;
                            return new C865660Xqr(null, 0, charSequence, null, list, sourceModel.d, sourceModel.f, f, false, null, null, sourceModel.e, ParagraphTextScene.COMMENT, sourceModel.g, 7691);
                        }
                    }, null), null);
                    c0y1m.LIZJ = paragraphTextComponentModule;
                    qUIManager.init(paragraphTextComponentModule, context);
                    Context context2 = c0y1m.LIZ.getContext();
                    if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
                        C861500Xk9 c861500Xk9 = (C861500Xk9) C09CR.LIZ(c0y1m.LIZ, C861500Xk9.class);
                        if (c861500Xk9 != null && (qLiveData2 = c861500Xk9.a) != null) {
                            qLiveData2.observe(componentActivity, c0y1m.LIZLLL);
                        }
                        C861500Xk9 c861500Xk92 = (C861500Xk9) C09CR.LIZ(c0y1m.LIZ, C861500Xk9.class);
                        if (c861500Xk92 != null && (qLiveData = c861500Xk92.c) != null) {
                            qLiveData.observe(componentActivity, c0y1m.LJ);
                        }
                    }
                }
                C0Y1Q c0y1q2 = this.C;
                if (c0y1q2 != null && (viewRootView = ((C0Y1M) c0y1q2).LIZ.rootView()) != null && (frameLayout2 = this.B) != null) {
                    frameLayout2.addView(viewRootView);
                }
            }
        } else {
            FrameLayout frameLayout4 = this.B;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
            CommentTextView commentTextView2 = this.i;
            if (commentTextView2 != null) {
                commentTextView2.setVisibility(0);
            }
        }
        if (SearchLargeFontModelAB.LIZ() && view != null) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            if (textView2 != null) {
                textView2.setTextSize(1, C08WU.LIZ(13.0f));
            }
            if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6)) != null) {
                textView.setTextSize(1, C08WU.LIZ(13.0f));
            }
        }
    }

    public C873820Y9p(ViewGroup viewGroup, int i, String str, C644350P9a c644350P9a) {
        super(viewGroup, i, str, c644350P9a);
    }
}
