package com.bytedance.android.live.revlink.impl.audience;

import X.C20881316gi;
import X.C20899316jc;
import X.C20924616nh;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class EnterRoomLinkInfoChecker {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class Error {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Error[] $VALUES;
        public static final Error LINKER_MAP_CONTAINS_1_AND_7;
        public static final Error LINKER_MAP_MULTI_BUT_LINK_MIC_NONNULL;
        public static final Error LINKER_MAP_PK_BUT_LINK_MIC_NULL;
        public static final Error LINKER_MAP_PK_BUT_PLAY_MODE_MULTI_PK;
        public final int code;
        public final String msg;

        public static EnumEntries<Error> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        static {
            Error error = new Error("LINKER_MAP_CONTAINS_1_AND_7", 0, 10001, "linker_map contains 1 and 7");
            LINKER_MAP_CONTAINS_1_AND_7 = error;
            Error error2 = new Error("LINKER_MAP_PK_BUT_LINK_MIC_NULL", 1, BuildConfig.VERSION_CODE, "linker_map pk but link_mic null");
            LINKER_MAP_PK_BUT_LINK_MIC_NULL = error2;
            Error error3 = new Error("LINKER_MAP_PK_BUT_PLAY_MODE_MULTI_PK", 2, 10003, "linker_map pk but play_mode=multi_pk");
            LINKER_MAP_PK_BUT_PLAY_MODE_MULTI_PK = error3;
            Error error4 = new Error("LINKER_MAP_MULTI_BUT_LINK_MIC_NONNULL", 3, 10004, "linker_map multi but link_mic nonnull");
            LINKER_MAP_MULTI_BUT_LINK_MIC_NONNULL = error4;
            Error[] errorArr = {error, error2, error3, error4};
            $VALUES = errorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorArr);
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public Error(String str, int i, int i2, String str2) {
            this.code = i2;
            this.msg = str2;
        }
    }

    public final void LIZIZ(Error error) {
        C20924616nh c20924616nhA;
        String value;
        C20899316jc c20899316jcA0;
        NextLiveData<String> nextLiveDataAr;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20924616nhA = interfaceC20901816k1.A()) != null) {
            int code = error.getCode();
            String errorMsg = error.getMsg();
            InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
            if (interfaceC20896516jA == null || (nextLiveDataAr = interfaceC20896516jA.Ar()) == null || (value = nextLiveDataAr.getValue()) == null) {
                value = "";
            }
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "business_api_name", "unexpected_enter_room_link_info");
            C20881316gi.LIZLLL(jSONObject, "sei", value);
            C20924616nh.LJIJJLI(c20924616nhA, "unexpected_enter_room_link_info", jSONObject, code, errorMsg, null, 16);
            InterfaceC20901816k1 interfaceC20901816k12 = c20924616nhA.c;
            if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                C20899316jc.LJI(c20899316jcA0, "unexpected_enter_room_link_info", code, errorMsg, 0, 0, null, null, null, 248);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C20870516ey r13) {
        /*
            r12 = this;
            r4 = 0
            if (r13 == 0) goto L26
            com.bytedance.android.live.revenue.model.extension.IRoomLinkExt r7 = r13.LIZIZ
            java.util.Map<java.lang.String, java.lang.Long> r5 = r13.LIZ
            if (r5 != 0) goto Ld
        L9:
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
        Ld:
            r3 = 4
            java.lang.String r2 = "ttlive_revlink"
            if (r7 != 0) goto L28
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "linkRoom is null, linkMap="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZJ(r3, r2, r0, r4)
            return
        L26:
            r7 = r4
            goto L9
        L28:
            java.lang.String r0 = "1"
            java.lang.Object r0 = r5.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            r10 = -1
            if (r0 == 0) goto L57
            long r8 = r0.longValue()
        L38:
            java.lang.String r0 = "7"
            java.lang.Object r0 = r5.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L46
            long r10 = r0.longValue()
        L46:
            com.bytedance.android.livesdk.link.model.IRoomLinkInfo r0 = r7.getLinkMicInfo()
            r5 = 0
            if (r0 != 0) goto L5a
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 >= 0) goto L5a
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 >= 0) goto L5a
            return
        L57:
            r8 = -1
            goto L38
        L5a:
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lb0
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 <= 0) goto L68
            com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker$Error r0 = com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker.Error.LINKER_MAP_CONTAINS_1_AND_7
            r12.LIZIZ(r0)
        L67:
            return
        L68:
            X.16ez r0 = r13.LIZJ
            if (r0 != 0) goto L91
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room.link_mic="
            r1.append(r0)
            com.bytedance.android.livesdk.link.model.IRoomLinkInfo r0 = r7.getLinkMicInfo()
            if (r0 == 0) goto L8f
            java.lang.String r0 = X.C0PH7.LIZ(r0)
        L7f:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZJ(r3, r2, r0, r4)
            com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker$Error r0 = com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker.Error.LINKER_MAP_PK_BUT_LINK_MIC_NULL
            r12.LIZIZ(r0)
            return
        L8f:
            r0 = r4
            goto L7f
        L91:
            com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r7.getLinkerDetail()
            if (r0 == 0) goto L67
            java.util.List r2 = r0.getPlayModes()
            if (r2 == 0) goto L67
            r0 = 3
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r1 = r2.contains(r0)
            r0 = 1
            if (r1 != r0) goto L67
            com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker$Error r0 = com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker.Error.LINKER_MAP_PK_BUT_PLAY_MODE_MULTI_PK
            r12.LIZIZ(r0)
            return
        Lb0:
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 <= 0) goto L67
            X.16ez r0 = r13.LIZJ
            if (r0 == 0) goto L67
            com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker$Error r0 = com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker.Error.LINKER_MAP_MULTI_BUT_LINK_MIC_NONNULL
            r12.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker.LIZ(X.16ey):void");
    }

    public EnterRoomLinkInfoChecker(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC20901816k1;
    }
}
