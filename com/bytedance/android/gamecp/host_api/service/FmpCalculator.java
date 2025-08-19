package com.bytedance.android.gamecp.host_api.service;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FmpCalculator {
    public final String LIZ;
    public final String LIZIZ;
    public final View LIZJ;
    public final Window LIZLLL;
    public final FmpCallback LJ;
    public final long LJFF;
    public final int LJI;
    public final float LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FmpCalculator)) {
            return false;
        }
        FmpCalculator fmpCalculator = (FmpCalculator) obj;
        return Intrinsics.areEqual(this.LIZ, fmpCalculator.LIZ) && Intrinsics.areEqual(this.LIZIZ, fmpCalculator.LIZIZ) && Intrinsics.areEqual(this.LIZJ, fmpCalculator.LIZJ) && Intrinsics.areEqual(this.LIZLLL, fmpCalculator.LIZLLL) && Intrinsics.areEqual(this.LJ, fmpCalculator.LJ) && this.LJFF == fmpCalculator.LJFF && this.LJI == fmpCalculator.LJI && Float.compare(this.LJII, fmpCalculator.LJII) == 0 && this.LJIIIIZZ == fmpCalculator.LJIIIIZZ && this.LJIIIZ == fmpCalculator.LJIIIZ && this.LJIIJ == fmpCalculator.LJIIJ && this.LJIIJJI == fmpCalculator.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        FmpCallback fmpCallback = this.LJ;
        int iHashCode2 = fmpCallback == null ? 0 : fmpCallback.hashCode();
        long j = this.LJFF;
        int iFloatToIntBits = (((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII)) * 31;
        long j2 = this.LJIIIIZZ;
        return ((((((iFloatToIntBits + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "FmpCalculator(trackId=" + this.LIZ + ", page=" + this.LIZIZ + ", view=" + this.LIZJ + ", window=" + this.LIZLLL + ", fmpCallBack=" + this.LJ + ", fmpStartTime=" + this.LJFF + ", minStableChange=" + this.LJI + ", minStableChangeRate=" + this.LJII + ", fmpTimeOutDuration=" + this.LJIIIIZZ + ", enableIgnoreLynxBackground=" + this.LJIIIZ + ", waitFmpCompleteThresholdTime=" + this.LJIIJ + ", isCheckFrescoImageLoad=" + this.LJIIJJI + ')';
    }

    /* loaded from: classes17.dex */
    public interface FmpCallback {

        /* loaded from: classes35.dex */
        public static final class DefaultImpls {
            public static boolean canStartCalculate(FmpCallback fmpCallback) {
                return true;
            }

            public static boolean isViewValid(FmpCallback fmpCallback, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return true;
            }

            public static void onCalculateLayoutChange(FmpCallback fmpCallback, long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
            }
        }

        boolean canStartCalculate();

        boolean isViewValid(View view);

        void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z);

        void onFmpResult(Type type, long j, long j2, Metrics metrics);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class Type {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Type[] $VALUES;
            public static final Type Normal;
            public static final Type Timeout;
            public static final Type Touch;

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type type = new Type("Normal", 0);
                Normal = type;
                Type type2 = new Type("Touch", 1);
                Touch = type2;
                Type type3 = new Type("Timeout", 2);
                Timeout = type3;
                Type[] typeArr = {type, type2, type3};
                $VALUES = typeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public Type(String str, int i) {
            }
        }

        /* loaded from: classes13.dex */
        public static final class Metrics {
            public final long LIZ;
            public final long LIZIZ;
            public final long LIZJ;

            public final Object[] LIZ() {
                return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Metrics) {
                    return CheckNpe.checkEqual(((Metrics) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("FmpCalculator$FmpCallback$Metrics:%s,%s,%s", LIZ());
            }

            public Metrics(long j, long j2, long j3) {
                this.LIZ = j;
                this.LIZIZ = j2;
                this.LIZJ = j3;
            }
        }
    }

    public FmpCalculator(String trackId, String page, View view, Window window, FmpCallback fmpCallback, long j, int i, float f, long j2, boolean z, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3 = z;
        int i4 = i2;
        boolean z4 = z2;
        j = (i3 & 32) != 0 ? SystemClock.elapsedRealtime() : j;
        i = (i3 & 64) != 0 ? 50 : i;
        f = (i3 & 128) != 0 ? 2.0f : f;
        j2 = (i3 & 256) != 0 ? PageSessionHandleDelay.DEFAULT : j2;
        z3 = (i3 & 512) != 0 ? true : z3;
        i4 = (i3 & 1024) != 0 ? 800 : i4;
        z4 = (i3 & 2048) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ = trackId;
        this.LIZIZ = page;
        this.LIZJ = view;
        this.LIZLLL = window;
        this.LJ = fmpCallback;
        this.LJFF = j;
        this.LJI = i;
        this.LJII = f;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = z3;
        this.LJIIJ = i4;
        this.LJIIJJI = z4;
    }
}
