package X;

import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357570lK4 extends AbstractCukaieDownloader<InfoStickerEffect, String, C318960CVn> implements InterfaceC1357340lJh {
    public final InterfaceC1357220lJV LJII;
    public final Function0<InterfaceC1357530lK0> LJIIIIZZ;

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final String LJII(InfoStickerEffect infoStickerEffect) {
        InfoStickerEffect key = infoStickerEffect;
        Intrinsics.checkNotNullParameter(key, "key");
        return key.getId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357570lK4(C1357980lKj fileService, Function0 downloaderSupplier) {
        super(3);
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(downloaderSupplier, "downloaderSupplier");
        this.LJII = fileService;
        this.LJIIIIZZ = downloaderSupplier;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final void LJ(Object obj, final C1358060lKr callback) {
        InfoStickerEffect key = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLIZ = this.LJII.LIZ(key);
        if (this.LJII.LIZIZ(key)) {
            callback.LIZLLL(key, strLIZ);
        } else {
            this.LJIIIIZZ.invoke().LIZIZ(key, new InterfaceC1357730lKK<InfoStickerEffect, String, C318960CVn>() { // from class: X.0lKJ
                @Override // X.InterfaceC1357730lKK
                public final void LIZ(int i, Object key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    callback.LIZ(i, key2);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZLLL(InfoStickerEffect key2, String str) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    InterfaceC1357730lKK<InfoStickerEffect, String, C318960CVn> interfaceC1357730lKK = callback;
                    if (str == null) {
                        str = strLIZ;
                    }
                    interfaceC1357730lKK.LIZLLL(key2, str);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZIZ(InfoStickerEffect key2, String str, C318960CVn info, long j) {
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(info, "info");
                    InterfaceC1357730lKK<InfoStickerEffect, String, C318960CVn> interfaceC1357730lKK = callback;
                    if (str2 == null) {
                        str2 = strLIZ;
                    }
                    interfaceC1357730lKK.LIZIZ(key2, str2, info, j);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZJ(InfoStickerEffect key2, Exception exc, C318960CVn info, long j) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(info, "info");
                    callback.LIZJ(key2, exc, info, j);
                }
            });
        }
    }
}
