package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.callback.ITemplateConsumer;
import com.monitor.cloudmessage.entity.ConsumerResult;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445300HRl extends AbstractC445230HRe implements C0HRP {
    public ITemplateConsumer LIZIZ;
    public File LIZJ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "custom";
    }

    @Override // X.C0HRP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList(1);
        File file = this.LIZJ;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        String str = c445400HRv.LIZ;
        if (this.LIZIZ == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("template");
        if (jSONObjectOptJSONObject == null) {
            AbstractC445230HRe.LJIIIIZZ("template字段异常", c445400HRv);
            return true;
        }
        jSONObject.put("cloud_command_id", c445400HRv.LIZJ);
        String strHandleTemplateMessage = this.LIZIZ.handleTemplateMessage(jSONObjectOptJSONObject);
        ConsumerResult consumerResult = this.LIZIZ.getConsumerResult();
        if (consumerResult.isSuccess()) {
            if (TextUtils.isEmpty(strHandleTemplateMessage)) {
                strHandleTemplateMessage = "{\"result\" : \"no one handle it.\"}";
            }
            CloudMessageManager.getInstance().getClass();
            Context context = CloudMessageManager.LJI;
            if (!TextUtils.isEmpty(strHandleTemplateMessage)) {
                String absolutePath = C0HRZ.LJ(context).getAbsolutePath();
                ?? th = StringBuilderCache.get();
                th.append(absolutePath);
                th.append(File.separator);
                th.append("template.txt");
                String strRelease = StringBuilderCache.release(th);
                try {
                    th = new File(absolutePath);
                    if (!th.exists()) {
                        th.mkdirs();
                    }
                    fileWriter = new FileWriter(strRelease);
                    try {
                        bufferedWriter = new BufferedWriter(fileWriter);
                        try {
                            try {
                                try {
                                    bufferedWriter.write(strHandleTemplateMessage);
                                    try {
                                        bufferedWriter.close();
                                        fileWriter.close();
                                    } catch (IOException e) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    this.LIZJ = new File(strRelease);
                                    C0HRM.LIZIZ(new C0HRO(jSONObject.optString("fileContentType", "template_file_type"), c445400HRv.LIZJ, this, consumerResult.getSpecificParams()));
                                    return true;
                                } catch (IOException e2) {
                                    e = e2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    if (bufferedWriter != null) {
                                        try {
                                            bufferedWriter.close();
                                        } catch (IOException e3) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                        }
                                    }
                                    if (fileWriter != null) {
                                        fileWriter.close();
                                    }
                                    AbstractC445230HRe.LJIIIIZZ("template文件生成异常", c445400HRv);
                                    return true;
                                }
                            } finally {
                                th = th;
                                if (fileWriter == null) {
                                    throw th;
                                }
                                fileWriter.close();
                                throw th;
                            }
                        } catch (IOException e4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        }
                    } catch (IOException e5) {
                        e = e5;
                        bufferedWriter = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter.close();
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                    fileWriter = null;
                    bufferedWriter = null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            AbstractC445230HRe.LJIIIIZZ("template文件生成异常", c445400HRv);
            return true;
        }
        AbstractC445230HRe.LJII(consumerResult.getErrMsg(), consumerResult.getSpecificParams(), c445400HRv);
        return true;
    }
}
