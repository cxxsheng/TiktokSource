package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0jda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292790jda<T> implements Converter<TypedInput, T> {
    public static volatile ExecutorService LJI;
    public static final Gson LJII = GsonProvider.CC.get().getGson();
    public static final ThreadLocal<Boolean> LJIIIIZZ;
    public final Type LIZ;
    public final Annotation[] LIZIZ;
    public final Retrofit LIZJ;
    public final List<Converter.Factory> LIZLLL;
    public final Converter.Factory LJ;
    public volatile Converter<TypedInput, T> LJFF;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.experiment.GsonReflectExperiment");
            Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE");
            field.setAccessible(true);
            Object obj = field.get(null);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sForcePreloadCalls");
            declaredField.setAccessible(true);
            LJIIIIZZ = (ThreadLocal) declaredField.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.asy.asy11", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.retrofit2.Converter
    public final Object convert(TypedInput typedInput) {
        if (this.LJFF == null) {
            synchronized (this) {
                if (this.LJFF == null) {
                    this.LJFF = LIZ(this.LJ, this.LIZ, this.LIZIZ);
                }
            }
        }
        return this.LJFF.convert(typedInput);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> com.bytedance.retrofit2.Converter<com.bytedance.retrofit2.mime.TypedInput, T> LIZ(com.bytedance.retrofit2.Converter.Factory r7, java.lang.reflect.Type r8, java.lang.annotation.Annotation[] r9) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1292790jda.LIZ(com.bytedance.retrofit2.Converter$Factory, java.lang.reflect.Type, java.lang.annotation.Annotation[]):com.bytedance.retrofit2.Converter");
    }

    public C1292790jda(Type type, Annotation[] annotationArr, Retrofit retrofit, List<Converter.Factory> list, Converter.Factory factory) {
        this.LIZ = type;
        this.LIZIZ = annotationArr;
        this.LIZJ = retrofit;
        this.LIZLLL = list;
        this.LJ = factory;
        if (LJI == null) {
            synchronized (C1292790jda.class) {
                if (LJI == null) {
                    LJI = ThreadPoolHelper.getIOExecutor();
                }
            }
        }
        LJI.submit(new ARunnableS363S0100000_27(this, 87));
    }
}
