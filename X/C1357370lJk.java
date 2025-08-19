package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.tools.infosticker.repository.internal.main1.DefaultInfoStickerNewRepository;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.repository.internal.fetcher.EffectPlatformNewPanelFetcher;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357370lJk implements InterfaceC1357620lK9 {
    public final Context LIZ;
    public final Function0<C0GDR> LIZIZ;
    public final Function0<InterfaceC413950G4w> LIZJ;
    public Function0<? extends InterfaceC1358270lLC<InfoStickerEffect, C318960CVn>> LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0lFZ] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0lKj] */
    @Override // X.InterfaceC1357620lK9
    public final DefaultInfoStickerNewRepository create() {
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 1261);
        final String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "effect").getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        ?? r8 = new InterfaceC1357220lJV(absolutePath) { // from class: X.0lKj
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(absolutePath, "rootPath");
                this.LIZ = absolutePath;
            }

            @Override // X.InterfaceC1357220lJV
            public final boolean LIZIZ(InfoStickerEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return FileUtils.LIZJ(LIZ(effect));
            }

            @Override // X.InterfaceC1357220lJV
            public final String LIZ(InfoStickerEffect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Integer source = effect.getSource();
                if (source != null && source.intValue() == 1) {
                    return effect.getLoki_effect().getUnzipPath();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0G8E.LIZ(this.LIZ));
                sb.append(effect.getId());
                sb.append(".gif");
                return StringBuilderCache.release(sb);
            }
        };
        C1357570lK4 c1357570lK4 = new C1357570lK4(r8, aLambdaS860S0100000_29);
        Function0<? extends InterfaceC1358270lLC<InfoStickerEffect, C318960CVn>> function0 = this.LIZLLL;
        if (function0 != null) {
            c1357570lK4.addDownloadObserver(function0.invoke());
        }
        InterfaceC413950G4w interfaceC413950G4wInvoke = this.LIZJ.invoke();
        EffectPlatformNewPanelFetcher effectPlatformNewPanelFetcher = new EffectPlatformNewPanelFetcher(this.LIZIZ);
        C1357280lJb c1357280lJb = new C1357280lJb(r8, c1357570lK4);
        final Function0<C0GDR> function02 = this.LIZIZ;
        final boolean z = this.LJ;
        DefaultInfoStickerNewRepository defaultInfoStickerNewRepository = new DefaultInfoStickerNewRepository(interfaceC413950G4wInvoke, effectPlatformNewPanelFetcher, new InterfaceC1354250lEi<InfoStickerEffect>(z, function02) { // from class: X.0lFZ
            public final Function0<C0GDR> LIZ;
            public final int LIZIZ;
            public final boolean LIZJ;

            @Override // X.InterfaceC1354250lEi
            public final ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> LIZ(C1354750lFW listMeta) {
                Intrinsics.checkNotNullParameter(listMeta, "listMeta");
                Function0<C0GDR> function03 = this.LIZ;
                String str = listMeta.LIZJ;
                int i = this.LIZIZ;
                String str2 = listMeta.LIZLLL;
                if (str2 == null) {
                    str2 = "";
                }
                return new C1354790lFa(function03, str, i, new C1360800lPH(0, 0, "", true, str2), this.LIZJ);
            }

            {
                Intrinsics.checkNotNullParameter(function02, "effectPlatform");
                this.LIZ = function02;
                this.LIZIZ = 75;
                this.LIZJ = z;
            }
        }, c1357280lJb, c1357570lK4, r8);
        defaultInfoStickerNewRepository.LJI = new ALambdaS966S0100000_29(this, 93);
        return defaultInfoStickerNewRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1357370lJk(Context context, Function0<? extends C0GDR> effectPlatform, Function0<? extends InterfaceC413950G4w> listMetaFetcherProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(listMetaFetcherProvider, "listMetaFetcherProvider");
        this.LIZ = context;
        this.LIZIZ = effectPlatform;
        this.LIZJ = listMetaFetcherProvider;
        this.LJ = true;
    }
}
