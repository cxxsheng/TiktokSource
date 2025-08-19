package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.ProcessableData;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528520pln extends ForestPostProcessor<TemplateBundle> {
    public final String LIZ;

    @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
    public final ProcessedData<TemplateBundle> onProcess(ProcessableData data) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = "TemplateBundleProcessor";
        if (data.LIZJ) {
            InputStream inputStream = (InputStream) data.LJII.getValue();
            Throwable th = null;
            try {
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.getClass();
                LogUtils.LJFF("TemplateBundleProcessor", "TemplateBundleProcessor onProcess", false, null, "", null);
                byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                int length = (bytes.length * 3) / 2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("size: ");
                sb.append(length);
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                str = "TemplateBundleProcessor";
                LogUtils.LJFF(str, strRelease, false, null, "", null);
                TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bytes);
                String str2 = this.LIZ;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    logUtils.getClass();
                    str = str;
                    LogUtils.LJFF(str, "====preCodeCache======", false, null, "", null);
                    templateBundleFromTemplate.postJsCacheGenerationTask(this.LIZ, false);
                } else {
                    String str3 = data.LIZIZ;
                    if (str3 != null && str3.length() != 0) {
                        logUtils.getClass();
                        str = str;
                        LogUtils.LJFF(str, "====preCodeCache======", false, null, "", null);
                        templateBundleFromTemplate.postJsCacheGenerationTask(data.LIZIZ, false);
                    }
                }
                Intrinsics.checkNotNullExpressionValue(templateBundleFromTemplate, "fromTemplate(templateArr…  }\n                    }");
                ProcessedData<TemplateBundle> processedData = new ProcessedData<>(length, templateBundleFromTemplate);
                CloseableKt.closeFinally(inputStream, null);
                return processedData;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.bul.for2.tem5", "opr", "java/lang/Throwable", ProfileManager.VERSION);
                    LogUtils.INSTANCE.getClass();
                    LogUtils.LIZJ(str, "error occurs when read data", th2, true, null, "", null);
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        CatcherTrace.reportThrowable(th3, "c.b.ie.bul.for2.tem5", "opr", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th3;
                            CloseableKt.closeFinally(inputStream, th);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            }
        } else {
            LogUtils.INSTANCE.getClass();
            LogUtils.LJFF("TemplateBundleProcessor", "Only preload request can be processed", false, null, "", null);
            throw new Throwable("Only preload request can be processed");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1528520pln(String str, int i) {
        boolean z;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        super(z);
        this.LIZ = str;
    }
}
