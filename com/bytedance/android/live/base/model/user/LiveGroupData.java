package com.bytedance.android.live.base.model.user;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveGroupData {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveGroupData) {
            return CheckNpe.checkEqual(((LiveGroupData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveGroupData:%s,%s,%s,%s", LIZ());
    }

    public final String getAvatarUrl() {
        return this.LIZLLL;
    }

    public final String getGroupId() {
        return this.LIZ;
    }

    public final long getMemberCount() {
        return this.LIZIZ;
    }

    public final String getName() {
        return this.LIZJ;
    }

    public LiveGroupData(String groupId, long j, String name, String avatarUrl) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        this.LIZ = groupId;
        this.LIZIZ = j;
        this.LIZJ = name;
        this.LIZLLL = avatarUrl;
    }
}
