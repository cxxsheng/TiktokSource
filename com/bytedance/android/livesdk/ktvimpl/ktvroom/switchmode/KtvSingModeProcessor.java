package com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode;

import X.AbstractC315820CJl;
import X.C0CCM;
import X.C0CK9;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C311350C2g;
import X.C313870CBy;
import X.C315040CGl;
import X.C315050CGm;
import X.C315070CGo;
import X.C315080CGp;
import X.InterfaceC1448940nhR;
import X.InterfaceC314030CCo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvSingModeProcessor {
    public KtvSingMode LIZ;
    public boolean LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SingModeStartType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SingModeStartType[] $VALUES;
        public static final SingModeStartType BeSinger;
        public static final SingModeStartType SingModeChange;

        public static EnumEntries<SingModeStartType> getEntries() {
            return $ENTRIES;
        }

        public static SingModeStartType[] values() {
            return (SingModeStartType[]) $VALUES.clone();
        }

        static {
            SingModeStartType singModeStartType = new SingModeStartType("BeSinger", 0);
            BeSinger = singModeStartType;
            SingModeStartType singModeStartType2 = new SingModeStartType("SingModeChange", 1);
            SingModeChange = singModeStartType2;
            SingModeStartType[] singModeStartTypeArr = {singModeStartType, singModeStartType2};
            $VALUES = singModeStartTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(singModeStartTypeArr);
        }

        public static SingModeStartType valueOf(String str) {
            return (SingModeStartType) Enum.valueOf(SingModeStartType.class, str);
        }

        public SingModeStartType(String str, int i) {
        }
    }

    public KtvSingModeProcessor(KtvSingMode singMode) {
        Intrinsics.checkNotNullParameter(singMode, "singMode");
        this.LIZ = singMode;
        this.LIZIZ = false;
    }

    public static void LIZ(KtvSingMode ktvSingMode, SingModeStartType singModeStartType) {
        C0CCM c0ccmCameraManager;
        int i = C315040CGl.LIZ[ktvSingMode.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startUseVideoMode2Sing，startType=");
            sb.append(singModeStartType);
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            int i2 = C315040CGl.LIZIZ[singModeStartType.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    InterfaceC314030CCo.LJIIIZ.getClass();
                    InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                    if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager()) != null) {
                        c0ccmCameraManager.LIZ("self_apply");
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Long l = (Long) KtvSettingHelper.LJJIJIIJI.getValue();
            Intrinsics.checkNotNullExpressionValue(l, "<get-LIVE_KTV_OPEN_CAMERA_COUNT_DOWN_TIME>(...)");
            UtilityKotlinExtentionsKt.LJIIZILJ(l.longValue(), false, true, AFLambdaS302S0000000_6.get$arr$(245));
        }
    }

    public static void LIZIZ(KtvSingMode ktvSingMode, AbstractC315820CJl abstractC315820CJl, KtvSingMode ktvSingMode2) {
        C0CCM c0ccmCameraManager;
        AbstractC315820CJl abstractC315820CJl2;
        String string;
        C0CCM c0ccmCameraManager2;
        C0CCM c0ccmCameraManager3;
        int i = C315040CGl.LIZ[ktvSingMode.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopUseVideoMode2Sing, currentMode=");
            sb.append(C311350C2g.LIZ());
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(abstractC315820CJl, C315070CGo.LJ)) {
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager3 = interfaceC314030CCoLIZ.cameraManager()) != null) {
                    c0ccmCameraManager3.LIZLLL();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(abstractC315820CJl, C315050CGm.LJ)) {
                return;
            }
            if (ktvSingMode2 == KtvSingMode.DIGIT_AVATAR) {
                abstractC315820CJl2 = C315080CGp.LJ;
            } else {
                abstractC315820CJl2 = abstractC315820CJl;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ttlive_link_camera stopUseVideoMode2Sing newMode=");
            sb2.append(ktvSingMode2);
            sb2.append(' ');
            sb2.append(abstractC315820CJl2);
            ALogger.w("KtvDigitAvatar", StringBuilderCache.release(sb2));
            C0CK9 c0ck9 = C0CK9.LJFF;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("camera_close_type", abstractC315820CJl.toString());
            if (ktvSingMode2 == null || (string = ktvSingMode2.toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("new_mode", string);
            Map<String, String> params = MapsKt__MapsKt.mutableMapOf(pairArr);
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO callback = C1448920nhP.LIZIZ;
            C1451820nm5 config = C1451820nm5.LIZLLL;
            c0ck9.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(config, "config");
            c0ck9.LJ("close_camera_by_self", params, callback, config);
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ2 == null || (c0ccmCameraManager2 = interfaceC314030CCoLIZ2.cameraManager()) == null) {
                return;
            }
            c0ccmCameraManager2.LJFF(abstractC315820CJl2);
            return;
        }
        C315070CGo c315070CGo = C315070CGo.LJ;
        if (Intrinsics.areEqual(abstractC315820CJl, c315070CGo)) {
            ALogger.i("KtvDigitAvatar", "KtvSingMode.AUDIO song end stopUseAudioMode2Sing");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("stopUseAudioMode2Sing, currentMode=");
            sb3.append(C311350C2g.LIZ());
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb3));
            if (Intrinsics.areEqual(abstractC315820CJl, c315070CGo)) {
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ3 = C313870CBy.LIZ();
                if (interfaceC314030CCoLIZ3 != null && (c0ccmCameraManager = interfaceC314030CCoLIZ3.cameraManager()) != null) {
                    c0ccmCameraManager.LIZLLL();
                }
            }
        }
    }
}
