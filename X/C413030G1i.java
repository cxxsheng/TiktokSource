package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.feed.api.MentionFeedApi;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413030G1i extends C413050G1k {
    public final List<C413000G1f> p = new ArrayList();
    public boolean q;

    @Override // X.C413050G1k, X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.q;
    }

    @Override // X.C413050G1k, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) {
        handleData((MentionFeedResponse) obj);
    }

    @Override // X.C413050G1k, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIIJ(8, false);
    }

    @Override // X.C413050G1k, X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIIJ(3, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016b A[PHI: r5
      0x016b: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:98:0x0169, B:96:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C413050G1k
    /* renamed from: LJIJJ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse r27) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C413030G1i.handleData(com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse):void");
    }

    public static final void LJJIIZ(C413030G1i c413030G1i, List<C413000G1f> list) {
        List<C413000G1f> list2;
        if (list != null) {
            for (C413000G1f c413000G1f : list) {
                String strLIZ = c413000G1f.LIZ();
                String strLIZIZ = c413000G1f.LIZIZ();
                c413030G1i.getClass();
                if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLIZIZ) && (list2 = c413030G1i.p) != null) {
                    ((ArrayList) list2).add(new C413000G1f(strLIZIZ, strLIZ));
                }
            }
        }
    }

    public static final Aweme LJJIIZI(C413030G1i c413030G1i, Aweme aweme) {
        String aid;
        String aid2;
        Set<String> set = c413030G1i.g;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (!set.contains(aid)) {
            Set<String> set2 = c413030G1i.g;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            set2.add(str);
            return AwemeService.LJIJI().LLIIIZ(aweme);
        }
        return aweme;
    }

    public final void LJJIIJ(final int i, final boolean z) {
        Observable observableLIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z && this.a) {
            MentionFeedApi mentionFeedApi = C412280FzL.LIZ;
            observableLIZ = C412280FzL.LIZ(this.b, this.c, this.d, this.f, Integer.valueOf(this.f1562m), this.p, Integer.valueOf(i));
        } else {
            MentionFeedApi mentionFeedApi2 = C412280FzL.LIZ;
            observableLIZ = C412280FzL.LIZ(this.b, this.c, this.d, this.f, Integer.valueOf(this.f1562m), this.p, Integer.valueOf(i));
        }
        observableLIZ.subscribe(new Observer<MentionFeedResponse>() { // from class: X.0G1j
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJII(e);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.o.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(MentionFeedResponse mentionFeedResponse) {
                int i2;
                MentionFeedResponse response = mentionFeedResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                boolean z2 = z;
                if (z2) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                if (this.a.mListQueryType == 1 && response.getData() == null && response.getHasMore() == null) {
                    this.a.LJJII(new Exception("mentnion/feed response is empty data"));
                    C413030G1i c413030G1i = this.a;
                    C413050G1k.LJJI((int) jCurrentTimeMillis2, i, i2, z2 ? 1 : 0, c413030G1i.f, false);
                    return;
                }
                C413030G1i c413030G1i2 = this.a;
                C413050G1k.LJJI((int) jCurrentTimeMillis2, i, i2, z2 ? 1 : 0, c413030G1i2.f, true);
                this.a.LJJII(response);
            }
        });
    }
}
