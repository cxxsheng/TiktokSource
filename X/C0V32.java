package X;

import Y.ACallableS1S1110000_19;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V32, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V32 {
    public static C0V34 LIZ;
    public static Function1<? super C0V52, Unit> LIZIZ;
    public static AbstractC794300Uz3<?> LIZJ;

    public static BaseAccountFlowFragment LIZIZ() {
        AbstractC794300Uz3<?> abstractC794300Uz3 = LIZJ;
        if (abstractC794300Uz3 != null) {
            return abstractC794300Uz3.LIZ;
        }
        return null;
    }

    public static void LIZLLL(BaseAccountFlowFragment baseAccountFlowFragment) {
        Bundle arguments;
        if (baseAccountFlowFragment != null && (arguments = baseAccountFlowFragment.getArguments()) != null && arguments.getBoolean("is_from_business_active", false)) {
            return;
        }
        Context contextLIZIZ = C800090VKa.LIZIZ();
        if (contextLIZIZ == null) {
            contextLIZIZ = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (contextLIZIZ instanceof ChooseAccountActivity) {
            ChooseAccountActivity chooseAccountActivity = (ChooseAccountActivity) contextLIZIZ;
            if (!chooseAccountActivity.isFinishing()) {
                chooseAccountActivity.finish();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        r1 = X.C0V32.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        r1.LIZIZ = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        bolts.Task.call(new Y.ACallableS406S0100000_19(r6, 5), bolts.Task.UI_THREAD_EXECUTOR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r1 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final int r5, final android.content.Context r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity
            if (r0 != 0) goto L1e
            android.app.Activity[] r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            java.lang.String r0 = "getActivityStack(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            int r3 = r4.length
            r2 = 0
        L14:
            if (r2 >= r3) goto L2c
            r1 = r4[r2]
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity
            if (r0 == 0) goto L29
            if (r1 == 0) goto L2c
        L1e:
            X.0V31 r1 = new X.0V31
            r1.<init>()
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r1, r0)
            return
        L29:
            int r2 = r2 + 1
            goto L14
        L2c:
            X.0Uz3<?> r1 = X.C0V32.LIZJ
            if (r1 == 0) goto L33
            r0 = 1
            r1.LIZIZ = r0
        L33:
            Y.ACallableS406S0100000_19 r1 = new Y.ACallableS406S0100000_19
            r0 = 5
            r1.<init>(r6, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V32.LIZ(int, android.content.Context):void");
    }

    public static void LJ(String url, String str, Map map) {
        String strOptString;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(url, "url");
        if (str == null || LIZ != null) {
            return;
        }
        try {
            jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.cho12", "trtsalogp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("sms_code_key");
            if (strOptString == null) {
                strOptString = "";
            }
        } else {
            strOptString = "";
        }
        StringBuilder sb = new StringBuilder("try to save params url = ");
        sb.append(url);
        sb.append(" ticket is null? ");
        if (strOptString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AccountLog.LIZJ("SubAccountRequestHandler", sb.toString());
        LIZ = new C0V34(url, str, strOptString, map);
    }

    @JvmStatic
    public static final boolean LIZJ(int i, String url, String response, boolean z) {
        boolean z2;
        Activity activity;
        ChooseAccountActivity chooseAccountActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(response, "response");
        boolean z3 = C800090VKa.LIZIZ() instanceof ChooseAccountActivity;
        C0V34 c0v34 = LIZ;
        if (c0v34 != null && !TextUtils.isEmpty(c0v34.LIZIZ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current activity is choose account? = ");
        sb.append(z3);
        sb.append(", response is not empty = ");
        sb.append(z2);
        AccountLog.LIZJ("SubAccountRequestHandler", StringBuilderCache.release(sb));
        if (z2 || z3) {
            Activity activityLIZIZ = C800090VKa.LIZIZ();
            C0V34 c0v342 = LIZ;
            if (c0v342 != null) {
                Intrinsics.checkNotNull(c0v342);
                if (Intrinsics.areEqual(Uri.parse(c0v342.LIZ).getPath(), Uri.parse(url).getPath())) {
                    if (activityLIZIZ instanceof ChooseAccountActivity) {
                        chooseAccountActivity = (ChooseAccountActivity) activityLIZIZ;
                    } else {
                        Activity[] activityStack = ActivityStack.getActivityStack();
                        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                        int length = activityStack.length;
                        int i2 = 0;
                        while (true) {
                            activity = null;
                            if (i2 >= length) {
                                break;
                            }
                            activity = activityStack[i2];
                            if (activity instanceof ChooseAccountActivity) {
                                break;
                            }
                            i2++;
                        }
                        if (activity instanceof ChooseAccountActivity) {
                            chooseAccountActivity = (ChooseAccountActivity) activity;
                        } else {
                            return true;
                        }
                    }
                    if (chooseAccountActivity != null) {
                        if (i == 0) {
                            chooseAccountActivity.finish();
                        } else {
                            Task.call(new ACallableS1S1110000_19(chooseAccountActivity, response, z, 0), Task.UI_THREAD_EXECUTOR);
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
