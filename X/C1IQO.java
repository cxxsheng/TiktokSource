package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ccit.SecureCredential.CoreComponent.SoftMethods;
import com.ccit.tiktok.CCITResultVo;
import com.ccit.tiktok.MKeyResultVo;
import com.ccit.tiktok.ResultCodeConstant;
import com.ccit.tiktok.SoResultBean;
import com.ccit.tiktok.SoResultConstant;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;

/* renamed from: X.1IQO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQO {
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public final SoftMethods LIZ = SoftMethods.getInstance();

    public static CCITResultVo LIZJ(Context context) {
        CCITResultVo cCITResultVo = new CCITResultVo();
        if (context == null) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.CONTEXT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
            return cCITResultVo;
        }
        cCITResultVo.setResultCode("0000");
        cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
        return cCITResultVo;
    }

    public static String LIZIZ(String str) {
        String[] strArrSplit = str.trim().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String strRelease = "";
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split("=");
            if (strArrSplit2.length == 2 && !strArrSplit2[1].equals("")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(strArrSplit[i]);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease.substring(0, strRelease.length() - 1).trim();
    }

    public final CCITResultVo LIZ(Context context, String str, String str2, String str3) {
        CCITResultVo cCITResultVo = new CCITResultVo();
        CCITResultVo cCITResultVoLIZJ = LIZJ(context);
        if (!cCITResultVoLIZJ.getResultCode().equals("0000")) {
            return cCITResultVoLIZJ;
        }
        if (C1908020zdt.LIZIZ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.APPNAME_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
            return cCITResultVo;
        }
        if (C1908020zdt.LIZIZ(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.USERID_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
            return cCITResultVo;
        }
        if (C1908020zdt.LIZIZ(str3)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.PIN_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
            return cCITResultVo;
        }
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent();
        String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(path);
        sb4.append("/ccituser");
        File file = new File(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(parent);
        sb5.append("/files");
        File file2 = new File(StringBuilderCache.release(sb5));
        try {
            if (!file2.exists() && !file2.mkdir()) {
                StringBuilder sb6 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.APPPATH_ERROR;
                sb6.append(resultCodeConstant4.getResultCode());
                sb6.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(resultCodeConstant4.getResultDesc());
                sb7.append("路径parentdir：");
                sb7.append(parent);
                sb7.append("绝对路径：");
                sb7.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb7));
                return cCITResultVo;
            }
            if (!file.exists() && !file.mkdirs()) {
                StringBuilder sb8 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.APPPATH_ERROR;
                sb8.append(resultCodeConstant5.getResultCode());
                sb8.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(resultCodeConstant5.getResultDesc());
                sb9.append("路径directory：");
                sb9.append(path);
                sb9.append("绝对路径：");
                sb9.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb9));
                return cCITResultVo;
            }
            this.LIZIZ = str;
            this.LIZJ = str2;
            String strSOFInitialize = this.LIZ.SOFInitialize(parent, parent.getBytes().length, str, str2, "5097EF32EF3F433B851E6535E722EFF5", "http://192.168.106.200:8041/mshield-box-inf", 1, "000000", str3);
            if (C1908020zdt.LIZIZ(strSOFInitialize)) {
                StringBuilder sb10 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.JSONRET_ERROR;
                sb10.append(resultCodeConstant6.getResultCode());
                sb10.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb10));
                cCITResultVo.setResultMsg(resultCodeConstant6.getResultDesc());
                return cCITResultVo;
            }
            if (C1908020zdt.LIZJ(strSOFInitialize)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFInitialize));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb11.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb11));
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                sb12.append("路径：---");
                sb12.append(path);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb12));
                return cCITResultVo;
            }
            if (!strSOFInitialize.matches("\\{.*\\}")) {
                StringBuilder sb13 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant7 = ResultCodeConstant.JSONRET_ERROR;
                sb13.append(resultCodeConstant7.getResultCode());
                sb13.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb13));
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(resultCodeConstant7.getResultDesc());
                sb14.append("json:");
                sb14.append(strSOFInitialize);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb14));
                return cCITResultVo;
            }
            SoResultBean soResultBean = (SoResultBean) GsonProtectorUtils.fromJson(new Gson(), strSOFInitialize, SoResultBean.class);
            if (soResultBean == null) {
                StringBuilder sb15 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant8 = ResultCodeConstant.JSONRET_ERROR;
                sb15.append(resultCodeConstant8.getResultCode());
                sb15.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb15));
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(resultCodeConstant8.getResultDesc());
                sb16.append("json:");
                sb16.append(strSOFInitialize);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb16));
                return cCITResultVo;
            }
            String ret = soResultBean.getRet();
            if (!C1908020zdt.LIZIZ(ret) && C1908020zdt.LIZJ(ret)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo2 = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(ret));
                if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 0) {
                    cCITResultVo.setResultCode("0000");
                    cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                    return cCITResultVo;
                }
                if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 12060) {
                    StringBuilder sb17 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant9 = ResultCodeConstant.USERIDFILE_ERROR;
                    sb17.append(resultCodeConstant9.getResultCode());
                    sb17.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb17));
                    cCITResultVo.setResultMsg(resultCodeConstant9.getResultDesc());
                    return cCITResultVo;
                }
                if (mKeyResultVoTransferSOFResultVo2.getResultCode() != 13031 && mKeyResultVoTransferSOFResultVo2.getResultCode() != 12136) {
                    if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 12614) {
                        StringBuilder sb18 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant10 = ResultCodeConstant.Q1IDFILE_ERROR;
                        sb18.append(resultCodeConstant10.getResultCode());
                        sb18.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb18));
                        cCITResultVo.setResultMsg(resultCodeConstant10.getResultDesc());
                        return cCITResultVo;
                    }
                    this.LIZIZ = "";
                    this.LIZJ = "";
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append(mKeyResultVoTransferSOFResultVo2.getResultCode());
                    sb19.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb19));
                    StringBuilder sb20 = StringBuilderCache.get();
                    sb20.append(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                    sb20.append("路径：回参");
                    sb20.append(soResultBean.getPath());
                    sb20.append("--");
                    sb20.append(path);
                    sb20.append("绝对路径：");
                    sb20.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb20));
                    return cCITResultVo;
                }
                StringBuilder sb21 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant11 = ResultCodeConstant.CERTFILE_ERROR;
                sb21.append(resultCodeConstant11.getResultCode());
                sb21.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb21));
                cCITResultVo.setResultMsg(resultCodeConstant11.getResultDesc());
                return cCITResultVo;
            }
            StringBuilder sb22 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant12 = ResultCodeConstant.JSONRET_ERROR;
            sb22.append(resultCodeConstant12.getResultCode());
            sb22.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb22));
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append(resultCodeConstant12.getResultDesc());
            sb23.append("json:");
            sb23.append(strSOFInitialize);
            cCITResultVo.setResultMsg(StringBuilderCache.release(sb23));
            return cCITResultVo;
        } catch (Exception e) {
            StringBuilder sb24 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant13 = ResultCodeConstant.APPPATH_ERROR;
            sb24.append(resultCodeConstant13.getResultCode());
            sb24.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb24));
            StringBuilder sb25 = StringBuilderCache.get();
            sb25.append(resultCodeConstant13.getResultDesc());
            sb25.append("路径:");
            sb25.append(path);
            sb25.append("绝对路径：");
            sb25.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
            sb25.append("异常：");
            sb25.append(e.getMessage());
            cCITResultVo.setResultMsg(StringBuilderCache.release(sb25));
            return cCITResultVo;
        }
    }
}
