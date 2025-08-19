package Y;

import X.InterfaceC1851510yAk;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes31.dex */
public class ACallableS0S1211000_36 implements Callable {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S1211000_36 aCallableS0S1211000_36) {
        BaseUserViewHolder baseUserViewHolder = (BaseUserViewHolder) aCallableS0S1211000_36.l1;
        baseUserViewHolder.v2(aCallableS0S1211000_36.i4, aCallableS0S1211000_36.s0, baseUserViewHolder.s, (Integer) aCallableS0S1211000_36.l2, aCallableS0S1211000_36.z3);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS0S1211000_36 aCallableS0S1211000_36) {
        TopListActiveStatusViewHolder topListActiveStatusViewHolder = (TopListActiveStatusViewHolder) aCallableS0S1211000_36.l1;
        topListActiveStatusViewHolder.v2(aCallableS0S1211000_36.i4, aCallableS0S1211000_36.s0, topListActiveStatusViewHolder.s, 0, aCallableS0S1211000_36.z3);
        InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) aCallableS0S1211000_36.l2;
        moment.LJJLIIIJ(recommendFriendsInfo, recommendFriendsInfo.LJIILLIIL(false));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS0S1211000_36 r23) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1211000_36.call$0(Y.ACallableS0S1211000_36):java.lang.Object");
    }

    public ACallableS0S1211000_36(int i, String str, Object obj, Object obj2, boolean z, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.l2 = obj2;
        this.i4 = i;
        this.z3 = z;
        this.s0 = str;
    }
}
