package X;

import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.mention.strategy.base.MentionBaseStrategy;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Clb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2244041Clb implements Observer<SummonFriendList> {
    public final String a;
    public final boolean b;
    public final String c;
    public final /* synthetic */ MentionBaseStrategy d;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        int i;
        Intrinsics.checkNotNullParameter(e, "e");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keyword: ");
        sb.append(this.a);
        sb.append(", error: ");
        sb.append(e);
        ALog.e(str, StringBuilderCache.release(sb));
        MentionBaseStrategy mentionBaseStrategy = this.d;
        mentionBaseStrategy.getClass();
        if (!(e instanceof NetworkNotAvailabeException) && !(e instanceof TimeoutException)) {
            i = 0;
        } else {
            i = 1;
        }
        mentionBaseStrategy.LJII = i;
        MentionBaseStrategy mentionBaseStrategy2 = this.d;
        String str2 = this.a;
        boolean z = !this.b;
        InterfaceC2244091Clg interfaceC2244091Clg = mentionBaseStrategy2.LIZLLL;
        if (interfaceC2244091Clg != null) {
            interfaceC2244091Clg.LJ(mentionBaseStrategy2.LJII, str2, z);
        }
        mentionBaseStrategy2.LJII = 0;
    }

    @Override // io.reactivex.Observer
    public final void onNext(SummonFriendList summonFriendList) {
        Integer numValueOf;
        SummonFriendList t2 = summonFriendList;
        Intrinsics.checkNotNullParameter(t2, "t");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keyword: ");
        sb.append(this.a);
        sb.append(", size: ");
        List<SummonFriendItem> items = t2.getItems();
        if (items != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i(str, StringBuilderCache.release(sb));
        InterfaceC2244091Clg interfaceC2244091Clg = this.d.LIZLLL;
        if (interfaceC2244091Clg != null) {
            interfaceC2244091Clg.LJII(this.a, t2, this.b);
        }
    }

    public C2244041Clb(MentionBaseStrategy mentionBaseStrategy, String keyword, boolean z, String tag) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.d = mentionBaseStrategy;
        this.a = keyword;
        this.b = z;
        this.c = tag;
    }
}
