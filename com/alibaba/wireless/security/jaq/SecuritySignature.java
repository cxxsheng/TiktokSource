package com.alibaba.wireless.security.jaq;

import android.content.Context;
import com.GlobalProxyLancet;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import java.util.HashMap;

/* loaded from: classes41.dex */
public class SecuritySignature {
    public Context a;

    public SecuritySignature(Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
    }

    public String atlasSign(String str, String str2) throws SecException, JAQException {
        HashMap map = new HashMap();
        map.put("INPUT", str);
        map.put("ATLAS", "a");
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = str2;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 5;
        try {
            if (SecurityGuardManager.getInstance(this.a).getAtlasEncryptComp() != null) {
                return SecurityGuardManager.getInstance(this.a).getSecureSignatureComp().signRequest(securityGuardParamContext, "0335");
            }
            throw new SecException(1098);
        } catch (SecException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new JAQException(e.getErrorCode());
        }
    }

    public String sign(String str, String str2) throws JAQException {
        HashMap map = new HashMap();
        map.put("INPUT", str);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = str2;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 3;
        try {
            return SecurityGuardManager.getInstance(this.a).getSecureSignatureComp().signRequest(securityGuardParamContext, "0335");
        } catch (SecException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new JAQException(e.getErrorCode());
        }
    }

    public String signWithSimulator(String str, String str2) throws JAQException {
        HashMap map = new HashMap();
        map.put("INPUT", str);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = str2;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 6;
        try {
            return SecurityGuardManager.getInstance(this.a).getSecureSignatureComp().signRequest(securityGuardParamContext, "0335");
        } catch (SecException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new JAQException(e.getErrorCode());
        }
    }
}
