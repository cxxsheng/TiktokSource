package X;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871460Y0n extends SearchBasePresenter {
    public InterfaceC871450Y0m i;
    public String j = "";
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public SpannableStringBuilder f2493m;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardViewAttach ： ");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        sb.append(T(aweme));
        StringBuilderCache.release(sb);
        final InterfaceC871450Y0m interfaceC871450Y0m = this.i;
        if (interfaceC871450Y0m != null) {
            C1192970h2a.LIZ(getQContext().getUiManager().rootView(), new Runnable() { // from class: X.0Y0q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC871450Y0m.LIZ(this.h);
                }
            });
        }
    }

    public final IPlayerManager c0() {
        Function0<? extends IPlayerManager> function0;
        IPlayerManager iPlayerManagerInvoke;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams == null || (function0 = searchCardParams.P) == null || (iPlayerManagerInvoke = function0.invoke()) == null) {
            SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
            if (searchVideoPlayerZk1 != null) {
                return searchVideoPlayerZk1.LJIIIIZZ;
            }
            return null;
        }
        return iPlayerManagerInvoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x029b  */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.base.SearchCardParams r19) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C871460Y0n.Y(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.l) {
            return;
        }
        if (view instanceof MaxLinesEllipsizeEndTextView) {
            maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) view;
        } else {
            maxLinesEllipsizeEndTextView = null;
        }
        if (maxLinesEllipsizeEndTextView != null) {
            maxLinesEllipsizeEndTextView.setOptLineBreak(true);
        }
        this.l = true;
    }
}
