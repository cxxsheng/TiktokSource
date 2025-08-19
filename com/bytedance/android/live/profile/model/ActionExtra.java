package com.bytedance.android.live.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ActionExtra {

    @SerializedName("invite_text")
    public final String inviteText;

    @SerializedName("effect_show_count")
    public final int sweepCount;

    private Object[] getObjects() {
        return new Object[]{this.inviteText, Integer.valueOf(this.sweepCount)};
    }

    public final ActionExtra copy(String inviteText, int i) {
        Intrinsics.checkNotNullParameter(inviteText, "inviteText");
        return new ActionExtra(inviteText, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionExtra) {
            return CheckNpe.checkEqual(((ActionExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ActionExtra:%s,%s", getObjects());
    }

    public final String getInviteText() {
        return this.inviteText;
    }

    public final int getSweepCount() {
        return this.sweepCount;
    }

    public ActionExtra() {
        this("", 0);
    }

    public ActionExtra(String inviteText, int i) {
        Intrinsics.checkNotNullParameter(inviteText, "inviteText");
        this.inviteText = inviteText;
        this.sweepCount = i;
    }
}
