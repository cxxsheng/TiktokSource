package com.bytedance.android.livesdk.event;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MentionSendInfo implements ISendInfo {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IBaseUser LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MentionSendInfo)) {
            return false;
        }
        MentionSendInfo mentionSendInfo = (MentionSendInfo) obj;
        return this.LIZ == mentionSendInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, mentionSendInfo.LIZIZ) && this.LIZJ == mentionSendInfo.LIZJ && this.LIZLLL == mentionSendInfo.LIZLLL && Intrinsics.areEqual(this.LJ, mentionSendInfo.LJ) && this.LJFF == mentionSendInfo.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        IBaseUser iBaseUser = this.LJ;
        return ((iHashCode + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionSendInfo(type=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", start=");
        sb.append(this.LIZJ);
        sb.append(", length=");
        sb.append(this.LIZLLL);
        sb.append(", user=");
        sb.append(this.LJ);
        sb.append(", isFromMentionList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final int getLength() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final int getStart() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final int getType() {
        return this.LIZ;
    }

    public final IBaseUser getUser() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final String getValue() {
        return this.LIZIZ;
    }

    public MentionSendInfo(String value, int i, int i2, IBaseUser iBaseUser, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = 2;
        this.LIZIZ = value;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = iBaseUser;
        this.LJFF = z;
    }
}
