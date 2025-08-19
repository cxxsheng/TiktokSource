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

/* renamed from: X.1ClZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2244021ClZ implements Observer<SummonFriendList> {
    public final boolean a;
    public final String b;
    public final /* synthetic */ MentionBaseStrategy c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    @Override // io.reactivex.Observer
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void onNext(SummonFriendList t2) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(t2, "t");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size: ");
        List<SummonFriendItem> items = t2.getItems();
        if (items != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i(str, StringBuilderCache.release(sb));
        InterfaceC2244091Clg interfaceC2244091Clg = this.c.LIZLLL;
        if (interfaceC2244091Clg != null) {
            interfaceC2244091Clg.LJIIIZ(t2, !this.a);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        int i;
        Intrinsics.checkNotNullParameter(e, "e");
        ALog.e(this.b, e.toString());
        MentionBaseStrategy mentionBaseStrategy = this.c;
        mentionBaseStrategy.getClass();
        if (!(e instanceof NetworkNotAvailabeException) && !(e instanceof TimeoutException)) {
            i = 0;
        } else {
            i = 1;
        }
        mentionBaseStrategy.LJII = i;
        MentionBaseStrategy mentionBaseStrategy2 = this.c;
        boolean z = this.a;
        InterfaceC2244091Clg interfaceC2244091Clg = mentionBaseStrategy2.LIZLLL;
        if (interfaceC2244091Clg != null) {
            interfaceC2244091Clg.LJIIJ(mentionBaseStrategy2.LJII, z);
        }
        mentionBaseStrategy2.LJII = 0;
    }

    public C2244021ClZ(MentionBaseStrategy mentionBaseStrategy, boolean z, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.c = mentionBaseStrategy;
        this.a = z;
        this.b = tag;
    }
}
