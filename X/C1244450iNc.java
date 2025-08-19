package X;

import O.O;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.cert.token.HybridTokenCert;
import com.bytedance.bpea.core.abnormal.AbnormalHandleAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244450iNc implements InterfaceC1244060iMz {
    public JsonObject LIZ;
    public Integer LIZIZ;
    public final int LIZJ;

    public C1244450iNc(int i) {
        this.LIZJ = i;
    }

    public static AbnormalHandleAction LIZIZ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3344077) {
            if (iHashCode != 3433489) {
                if (iHashCode == 93832333 && str.equals("block")) {
                    return AbnormalHandleAction.ERROR;
                }
            } else if (str.equals("pass")) {
                return AbnormalHandleAction.IGNORE;
            }
        } else if (str.equals("mark")) {
            return AbnormalHandleAction.WARNING;
        }
        return AbnormalHandleAction.IGNORE;
    }

    @Override // X.InterfaceC1244060iMz
    public final AbnormalHandleAction LIZ(CertContext certContext) {
        Object objCreateFailure;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        JsonPrimitive asJsonPrimitive;
        JsonObject asJsonObject2;
        JsonPrimitive asJsonPrimitive2;
        String strC = "";
        boolean z = true;
        boolean z2 = false;
        try {
            String[] entryDataTypes = certContext.getEntryDataTypes();
            if (entryDataTypes != null) {
                for (String str : entryDataTypes) {
                    new StringBuilder();
                    String strC2 = O.C(strC, str);
                    new StringBuilder();
                    strC = O.C(strC2, Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (strC.length() > 0) {
                String strSubstring = strC.substring(0, strC.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                strC = strSubstring;
            }
            jsonObject = this.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.ha.CertHandler", "han", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jsonObject != null && (asJsonObject2 = jsonObject.getAsJsonObject(strC)) != null && (asJsonPrimitive2 = asJsonObject2.getAsJsonPrimitive(String.valueOf(this.LIZJ))) != null && asJsonPrimitive2.isString()) {
            String asString = asJsonPrimitive2.getAsString();
            Intrinsics.checkExpressionValueIsNotNull(asString, "asString");
            return LIZIZ(asString);
        }
        JsonObject jsonObject2 = this.LIZ;
        if (jsonObject2 != null && (asJsonObject = jsonObject2.getAsJsonObject("_default")) != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive(String.valueOf(this.LIZJ))) != null) {
            if (asJsonPrimitive.isString()) {
                String asString2 = asJsonPrimitive.getAsString();
                Intrinsics.checkExpressionValueIsNotNull(asString2, "asString");
                return LIZIZ(asString2);
            }
            objCreateFailure = Unit.INSTANCE;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e("BPEA-CertHandler", "parse remote config failed!", thM1869exceptionOrNullimpl);
        }
        Integer num = this.LIZIZ;
        if (num != null) {
            if ((num.intValue() & 8) <= 0) {
                z = false;
            }
            z2 = z;
        }
        if (z2) {
            if (certContext.getCert() instanceof HybridTokenCert) {
                if (strC.hashCode() == 552306757 && strC.equals("locationSDK")) {
                    int i = this.LIZJ;
                    if (i != -3001) {
                        if (i != -2101 && i != -2001) {
                            if (i != -1001) {
                                if (i != -1000) {
                                    return AbnormalHandleAction.IGNORE;
                                }
                            }
                        }
                        return AbnormalHandleAction.ERROR;
                    }
                    return AbnormalHandleAction.WARNING;
                }
                int i2 = this.LIZJ;
                if (i2 != -3001) {
                    if (i2 != -2001) {
                        if (i2 != -1001) {
                            return AbnormalHandleAction.IGNORE;
                        }
                    } else {
                        return AbnormalHandleAction.ERROR;
                    }
                }
                return AbnormalHandleAction.WARNING;
            }
            if (strC.hashCode() == 552306757 && strC.equals("locationSDK")) {
                int i3 = this.LIZJ;
                if (i3 != -3001 && i3 != -2101 && i3 != -2001 && i3 != -1001 && i3 != -1000) {
                    return AbnormalHandleAction.IGNORE;
                }
                return AbnormalHandleAction.ERROR;
            }
            int i4 = this.LIZJ;
            if (i4 != -3001 && i4 != -2001) {
                return AbnormalHandleAction.IGNORE;
            }
            return AbnormalHandleAction.ERROR;
        }
        if (certContext.getCert() instanceof HybridTokenCert) {
            if (strC.hashCode() == 552306757 && strC.equals("locationSDK")) {
                int i5 = this.LIZJ;
                if (i5 != -3001 && i5 != -2001 && i5 != -2102 && i5 != -2101 && i5 != -1001 && i5 != -1000) {
                    return AbnormalHandleAction.IGNORE;
                }
                return AbnormalHandleAction.ERROR;
            }
            int i6 = this.LIZJ;
            if (i6 != -3001 && i6 != -2001) {
                if (i6 != -1001) {
                    return AbnormalHandleAction.IGNORE;
                }
                return AbnormalHandleAction.WARNING;
            }
            return AbnormalHandleAction.ERROR;
        }
        if (strC.hashCode() == 552306757 && strC.equals("locationSDK")) {
            int i7 = this.LIZJ;
            if (i7 != -3001 && i7 != -2001 && i7 != -2102 && i7 != -2101 && i7 != -1001 && i7 != -1000) {
                return AbnormalHandleAction.IGNORE;
            }
            return AbnormalHandleAction.ERROR;
        }
        int i8 = this.LIZJ;
        if (i8 != -3001 && i8 != -2001) {
            return AbnormalHandleAction.IGNORE;
        }
        return AbnormalHandleAction.ERROR;
    }
}
