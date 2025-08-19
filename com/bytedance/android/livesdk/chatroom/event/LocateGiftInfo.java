package com.bytedance.android.livesdk.chatroom.event;

import X.C1647710ss2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LocateGiftInfo {
    public static final C1647710ss2 Companion = new C1647710ss2();
    public final int actionWhenNotExist;
    public final int buffLevel;
    public String cardName;
    public final boolean isSecondLocate;
    public final String jumpSchema;
    public final boolean needAnimWhenLocated;
    public final String refId;
    public final boolean stayWithCurrentPosition;
    public final int targetCounterPosition;
    public long targetGiftId;
    public final int targetPageType;
    public long targetPropDefId;
    public final String tipsWhenNotExist;

    @JvmStatic
    public static final LocateGiftInfo getDefault() {
        Companion.getClass();
        return C1647710ss2.LIZ();
    }

    @JvmStatic
    public static final LocateGiftInfo getDefault(int i) {
        Companion.getClass();
        return C1647710ss2.LIZIZ(i);
    }

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.targetPageType), Long.valueOf(this.targetGiftId), this.tipsWhenNotExist, Integer.valueOf(this.actionWhenNotExist), Boolean.valueOf(this.needAnimWhenLocated), Integer.valueOf(this.buffLevel), Boolean.valueOf(this.stayWithCurrentPosition), Boolean.valueOf(this.isSecondLocate), this.cardName, this.jumpSchema, Integer.valueOf(this.targetCounterPosition), this.refId, Long.valueOf(this.targetPropDefId)};
    }

    public final LocateGiftInfo copy(int i, long j, String tipsWhenNotExist, int i2, boolean z, int i3, boolean z2, boolean z3, String cardName, String jumpSchema, int i4, String refId, long j2) {
        Intrinsics.checkNotNullParameter(tipsWhenNotExist, "tipsWhenNotExist");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        Intrinsics.checkNotNullParameter(refId, "refId");
        return new LocateGiftInfo(i, j, tipsWhenNotExist, i2, z, i3, z2, z3, cardName, jumpSchema, i4, refId, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocateGiftInfo) {
            return CheckNpe.checkEqual(((LocateGiftInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocateGiftInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getActionWhenNotExist() {
        return this.actionWhenNotExist;
    }

    public final int getBuffLevel() {
        return this.buffLevel;
    }

    public final String getCardName() {
        return this.cardName;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final boolean getNeedAnimWhenLocated() {
        return this.needAnimWhenLocated;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final boolean getStayWithCurrentPosition() {
        return this.stayWithCurrentPosition;
    }

    public final int getTargetCounterPosition() {
        return this.targetCounterPosition;
    }

    public final long getTargetGiftId() {
        return this.targetGiftId;
    }

    public final int getTargetPageType() {
        return this.targetPageType;
    }

    public final long getTargetPropDefId() {
        return this.targetPropDefId;
    }

    public final String getTipsWhenNotExist() {
        return this.tipsWhenNotExist;
    }

    public final boolean isSecondLocate() {
        return this.isSecondLocate;
    }

    public LocateGiftInfo() {
        this(0, -1L, "寻找礼物失败啦～重新打开礼物栏试试", 0, true, 0, false, false, "", "", -1, "", -1L);
    }

    public final LocateGiftInfo setLocateSecond() {
        return copy(this.targetPageType, this.targetGiftId, this.tipsWhenNotExist, this.actionWhenNotExist, this.needAnimWhenLocated, this.buffLevel, this.stayWithCurrentPosition, true, this.cardName, this.jumpSchema, this.targetCounterPosition, this.refId, this.targetPropDefId);
    }

    public final void setTargetGiftId(long j) {
        this.targetGiftId = j;
    }

    public final void setTargetPropDefId(long j) {
        this.targetPropDefId = j;
    }

    public final void setCardName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocateGiftInfo(int i, String tipsWhenNotExist, int i2, boolean z, long j) {
        this(i, -1L, tipsWhenNotExist, i2, z, 0, false, false, "", "", -1, "", j);
        Intrinsics.checkNotNullParameter(tipsWhenNotExist, "tipsWhenNotExist");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocateGiftInfo(int i, long j, String tipsWhenNotExist, int i2, boolean z, int i3) {
        this(i, j, tipsWhenNotExist, i2, z, i3, false, false, "", "", -1, "", -1L);
        Intrinsics.checkNotNullParameter(tipsWhenNotExist, "tipsWhenNotExist");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocateGiftInfo(int i, long j, String tipsWhenNotExist, int i2, boolean z, int i3, String cardName, String jumpSchema, String refId) {
        this(i, j, tipsWhenNotExist, i2, z, i3, false, false, cardName, jumpSchema, -1, refId, -1L);
        Intrinsics.checkNotNullParameter(tipsWhenNotExist, "tipsWhenNotExist");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        Intrinsics.checkNotNullParameter(refId, "refId");
    }

    public LocateGiftInfo(int i, long j, String tipsWhenNotExist, int i2, boolean z, int i3, boolean z2, boolean z3, String cardName, String jumpSchema, int i4, String refId, long j2) {
        Intrinsics.checkNotNullParameter(tipsWhenNotExist, "tipsWhenNotExist");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        Intrinsics.checkNotNullParameter(refId, "refId");
        this.targetPageType = i;
        this.targetGiftId = j;
        this.tipsWhenNotExist = tipsWhenNotExist;
        this.actionWhenNotExist = i2;
        this.needAnimWhenLocated = z;
        this.buffLevel = i3;
        this.stayWithCurrentPosition = z2;
        this.isSecondLocate = z3;
        this.cardName = cardName;
        this.jumpSchema = jumpSchema;
        this.targetCounterPosition = i4;
        this.refId = refId;
        this.targetPropDefId = j2;
    }
}
