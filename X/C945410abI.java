package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945410abI implements InterfaceC945330abA, C2Model, InterfaceC945440abL {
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
        IRoom liveRoom;
        IBaseUser owner;
        String nickName;
        Aweme aweme = this.a;
        if (aweme == null || (liveRoom = aweme.getLiveRoom()) == null || (owner = liveRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            return "";
        }
        return nickName;
    }

    @Override // X.InterfaceC945320ab9
    public final String LIZJ() {
        IRoom liveRoom;
        String title;
        String str;
        ChanFeedLiveStruct chanFeedLiveStruct;
        String str2;
        Aweme aweme = this.a;
        boolean z = false;
        if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null && (str2 = chanFeedLiveStruct.title) != null && str2.length() > 0) {
            z = true;
        }
        if (z) {
            ChanFeedLiveStruct chanFeedLiveStruct2 = this.a.chanFeedLive;
            if (chanFeedLiveStruct2 == null || (str = chanFeedLiveStruct2.title) == null) {
                return "";
            }
            return str;
        }
        Aweme aweme2 = this.a;
        if (aweme2 == null || (liveRoom = aweme2.getLiveRoom()) == null || (title = liveRoom.getTitle()) == null) {
            return "";
        }
        return title;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    @Override // X.InterfaceC945320ab9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            r3 = 0
            if (r0 == 0) goto L39
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r0.chanFeedLive
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.cover
            if (r0 == 0) goto L39
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L39
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != r2) goto L39
        L1c:
            java.lang.String r1 = ""
            if (r2 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r0.chanFeedLive
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.cover
            if (r0 == 0) goto L3b
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3b
            return r0
        L39:
            r2 = 0
            goto L1c
        L3b:
            return r1
        L3c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            if (r0 == 0) goto L53
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto L53
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getCoverUrl()
            if (r0 == 0) goto L53
            return r0
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945410abI.LJI():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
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
            if (r0 == 0) goto L4d
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto L4d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L4d
            com.bytedance.android.live.api.IImageModel r0 = r0.getAvatarThumb()
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L4d
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != r2) goto L4d
        L26:
            java.lang.String r1 = ""
            if (r2 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto L4f
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L4f
            com.bytedance.android.live.api.IImageModel r0 = r0.getAvatarThumb()
            if (r0 == 0) goto L4f
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4f
            return r0
        L4d:
            r2 = 0
            goto L26
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945410abI.LJIIIIZZ():java.lang.String");
    }

    public C945410abI(Aweme aweme) {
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
        if (!(c2Model instanceof C945410abI) || !(c2Model2 instanceof C945410abI)) {
            return false;
        }
        C945410abI c945410abI = (C945410abI) c2Model;
        Aweme aweme2 = c945410abI.a;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme aweme3 = ((C945410abI) c2Model2).a;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || (aweme = c945410abI.a) == null || aweme.getAid() == null) {
            return false;
        }
        return true;
    }
}
