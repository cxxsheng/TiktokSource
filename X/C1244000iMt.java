package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.core.abnormal.AbnormalHandleAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244000iMt implements CertChecker {
    public final String LIZ = "ConditionChecker";

    @Override // com.bytedance.bpea.basics.CertChecker
    public final String name() {
        return "ConditionChecker";
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public final CheckResult check(CertContext certContext) throws BPEAException, JSONException {
        C409660Fv7<List<InterfaceC1244050iMy>> c409660Fv7LIZ;
        Cert cert = certContext.getCert();
        if (cert != null) {
            String strCertToken = cert.certToken();
            boolean z = true;
            if (strCertToken != null && strCertToken.length() != 0) {
                CheckResult checkResult = new CheckResult(0, "");
                if (cert != null) {
                    long jNanoTime = System.nanoTime();
                    String strAuthKey = cert.authKey();
                    if (strAuthKey != null && strAuthKey.length() != 0) {
                        c409660Fv7LIZ = C1242400iKJ.LIZLLL.LIZ(cert);
                    } else {
                        c409660Fv7LIZ = C1242400iKJ.LJ.LIZ(cert);
                    }
                    C1244030iMw.LIZIZ(checkResult, "parseConditionCostTime", Long.valueOf(System.nanoTime() - jNanoTime));
                    int i = c409660Fv7LIZ.LIZ;
                    if (i < 0) {
                        checkResult.setCode(i);
                        String str = c409660Fv7LIZ.LIZIZ;
                        if (str == null) {
                            str = "limit parse failed";
                        }
                        checkResult.setMsg(str);
                        if (c409660Fv7LIZ.LIZ != -2101) {
                            z = false;
                        }
                        checkResult.setNeedAbnormalHandler(z);
                        return checkResult;
                    }
                    List<InterfaceC1244050iMy> list = c409660Fv7LIZ.LIZJ;
                    if (list != null && !list.isEmpty()) {
                        for (InterfaceC1244050iMy interfaceC1244050iMy : list) {
                            if (C1244220iNF.LIZ) {
                                BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
                                String str2 = this.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("start check condition:");
                                sb.append(interfaceC1244050iMy);
                                bPEALogUtil.d(str2, StringBuilderCache.release(sb));
                            }
                            try {
                                CheckResult checkResultLIZ = interfaceC1244050iMy.LIZ(certContext);
                                if (C1244220iNF.LIZ) {
                                    BPEALogUtil bPEALogUtil2 = BPEALogUtil.INSTANCE;
                                    String str3 = this.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("check condition result:");
                                    sb2.append(checkResultLIZ);
                                    bPEALogUtil2.d(str3, StringBuilderCache.release(sb2));
                                }
                                JSONObject jSONObjectLIZJ = C1244030iMw.LIZJ(checkResultLIZ);
                                if (jSONObjectLIZJ != null) {
                                    C1244030iMw.LIZ(checkResult, jSONObjectLIZJ);
                                }
                            } catch (BPEAException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bp.che.condition.ConditionChecker", "ch", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                                if (e.getErrorCode() == -2001) {
                                    AbnormalHandleAction abnormalHandleActionLIZIZ = C1244020iMv.LIZIZ(certContext, "ConditionChecker", e.getErrorCode());
                                    if (abnormalHandleActionLIZIZ != null) {
                                        int i2 = C1244400iNX.LIZ[abnormalHandleActionLIZIZ.ordinal()];
                                        if (i2 != 1) {
                                            if (i2 == 2) {
                                                throw e;
                                            }
                                        } else {
                                            checkResult.setCode(0);
                                            checkResult.setMsg("Ignore entryToken verify fail");
                                        }
                                    }
                                    checkResult.setCode(e.getErrorCode());
                                    checkResult.setMsg(e.getErrorMsg());
                                    checkResult.setNeedAbnormalHandler(false);
                                } else {
                                    throw e;
                                }
                            }
                        }
                    } else if (C1244220iNF.LIZ) {
                        BPEALogUtil.INSTANCE.d(this.LIZ, "conditions is empty");
                    }
                }
                JSONObject jSONObjectLIZJ2 = C1244030iMw.LIZJ(checkResult);
                if (jSONObjectLIZJ2 != null) {
                    certContext.addExtraInfo("certConfig", jSONObjectLIZJ2);
                }
                return checkResult;
            }
        }
        if (C1244220iNF.LIZ) {
            BPEALogUtil.INSTANCE.d(this.LIZ, "certToken is empty,skip condition check");
        }
        return new CheckResult(-2002, "cert is empty");
    }
}
