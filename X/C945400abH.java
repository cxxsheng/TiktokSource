package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945400abH implements InterfaceC945330abA, C2Model, InterfaceC945440abL {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.a;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new C1686240tsB(this);
    }

    public final Episode LIZ() {
        ChanFeedLiveStruct chanFeedLiveStruct;
        Aweme aweme = this.a;
        if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null) {
            return chanFeedLiveStruct.replay;
        }
        return null;
    }

    @Override // X.InterfaceC945320ab9
    public final String LJIIL() {
        String aid;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.InterfaceC945320ab9
    public final String LJIIJJI() {
        ChanFeedLiveStruct chanFeedLiveStruct;
        Episode episode;
        User owner;
        String nickname;
        Aweme aweme = this.a;
        if (aweme == null || (chanFeedLiveStruct = aweme.chanFeedLive) == null || (episode = chanFeedLiveStruct.replay) == null || (owner = episode.getOwner()) == null || (nickname = owner.getNickname()) == null) {
            return "";
        }
        return nickname;
    }

    @Override // X.InterfaceC945320ab9
    public final String LIZJ() {
        ChanFeedLiveStruct chanFeedLiveStruct;
        Episode episode;
        String str;
        String str2;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        String str3;
        Aweme aweme = this.a;
        boolean z = false;
        if (aweme != null && (chanFeedLiveStruct2 = aweme.chanFeedLive) != null && (str3 = chanFeedLiveStruct2.title) != null && str3.length() > 0) {
            z = true;
        }
        if (z) {
            ChanFeedLiveStruct chanFeedLiveStruct3 = this.a.chanFeedLive;
            if (chanFeedLiveStruct3 == null || (str2 = chanFeedLiveStruct3.title) == null) {
                return "";
            }
            return str2;
        }
        Aweme aweme2 = this.a;
        if (aweme2 == null || (chanFeedLiveStruct = aweme2.chanFeedLive) == null || (episode = chanFeedLiveStruct.replay) == null || (str = episode.title) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC945320ab9
    public final String LJI() {
        boolean z;
        ChanFeedLiveStruct chanFeedLiveStruct;
        Episode episode;
        UrlModel urlModel;
        List<String> urlList;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        Episode episode2;
        UrlModel urlModel2;
        List<String> urlList2;
        String str;
        UrlModel urlModel3;
        List<String> urlList3;
        String str2;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        UrlModel urlModel4;
        List<String> urlList4;
        Aweme aweme = this.a;
        if (aweme != null && (chanFeedLiveStruct3 = aweme.chanFeedLive) != null && (urlModel4 = chanFeedLiveStruct3.cover) != null && (urlList4 = urlModel4.getUrlList()) != null && (!urlList4.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ChanFeedLiveStruct chanFeedLiveStruct4 = this.a.chanFeedLive;
            if (chanFeedLiveStruct4 == null || (urlModel3 = chanFeedLiveStruct4.cover) == null || (urlList3 = urlModel3.getUrlList()) == null || (str2 = urlList3.get(0)) == null) {
                return "";
            }
            return str2;
        }
        Aweme aweme2 = this.a;
        if (aweme2 == null || (chanFeedLiveStruct = aweme2.chanFeedLive) == null || (episode = chanFeedLiveStruct.replay) == null || (urlModel = episode.cover) == null || (urlList = urlModel.getUrlList()) == null || !(!urlList.isEmpty()) || (chanFeedLiveStruct2 = this.a.chanFeedLive) == null || (episode2 = chanFeedLiveStruct2.replay) == null || (urlModel2 = episode2.cover) == null || (urlList2 = urlModel2.getUrlList()) == null || (str = urlList2.get(0)) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    @Override // X.InterfaceC945320ab9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIIZZ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            r3 = 0
            if (r0 == 0) goto L51
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r0.chanFeedLive
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r0 = r0.replay
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getOwner()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarThumb()
            if (r0 == 0) goto L51
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L51
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != r2) goto L51
        L28:
            java.lang.String r1 = ""
            if (r2 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r0.chanFeedLive
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r0 = r0.replay
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getOwner()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarThumb()
            if (r0 == 0) goto L53
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L53
            return r0
        L51:
            r2 = 0
            goto L28
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945400abH.LJIIIIZZ():java.lang.String");
    }

    public C945400abH(Aweme aweme) {
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        String aid;
        Aweme aweme;
        if (!(c2Model instanceof C945400abH) || !(c2Model2 instanceof C945400abH)) {
            return false;
        }
        C945400abH c945400abH = (C945400abH) c2Model;
        Aweme aweme2 = c945400abH.a;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme aweme3 = ((C945400abH) c2Model2).a;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || (aweme = c945400abH.a) == null || aweme.getAid() == null) {
            return false;
        }
        return true;
    }
}
