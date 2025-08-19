package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.Step;

/* renamed from: X.0V3W, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0V3W {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Step.values().length];
        try {
            iArr[Step.THIRD_PARTY_LOGIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.ONE_KEY_FORCE_BIND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_FORCE_BIND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_UNRELIABLE_DEVICE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.UPSMS_LOGIN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_INPUT_PHONE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_INPUT_CODES.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_PHONE_PASSWORD.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_THIRD_PARTY.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.UNUSABLE_CHECK.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.ONE_KEY_THIRD_LOGIN_FORCE_BIND.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.TWICE_ACCOUNT_CONFIRM.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.EMAIL_SMS_LOGIN.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.EMAIL_PASSWORD_LOGIN.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.ONE_KEY_EMAIL_FORCE_BIND.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_SMS_EMAIL_FORCE_BIND.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.SET_PASSWORD.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.EMAIL_SET_PASSWORD.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.HOTSOON_BIND_PHONE.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.LARK_AUTH_CODE_LOGIN.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.CHOOSE_MULTI_ACCOUNT.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.VERIFY_CURRENT_MOBILE_CODES.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.CREATE_SUB_ACCOUNT.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.QR_SMS_GUIDE_LOGIN.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.INTEGRATED_LOGIN.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.TRUSTED_ENV_LOGIN.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_SMS_LOGIN.ordinal()] = 28;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_SMS_INPUT_SMS.ordinal()] = 29;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.EMAIL_SMS_INPUT_CODE.ordinal()] = 30;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.PHONE_PASSWORD_LOGIN.ordinal()] = 31;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.ONE_KEY_LOGIN.ordinal()] = 32;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.FIND_PASSWORD.ordinal()] = 33;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.EMAIL_FIND_PASSWORD.ordinal()] = 34;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.SAFE_MOBILE_VERIFY.ordinal()] = 35;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.SAFE_MOBILE_BIND.ordinal()] = 36;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.RESET_EMPLOYEE_ACCOUNT_PASSWORD.ordinal()] = 37;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.CHOOSE_RESET_PASSWORD_ACCOUNT.ordinal()] = 38;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.RESET_PASSWORD_BY_TICKET.ordinal()] = 39;
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Step.QR_CODE_LOGIN.ordinal()] = 40;
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.s.a.u.aw.ac.bu.log4.BaseLoginFlowFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
