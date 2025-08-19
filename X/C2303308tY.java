package X;

import Y.ACListenerS18S0200000_4;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2303308tY extends LandscapeFragmentBasePresenter {
    public AObserverS238S0100000_4 A;
    public DuxTextView u;
    public DuxImageView v;
    public long w;
    public List<EpisodeHighlight> x;
    public AObserverS238S0100000_4 y;
    public AnonymousClass1457 z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        Aweme aweme;
        super.LLJJL();
        String str = LLJZ().g1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        C1697090u9g.LJIILJJIL(str, "highlight_panel_entrance_show", null, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Aweme aweme;
        Aweme aweme2;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        String str = LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme, str)) {
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.y;
            if (aObserverS238S0100000_4 != null) {
                LLJZIJLIL().c.removeObserver(aObserverS238S0100000_4);
            }
            this.y = null;
        }
        String str2 = LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null) {
            aweme2 = landscapeFeedItem2.getAweme();
        } else {
            aweme2 = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme2, str2)) {
            AObserverS238S0100000_4 aObserverS238S0100000_42 = this.A;
            if (aObserverS238S0100000_42 != null && (anonymousClass1457 = this.z) != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.removeObserver(aObserverS238S0100000_42);
            }
            this.A = null;
            this.z = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2303308tY(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        long duration;
        Aweme aweme2;
        MutableLiveData<Boolean> mutableLiveData;
        Aweme aweme3;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null) {
            this.x = list;
            this.u = (DuxTextView) getQuery().find(R.id._2e__res_0x7f0ab8de).viewNullable();
            this.v = (DuxImageView) getQuery().find(R.id.m5h).viewNullable();
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null && (video = aweme3.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            this.w = duration;
            LLJZIJLIL().e.observe(getQContext().lifecycleOwner(), new C2280308pq(new ALambdaS888S0100000_4(this, 539)));
            LLJZIJLIL().b2.observe(getQContext().lifecycleOwner(), new C2280308pq(new ALambdaS888S0100000_4(this, 540)), true);
            LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2280308pq(new ALambdaS888S0100000_4(this, 541)));
            View viewViewNullable = getQuery().viewNullable();
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 241));
            }
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            String str = LLJZ().y1;
            LandscapeFeedItem landscapeFeedItem3 = this.l;
            Aweme aweme4 = null;
            if (landscapeFeedItem3 != null) {
                aweme2 = landscapeFeedItem3.getAweme();
            } else {
                aweme2 = null;
            }
            if (anonymousClass1454.LJIIJJI(aweme2, str)) {
                if (this.y == null) {
                    this.y = new AObserverS238S0100000_4(this, 81);
                }
                AObserverS238S0100000_4 aObserverS238S0100000_4 = this.y;
                if (aObserverS238S0100000_4 != null) {
                    LLJZIJLIL().c.observe(getQContext().lifecycleOwner(), aObserverS238S0100000_4);
                }
            }
            String str2 = LLJZ().y1;
            LandscapeFeedItem landscapeFeedItem4 = this.l;
            if (landscapeFeedItem4 != null) {
                aweme4 = landscapeFeedItem4.getAweme();
            }
            if (anonymousClass1454.LJIIJJI(aweme4, str2)) {
                AnonymousClass1457 anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
                this.z = anonymousClass1457;
                if (this.A == null) {
                    this.A = new AObserverS238S0100000_4(this, 80);
                }
                AObserverS238S0100000_4 aObserverS238S0100000_42 = this.A;
                if (aObserverS238S0100000_42 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.a) != null) {
                    mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS238S0100000_42);
                }
            }
        }
    }
}
