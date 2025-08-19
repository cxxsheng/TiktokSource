package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945420abJ implements InterfaceC945330abA, C2Model, InterfaceC945440abL {
    public final Aweme a;

    @Override // X.InterfaceC945320ab9
    public final String LJIIIIZZ() {
        return "";
    }

    @Override // X.InterfaceC945320ab9
    public final String LJIIJJI() {
        return "";
    }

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

    public final ChanFeedLiveStruct LIZ() {
        Aweme aweme = this.a;
        if (aweme != null) {
            return aweme.chanFeedLive;
        }
        return null;
    }

    @Override // X.InterfaceC945320ab9
    public final String LIZJ() {
        ChanFeedLiveStruct chanFeedLiveStruct;
        String str;
        Aweme aweme = this.a;
        if (aweme == null || (chanFeedLiveStruct = aweme.chanFeedLive) == null || (str = chanFeedLiveStruct.title) == null) {
            return "";
        }
        return str;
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
            if (r2 == 0) goto L3b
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
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945420abJ.LJI():java.lang.String");
    }

    public C945420abJ(Aweme aweme) {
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
        if (!(c2Model instanceof C945420abJ) || !(c2Model2 instanceof C945420abJ)) {
            return false;
        }
        C945420abJ c945420abJ = (C945420abJ) c2Model;
        Aweme aweme2 = c945420abJ.a;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme aweme3 = ((C945420abJ) c2Model2).a;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2) || (aweme = c945420abJ.a) == null || aweme.getAid() == null) {
            return false;
        }
        return true;
    }
}
