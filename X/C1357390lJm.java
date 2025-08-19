package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357390lJm implements InterfaceC1357470lJu {
    public final Context LIZ;
    public final Function0<C0GDR> LIZIZ;
    public final Function0<String> LIZJ;

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0GDm] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0lKl] */
    @Override // X.InterfaceC1357470lJu
    public final C1357270lJa create() {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "effect").getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        ?? r5 = new InterfaceC1357250lJY(absolutePath) { // from class: X.0lKl
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(absolutePath, "rootPath");
                this.LIZ = absolutePath;
            }

            @Override // X.InterfaceC1357250lJY
            public final boolean LIZIZ(InfoStickerEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return FileUtils.LIZJ(LIZ(effect));
            }

            @Override // X.InterfaceC1357250lJY
            public final String LIZ(InfoStickerEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0G8E.LIZ(this.LIZ));
                sb.append(effect.getId());
                sb.append(".gif");
                return StringBuilderCache.release(sb);
            }
        };
        C1357580lK5 c1357580lK5 = new C1357580lK5(r5, new ALambdaS860S0100000_29(this, 1263));
        return new C1357270lJa(new InterfaceC416200GDn(this.LIZIZ, this.LIZJ) { // from class: X.0GDm
            public final Function0<C0GDR> LIZ;
            public final Function0<String> LIZIZ;
            public final int LIZJ;
            public final int LIZLLL;

            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                Intrinsics.checkNotNullParameter(searchNameSupplier, "searchNameSupplier");
                this.LIZ = effectPlatform;
                this.LIZIZ = searchNameSupplier;
                this.LIZJ = 30;
                this.LIZLLL = 30;
            }

            @Override // X.InterfaceC416200GDn
            public final C416160GDj LIZ(String creationId, String imageUri, String query) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                Intrinsics.checkNotNullParameter(query, "query");
                return new C416160GDj(this.LIZ, creationId, imageUri, query, this.LIZLLL);
            }

            @Override // X.InterfaceC416200GDn
            public final C416180GDl LIZIZ(int i, String creationId, String imageUri) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                return new C416180GDl(this.LIZ, i, creationId, imageUri, this.LIZJ);
            }
        }, new C1357310lJe(r5, c1357580lK5), c1357580lK5, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1357390lJm(Context context, Function0<? extends C0GDR> effectPlatform, Function0<String> searchNameSupplier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(searchNameSupplier, "searchNameSupplier");
        this.LIZ = context;
        this.LIZIZ = effectPlatform;
        this.LIZJ = searchNameSupplier;
    }
}
