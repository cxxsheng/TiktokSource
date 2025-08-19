package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357380lJl implements InterfaceC1357450lJs {
    public final Context LIZ;
    public final Function0<C0GDR> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<String> LIZLLL;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0GDo] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0lKk] */
    @Override // X.InterfaceC1357450lJs
    public final C1357260lJZ create() {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "effect").getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        ?? r6 = new InterfaceC1357240lJX(absolutePath) { // from class: X.0lKk
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(absolutePath, "rootPath");
                this.LIZ = absolutePath;
            }

            @Override // X.InterfaceC1357240lJX
            public final boolean LIZIZ(ProviderEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return FileUtils.LIZJ(LIZ(effect));
            }

            @Override // X.InterfaceC1357240lJX
            public final String LIZ(ProviderEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0G8E.LIZ(this.LIZ));
                sb.append(effect.getId());
                sb.append(".gif");
                return StringBuilderCache.release(sb);
            }
        };
        C1357590lK6 c1357590lK6 = new C1357590lK6(r6, new ALambdaS860S0100000_29(this, 1262));
        return new C1357260lJZ(new InterfaceC416220GDp(this.LIZIZ, this.LIZJ, this.LIZLLL) { // from class: X.0GDo
            public final Function0<C0GDR> LIZ;
            public final Function0<String> LIZIZ;
            public final Function0<String> LIZJ;
            public final int LIZLLL;
            public final int LJ;

            @Override // X.InterfaceC416220GDp
            public final C416170GDk LIZ() {
                return new C416170GDk(this.LIZ, this.LIZIZ.invoke(), this.LIZJ.invoke(), this.LIZLLL);
            }

            @Override // X.InterfaceC416220GDp
            public final C416140GDh search(String query) {
                Intrinsics.checkNotNullParameter(query, "query");
                return new C416140GDh(this.LIZ, this.LIZIZ.invoke(), this.LIZJ.invoke(), query, this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                Intrinsics.checkNotNullParameter(providerNameSupplier, "providerNameSupplier");
                Intrinsics.checkNotNullParameter(providerSourceSupplier, "providerSourceSupplier");
                this.LIZ = effectPlatform;
                this.LIZIZ = providerNameSupplier;
                this.LIZJ = providerSourceSupplier;
                this.LIZLLL = 30;
                this.LJ = 30;
            }
        }, new C1357300lJd(c1357590lK6, r6), c1357590lK6, r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1357380lJl(Context context, Function0<? extends C0GDR> effectPlatform, Function0<String> providerNameSupplier, Function0<String> providerSourceSupplier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(providerNameSupplier, "providerNameSupplier");
        Intrinsics.checkNotNullParameter(providerSourceSupplier, "providerSourceSupplier");
        this.LIZ = context;
        this.LIZIZ = effectPlatform;
        this.LIZJ = providerNameSupplier;
        this.LIZLLL = providerSourceSupplier;
    }
}
