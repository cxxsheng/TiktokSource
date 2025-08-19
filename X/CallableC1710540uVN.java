package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0uVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class CallableC1710540uVN<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b = "feed_card_msg";
    public final /* synthetic */ String c = null;

    public CallableC1710540uVN(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        PetAIMsgAtUtil.LJ(this.a, this.b, this.c);
        return Unit.INSTANCE;
    }
}
