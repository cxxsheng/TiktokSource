package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860910XjC extends SearchBasePresenter {
    public C861320Xjr i;
    public C860200Xi3 j;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        C0Y9S c0y9s;
        C860880Xj9 c860880Xj9LIZ = C860940XjF.LIZ(getQContext().getUiManager());
        if (c860880Xj9LIZ != null && c860880Xj9LIZ.a) {
            C861320Xjr c861320Xjr = this.i;
            if (c861320Xjr != null && (c0y9s = c861320Xjr.a) != null) {
                c0y9s.LIZIZ(getView());
            }
            C860880Xj9 c860880Xj9LIZ2 = C860940XjF.LIZ(getQContext().getUiManager());
            if (c860880Xj9LIZ2 != null) {
                c860880Xj9LIZ2.a = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        Aweme aweme;
        String str;
        C861320Xjr c861320Xjr;
        C0Y9S c0y9s;
        Aweme aweme2;
        C0YWY c0ywy;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (str = aweme.fp) != null && aweme.isBrief && (c861320Xjr = this.i) != null && (c0y9s = c861320Xjr.a) != null && (aweme2 = (Aweme) ((HashMap) c0y9s.LIZIZ).remove(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("完整aweme返回：desc: ");
            sb.append(aweme.getDesc());
            Log.i("SearchCardUISeparatePresenter", StringBuilderCache.release(sb));
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                searchCardParams2.LJI(aweme2);
            }
            SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
            if (searchVideoPlayerZk1 != null && (c0ywy = searchVideoPlayerZk1.LJI) != null) {
                c0ywy.LJIILIIL(aweme2);
            }
        }
    }

    public final void c0(View view) {
        C861320Xjr c861320Xjr;
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIIIIZZ = SearchTools.LJIIIIZZ(view.getContext());
        if (fragmentActivityLJIIIIZZ != null) {
            c861320Xjr = (C861320Xjr) ViewModelProviders.of(fragmentActivityLJIIIIZZ).get(C861320Xjr.class);
        } else {
            c861320Xjr = null;
        }
        this.i = c861320Xjr;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(final SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            c0(getView());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS18S0200000_4(this, model, 365));
        }
        if (this.j == null) {
            this.j = C860210Xi4.LIZ(getQContext().getUiManager().rootView(), new InterfaceC860220Xi5() { // from class: X.0XjE
                @Override // X.InterfaceC860220Xi5
                public final void LIZ() {
                    C860880Xj9 c860880Xj9LIZ = C860940XjF.LIZ(this.LIZ.getQContext().getUiManager());
                    if (c860880Xj9LIZ != null) {
                        c860880Xj9LIZ.a = true;
                    }
                    C1181120gjT.LIZ("SearchCardUISeparatePre", "[onRegisterObserver]");
                }
            }, new InterfaceC872350Y3y<Aweme>() { // from class: X.0XjD
                @Override // X.InterfaceC872350Y3y
                public final void LJI(Aweme aweme) {
                    C860880Xj9 c860880Xj9LIZ;
                    QLiveData<Boolean> qLiveData;
                    C0YWY c0ywy;
                    Aweme data = aweme;
                    Intrinsics.checkNotNullParameter(data, "data");
                    String strLIZ = C0YYD.LIZ(this.a.getAweme());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onReceived] is_brief:");
                    sb.append(data.isBrief);
                    sb.append(' ');
                    sb.append(strLIZ);
                    C1181120gjT.LIZ("SearchCardUISeparatePre", StringBuilderCache.release(sb));
                    SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(this.a.getQContext().activity()).Zk1(this.a.getQContext().getUiManager());
                    if (searchVideoPlayerZk1 != null && (c0ywy = searchVideoPlayerZk1.LJI) != null) {
                        c0ywy.LJIILIIL(data);
                    }
                    model.LJI(data);
                    C860880Xj9 c860880Xj9LIZ2 = C860940XjF.LIZ(this.a.getQContext().getUiManager());
                    if (c860880Xj9LIZ2 != null) {
                        c860880Xj9LIZ2.a = false;
                    }
                    if (C012P.LIZ && (c860880Xj9LIZ = C860940XjF.LIZ(this.a.getQContext().getUiManager())) != null && (qLiveData = c860880Xj9LIZ.b) != null) {
                        qLiveData.postValue(Boolean.TRUE);
                    }
                }
            });
        }
        C860200Xi3 c860200Xi3 = this.j;
        if (c860200Xi3 != null) {
            c860200Xi3.LIZ(this.i, getAweme());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        c0(view);
        if (searchCardParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(this, searchCardParams, 365));
        }
    }
}
