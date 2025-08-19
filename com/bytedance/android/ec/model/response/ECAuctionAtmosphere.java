package com.bytedance.android.ec.model.response;

import X.C261950A8g;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECAuctionAtmosphere implements Serializable {
    public static final C261950A8g Companion = new Object() { // from class: X.0A8g
    };

    @SerializedName("count_down")
    public final ECAuctionCountdownAtmosphere countDown;

    @SerializedName("digital")
    public final ECAuctionDigitalAtmosphere digital;

    public final ECAuctionAtmosphere copy(ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere, ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere) {
        return new ECAuctionAtmosphere(eCAuctionCountdownAtmosphere, eCAuctionDigitalAtmosphere);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionAtmosphere)) {
            return false;
        }
        ECAuctionAtmosphere eCAuctionAtmosphere = (ECAuctionAtmosphere) obj;
        return Intrinsics.areEqual(this.countDown, eCAuctionAtmosphere.countDown) && Intrinsics.areEqual(this.digital, eCAuctionAtmosphere.digital);
    }

    public int hashCode() {
        ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere = this.countDown;
        int iHashCode = (eCAuctionCountdownAtmosphere == null ? 0 : eCAuctionCountdownAtmosphere.hashCode()) * 31;
        ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere = this.digital;
        return iHashCode + (eCAuctionDigitalAtmosphere != null ? eCAuctionDigitalAtmosphere.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionAtmosphere(countDown=");
        sb.append(this.countDown);
        sb.append(", digital=");
        sb.append(this.digital);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECAuctionCountdownAtmosphere getCountDown() {
        return this.countDown;
    }

    public final ECAuctionDigitalAtmosphere getDigital() {
        return this.digital;
    }

    public ECAuctionAtmosphere() {
        this(null, null);
    }

    public ECAuctionAtmosphere(ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere, ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere) {
        this.countDown = eCAuctionCountdownAtmosphere;
        this.digital = eCAuctionDigitalAtmosphere;
    }
}
