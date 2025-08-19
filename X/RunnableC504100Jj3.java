package X;

import X.C1848800y6N;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC504100Jj3 implements Runnable {
    public CallbackRunnable _d_p;
    public final Serializable a;
    public final long b;
    public Function1<? super String, Unit> c;
    public final /* synthetic */ EncryptCommonMediaFileUploader d;

    @Override // java.lang.Runnable
    public final void run() {
        EncryptCommonMediaFileUploader encryptCommonMediaFileUploader = this.d;
        final long j = this.b;
        Serializable compileData = this.a;
        final Function1<? super String, Unit> function1 = this.c;
        encryptCommonMediaFileUploader.getClass();
        Intrinsics.checkNotNullParameter(compileData, "compileData");
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "ch.kb doCompile start", null);
        PlatformAbility.LIZIZ.getCamera().infiniCompile(compileData, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader$doCompile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                Pair pair;
                String str2 = str;
                IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ch.kb infiniCompile end ");
                sb.append(str2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (str2 != null && str2.length() != 0) {
                    pair = new Pair(Boolean.TRUE, 0);
                } else {
                    pair = new Pair(Boolean.FALSE, -2);
                }
                C1848800y6N.LJJLIIIJJI(((Number) pair.getSecond()).intValue(), System.currentTimeMillis() - j, ((Boolean) pair.getFirst()).booleanValue());
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(str2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public RunnableC504100Jj3(EncryptCommonMediaFileUploader encryptCommonMediaFileUploader, Serializable compileData, long j) {
        Intrinsics.checkNotNullParameter(compileData, "compileData");
        this.d = encryptCommonMediaFileUploader;
        this.a = compileData;
        this.b = j;
    }
}
