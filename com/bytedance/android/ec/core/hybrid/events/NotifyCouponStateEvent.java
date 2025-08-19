package com.bytedance.android.ec.core.hybrid.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class NotifyCouponStateEvent {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final JSONObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotifyCouponStateEvent)) {
            return false;
        }
        NotifyCouponStateEvent notifyCouponStateEvent = (NotifyCouponStateEvent) obj;
        return Intrinsics.areEqual(this.LIZ, notifyCouponStateEvent.LIZ) && this.LIZIZ == notifyCouponStateEvent.LIZIZ && this.LIZJ == notifyCouponStateEvent.LIZJ && Intrinsics.areEqual(this.LIZLLL, notifyCouponStateEvent.LIZLLL) && this.LJ == notifyCouponStateEvent.LJ && this.LJFF == notifyCouponStateEvent.LJFF && Intrinsics.areEqual(this.LJI, notifyCouponStateEvent.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.LJI;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotifyCouponStateEvent(state=");
        sb.append(this.LIZ);
        sb.append(", num=");
        sb.append(this.LIZIZ);
        sb.append(", isSpecialRoom=");
        sb.append(this.LIZJ);
        sb.append(", couponShowType=");
        sb.append(this.LIZLLL);
        sb.append(", animate=");
        sb.append(this.LJ);
        sb.append(", useNative=");
        sb.append(this.LJFF);
        sb.append(", logData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAnimate() {
        return this.LJ;
    }

    public final String getCouponShowType() {
        return this.LIZLLL;
    }

    public final JSONObject getLogData() {
        return this.LJI;
    }

    public final int getNum() {
        return this.LIZIZ;
    }

    public final String getState() {
        return this.LIZ;
    }

    public final boolean getUseNative() {
        return this.LJFF;
    }

    public final boolean isSpecialRoom() {
        return this.LIZJ;
    }

    public NotifyCouponStateEvent() {
        this("HIDE", 0, false, "auto", false, false, null);
    }

    public NotifyCouponStateEvent(String state, int i, boolean z, String couponShowType, boolean z2, boolean z3, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(couponShowType, "couponShowType");
        this.LIZ = state;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = couponShowType;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = jSONObject;
    }
}
