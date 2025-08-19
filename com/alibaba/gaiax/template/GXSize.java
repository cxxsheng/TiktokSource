package com.alibaba.gaiax.template;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C20300114Om;
import X.C20300214On;
import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.utils.GXScreenUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public abstract class GXSize {
    public static final Companion Companion = new Companion();

    public static final class Auto extends GXSize {
        public static final Auto INSTANCE = new Auto();
    }

    public static final class Undefined extends GXSize {
        public static final Undefined INSTANCE = new Undefined();
    }

    public static final class PE extends GXSize {
        public final String targetName;
        public final float targetValue;

        private Object[] getObjects() {
            return new Object[]{this.targetName, Float.valueOf(this.targetValue)};
        }

        public final PE copy(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            return new PE(targetName, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PE) {
                return CheckNpe.checkEqual(((PE) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GXSize$PE:%s,%s", getObjects());
        }

        public final String getTargetName() {
            return this.targetName;
        }

        public final float getTargetValue() {
            return this.targetValue;
        }

        public PE(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            this.targetName = targetName;
            this.targetValue = f;
        }
    }

    public static final class PT extends GXSize {
        public final String targetName;
        public final float targetValue;

        private Object[] getObjects() {
            return new Object[]{this.targetName, Float.valueOf(this.targetValue)};
        }

        public final PT copy(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            return new PT(targetName, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PT) {
                return CheckNpe.checkEqual(((PT) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GXSize$PT:%s,%s", getObjects());
        }

        public final String getTargetName() {
            return this.targetName;
        }

        public final float getTargetValue() {
            return this.targetValue;
        }

        public PT(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            this.targetName = targetName;
            this.targetValue = f;
        }
    }

    public static final class PX extends GXSize {
        public final String targetName;
        public final float targetValue;

        private Object[] getObjects() {
            return new Object[]{this.targetName, Float.valueOf(this.targetValue)};
        }

        public final PX copy(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            return new PX(targetName, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PX) {
                return CheckNpe.checkEqual(((PX) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GXSize$PX:%s,%s", getObjects());
        }

        public final String getTargetName() {
            return this.targetName;
        }

        public final float getTargetValue() {
            return this.targetValue;
        }

        public PX(String targetName, float f) {
            Intrinsics.checkNotNullParameter(targetName, "targetName");
            this.targetName = targetName;
            this.targetValue = f;
        }
    }

    public final String getName() {
        if (this instanceof PX) {
            return ((PX) this).getTargetName();
        }
        if (this instanceof PE) {
            return ((PE) this).getTargetName();
        }
        if (this instanceof PT) {
            return ((PT) this).getTargetName();
        }
        if (this instanceof Auto) {
            return "Auto";
        }
        if (this instanceof Undefined) {
            return "Undefined";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final float getValueFloat() {
        if (this instanceof PX) {
            return ((PX) this).getTargetValue();
        }
        if (this instanceof PE) {
            return ((PE) this).getTargetValue();
        }
        if (this instanceof PT) {
            return Companion.ptToPx(((PT) this).getTargetValue());
        }
        return 0.0f;
    }

    public final int getValueInt() {
        float fPtToPx;
        if (this instanceof PX) {
            fPtToPx = ((PX) this).getTargetValue();
        } else if (this instanceof PE) {
            fPtToPx = ((PE) this).getTargetValue();
        } else if (this instanceof PT) {
            fPtToPx = Companion.ptToPx(((PT) this).getTargetValue());
        } else {
            return 0;
        }
        return (int) fPtToPx;
    }

    public final C14PH getValueDimension() {
        if (this instanceof PX) {
            return new C20300214On(((PX) this).getTargetValue());
        }
        if (this instanceof PE) {
            return new C20300114Om(((PE) this).getTargetValue());
        }
        if (this instanceof PT) {
            return new C20300214On(Companion.ptToPx(((PT) this).getTargetValue()));
        }
        if (this instanceof Auto) {
            return C14PI.LIZ;
        }
        if (this instanceof Undefined) {
            return C14PJ.LIZ;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final class Companion {
        private final float convertPE(String str) {
            return Float.parseFloat(replacePeToEmpty(str)) / 100.0f;
        }

        private final float convertPT(String str) {
            return Float.parseFloat(replacePtToEmpty(str));
        }

        private final float convertPx(String str) {
            return dpToPx(Float.parseFloat(replacePxToEmpty(str)));
        }

        private final String replacePeToEmpty(String str) {
            String strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        private final String replacePtToEmpty(String str) {
            String strSubstring = str.substring(0, str.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        private final String replacePxToEmpty(String str) {
            String strSubstring = str.substring(0, str.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int dpToIntPx(float f) {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics()));
        }

        public final float dpToPx(float f) {
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "Resources.getSystem()");
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, r1.getDisplayMetrics()));
        }

        public final float ptToPx(float f) {
            Float fConvert;
            GXScreenUtils gXScreenUtils = GXScreenUtils.INSTANCE;
            GXTemplateEngine.Companion companion = GXTemplateEngine.Companion;
            float fMin = Math.min(gXScreenUtils.getScreenWidthDP(companion.getInstance().getContext$GaiaX()), gXScreenUtils.getScreenHeightDP(companion.getInstance().getContext$GaiaX())) / dpToPx(375.0f);
            GXRegisterCenterApi.GXIExtensionSize extensionSize$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionSize$GaiaX();
            if (extensionSize$GaiaX != null && (fConvert = extensionSize$GaiaX.convert(fMin)) != null) {
                fMin = fConvert.floatValue();
            }
            return MathKt__MathJVMKt.roundToInt(dpToPx(f)) * Math.max(fMin, 1.0f);
        }

        public final GXSize create(String targetSize) {
            Float fCreate;
            Intrinsics.checkNotNullParameter(targetSize, "targetSize");
            String string = StringsKt__StringsKt.trim((CharSequence) targetSize).toString();
            if (StringsKt__StringsJVMKt.endsWith$default(string, "px", false, 2, null)) {
                return new PX(string, convertPx(string));
            }
            if (StringsKt__StringsJVMKt.endsWith$default(string, "pt", false, 2, null)) {
                return new PT(string, convertPT(string));
            }
            if (StringsKt__StringsJVMKt.endsWith$default(string, "%", false, 2, null)) {
                return new PE(string, convertPE(string));
            }
            if (Intrinsics.areEqual(string, "auto")) {
                return Auto.INSTANCE;
            }
            if (!StringsKt__StringsKt.isBlank(string)) {
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string);
                if (floatOrNull != null) {
                    return new PX(string, GXSize.Companion.dpToPx(floatOrNull.floatValue()));
                }
                GXRegisterCenterApi.GXIExtensionSize extensionSize$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionSize$GaiaX();
                if (extensionSize$GaiaX != null && (fCreate = extensionSize$GaiaX.create(string)) != null) {
                    return new PX(string, fCreate.floatValue());
                }
                return Undefined.INSTANCE;
            }
            return Undefined.INSTANCE;
        }
    }
}
