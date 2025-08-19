package Y;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes31.dex */
public class ACallableS0S1311000_36 implements Callable {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1311000_36 aCallableS0S1311000_36) {
        SkylightBuryComponent skylightBuryComponent = (SkylightBuryComponent) aCallableS0S1311000_36.l1;
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) aCallableS0S1311000_36.l2;
        skylightBuryComponent.LJJIJIIJI(recommendFriendsInfo, aCallableS0S1311000_36.s0, recommendFriendsInfo.LJIILLIIL(false), aCallableS0S1311000_36.i5, false);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1311000_36 aCallableS0S1311000_36) {
        SkylightBuryComponent skylightBuryComponent = (SkylightBuryComponent) aCallableS0S1311000_36.l1;
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) aCallableS0S1311000_36.l2;
        skylightBuryComponent.LJJIJIIJI(recommendFriendsInfo, aCallableS0S1311000_36.s0, recommendFriendsInfo.LJIILLIIL(false), aCallableS0S1311000_36.i5, false);
        return Unit.INSTANCE;
    }

    public ACallableS0S1311000_36(SkylightBuryComponent skylightBuryComponent, RecommendFriendsInfo recommendFriendsInfo, String str, boolean z, int i, Integer num, int i2) {
        this.$t = i2;
        this.l1 = skylightBuryComponent;
        this.l2 = recommendFriendsInfo;
        this.s0 = str;
        this.z4 = z;
        this.i5 = i;
        this.l3 = num;
    }
}
