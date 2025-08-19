package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2EnterVideoAnimOptimizeExp;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.ObjectHelperImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9D, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1B9D implements C2Model, C13KR, C13KQ, InterfaceC942300aWH, InterfaceC551800Ldn {
    public Function1<? super Aweme, ? extends UrlModel> a;
    public Aweme b;

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.b;
    }

    public C1B9D() {
        new ObjectHelperImpl();
    }

    @Override // X.C13KP
    public final String LJ() {
        String aid;
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.C13KQ
    public final Aweme LJFF() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.isNormalVideo()) {
            return this.b;
        }
        return null;
    }

    public int hashCode() {
        Aweme aweme = this.b;
        if (aweme != null) {
            return aweme.hashCode();
        }
        return 0;
    }

    @Override // X.C13KR
    public final UrlModel LIZ() {
        Aweme aweme;
        Video video;
        if (C21629519e6.LJJJIL(this.b)) {
            List<UrlModel> listLIZIZ = CommonFeedServiceImpl.LJJJ().LIZIZ(this.b);
            if (listLIZIZ != null) {
                return (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            }
            return null;
        }
        Lazy lazy = C2EnterVideoAnimOptimizeExp.LIZIZ;
        if (((C1919480zwN) lazy.getValue()).LIZIZ() && ((C1919480zwN) lazy.getValue()).LJ() == 2 && C21629519e6.LJJLIIJ(this.b) && (aweme = this.b) != null && (video = aweme.getVideo()) != null) {
            return video.getOriginCover();
        }
        return null;
    }

    @Override // X.C13KR
    public final UrlModel LJIILIIL() {
        Video video;
        IRoom liveRoom;
        IImageModel cover;
        UrlModel urlModelInvoke;
        Aweme aweme = this.b;
        if (aweme == null) {
            return null;
        }
        Function1<? super Aweme, ? extends UrlModel> function1 = this.a;
        if (function1 != null && (urlModelInvoke = function1.invoke(aweme)) != null) {
            return urlModelInvoke;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && aweme2.getAwemeType() == 101) {
            Aweme aweme3 = this.b;
            if (aweme3 == null || (liveRoom = aweme3.getLiveRoom()) == null || (cover = liveRoom.getCover()) == null) {
                return null;
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(cover.getUri());
            urlModel.setUrlList(cover.getUrls());
            return urlModel;
        }
        Aweme aweme4 = this.b;
        if (aweme4 == null || (video = aweme4.getVideo()) == null) {
            return null;
        }
        return video.getCover();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B9D)) {
            return false;
        }
        return Intrinsics.areEqual(this.b, ((C1B9D) obj).b);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        C1B9D c1b9d;
        C1B9D c1b9d2;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        String aid2 = null;
        if (c2Model instanceof C1B9D) {
            c1b9d = (C1B9D) c2Model;
        } else {
            c1b9d = null;
        }
        if (c2Model2 instanceof C1B9D) {
            c1b9d2 = (C1B9D) c2Model2;
        } else {
            c1b9d2 = null;
        }
        if (c1b9d != null && (aweme2 = c1b9d.b) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (aid == null || aid.length() == 0) {
            return false;
        }
        if (c1b9d2 != null && (aweme = c1b9d2.b) != null) {
            aid2 = aweme.getAid();
        }
        return Intrinsics.areEqual(aid, aid2);
    }
}
