package com.bytedance.android.live.liveinteract.plantform.permission.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class BaseCheckException extends RuntimeException {
    public final CheckType checkType;
    public final String detailMessage;
    public final int linkType;
    public final OperateType operateType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CheckType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckType[] $VALUES;
        public static final CheckType AndroidPermission;
        public static final CheckType BroadcastPlugin;
        public static final CheckType DeviceSupported;
        public static final CheckType HostOperate;
        public static final CheckType InteractPlugin;
        public static final CheckType Login;
        public static final CheckType ServerPermission;
        public static final CheckType Shield;
        public static final CheckType VideoShortPlugin;
        public final String checkTypeStr;

        public static EnumEntries<CheckType> getEntries() {
            return $ENTRIES;
        }

        public final String getCheckTypeStr() {
            return this.checkTypeStr;
        }

        public static CheckType[] values() {
            return (CheckType[]) $VALUES.clone();
        }

        static {
            CheckType checkType = new CheckType("Login", 0, "login");
            Login = checkType;
            CheckType checkType2 = new CheckType("HostOperate", 1, "host_operate");
            HostOperate = checkType2;
            CheckType checkType3 = new CheckType("AndroidPermission", 2, "android_permission");
            AndroidPermission = checkType3;
            CheckType checkType4 = new CheckType("VideoShortPlugin", 3, "video_short_plugin");
            VideoShortPlugin = checkType4;
            CheckType checkType5 = new CheckType("InteractPlugin", 4, "interact_plugin");
            InteractPlugin = checkType5;
            CheckType checkType6 = new CheckType("BroadcastPlugin", 5, "broadcast_plugin");
            BroadcastPlugin = checkType6;
            CheckType checkType7 = new CheckType("ServerPermission", 6, "server_permission");
            ServerPermission = checkType7;
            CheckType checkType8 = new CheckType("Shield", 7, "shield");
            Shield = checkType8;
            CheckType checkType9 = new CheckType("DeviceSupported", 8, "device_supported");
            DeviceSupported = checkType9;
            CheckType[] checkTypeArr = {checkType, checkType2, checkType3, checkType4, checkType5, checkType6, checkType7, checkType8, checkType9};
            $VALUES = checkTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkTypeArr);
        }

        public static CheckType valueOf(String str) {
            return (CheckType) Enum.valueOf(CheckType.class, str);
        }

        public CheckType(String str, int i, String str2) {
            this.checkTypeStr = str2;
        }
    }

    public final CheckType getCheckType() {
        return this.checkType;
    }

    public final String getDetailMessage() {
        return this.detailMessage;
    }

    public final int getLinkType() {
        return this.linkType;
    }

    public final OperateType getOperateType() {
        return this.operateType;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCheckException(linkType=");
        sb.append(this.linkType);
        sb.append(", operateType=");
        sb.append(this.operateType);
        sb.append(", checkType=");
        sb.append(this.checkType);
        sb.append(", detailMessage='");
        sb.append(this.detailMessage);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(int i, OperateType operateType, CheckType checkType, String detailMessage) {
        super(detailMessage);
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.linkType = i;
        this.operateType = operateType;
        this.checkType = checkType;
        this.detailMessage = detailMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(int i, OperateType operateType, CheckType checkType, String detailMessage, Throwable throwable) {
        super(detailMessage, throwable);
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.linkType = i;
        this.operateType = operateType;
        this.checkType = checkType;
        this.detailMessage = detailMessage;
    }
}
