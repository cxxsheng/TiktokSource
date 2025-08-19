package X;

import com.GlobalProxyLancet;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import com.ss.android.ugc.aweme.lancet.FrescoThreadLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.util.concurrent.Executor;

/* renamed from: X.0z9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889440z9v implements ExecutorSupplier {
    public final Executor LIZIZ;
    public final Executor LIZJ;
    public final Executor LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2, new PriorityThreadFactory(10, "FrescoIoBoundExecutor", true));
    public final Executor LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new PriorityThreadFactory(10, "FrescoLightWeightBackgroundExecutor", true));

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public Executor forBackgroundTasks() {
        return com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forBackgroundTasks(this);
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public Executor forDecode() {
        return com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forDecode(this);
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public Executor forLightweightBackgroundTasks() {
        return com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLightweightBackgroundTasks(this);
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public Executor forLocalStorageRead() {
        return com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLocalStorageRead(this);
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public Executor forLocalStorageWrite() {
        return com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLocalStorageWrite(this);
    }

    public Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier__forBackgroundTasks$___twin___() {
        return this.LIZJ;
    }

    public Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier__forDecode$___twin___() {
        return this.LIZIZ;
    }

    public Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLightweightBackgroundTasks$___twin___() {
        return this.LIZLLL;
    }

    public Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageRead$___twin___() {
        return this.LIZ;
    }

    public Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageWrite$___twin___() {
        return this.LIZ;
    }

    public static Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forBackgroundTasks(C1889440z9v c1889440z9v) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forBackgroundTasks$___twin___();
        }
        if (FrescoThreadLancet.sIsOptThreadPool.booleanValue()) {
            return FrescoThreadLancet.sFrescoExecutorService;
        }
        return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forBackgroundTasks$___twin___();
    }

    public static Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forDecode(C1889440z9v c1889440z9v) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forDecode$___twin___();
        }
        if (FrescoThreadLancet.sIsOptThreadPool.booleanValue()) {
            return FrescoThreadLancet.sFrescoExecutorService;
        }
        return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forDecode$___twin___();
    }

    public static Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLightweightBackgroundTasks(C1889440z9v c1889440z9v) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLightweightBackgroundTasks$___twin___();
        }
        if (FrescoThreadLancet.sIsOptThreadPool.booleanValue()) {
            return FrescoThreadLancet.sFrescoExecutorService;
        }
        return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLightweightBackgroundTasks$___twin___();
    }

    public static Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLocalStorageRead(C1889440z9v c1889440z9v) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageRead$___twin___();
        }
        if (FrescoThreadLancet.sIsOptThreadPool.booleanValue()) {
            return FrescoThreadLancet.sFrescoExecutorService;
        }
        return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageRead$___twin___();
    }

    public static Executor com_facebook_imagepipeline_core_DefaultExecutorSupplier_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_forLocalStorageWrite(C1889440z9v c1889440z9v) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageWrite$___twin___();
        }
        if (FrescoThreadLancet.sIsOptThreadPool.booleanValue()) {
            return FrescoThreadLancet.sFrescoExecutorService;
        }
        return c1889440z9v.com_facebook_imagepipeline_core_DefaultExecutorSupplier__forLocalStorageWrite$___twin___();
    }

    public C1889440z9v(int i) {
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i, new PriorityThreadFactory(10, "FrescoDecodeExecutor", true));
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i, new PriorityThreadFactory(10, "FrescoBackgroundExecutor", true));
    }
}
