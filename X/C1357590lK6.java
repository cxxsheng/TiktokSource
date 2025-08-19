package X;

import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357590lK6 extends AbstractCukaieDownloader<ProviderEffect, String, Unit> implements InterfaceC1357320lJf {
    public final InterfaceC1357240lJX LJII;
    public final Function0<InterfaceC1357550lK2> LJIIIIZZ;

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final String LJII(ProviderEffect providerEffect) {
        ProviderEffect key = providerEffect;
        Intrinsics.checkNotNullParameter(key, "key");
        String id = key.getId();
        if (id == null) {
            return "";
        }
        return id;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357590lK6(C1357990lKk filterService, Function0 downloaderSupplier) {
        super(3);
        Intrinsics.checkNotNullParameter(filterService, "filterService");
        Intrinsics.checkNotNullParameter(downloaderSupplier, "downloaderSupplier");
        this.LJII = filterService;
        this.LJIIIIZZ = downloaderSupplier;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final void LJ(Object obj, final C1358060lKr callback) {
        ProviderEffect key = (ProviderEffect) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLIZ = this.LJII.LIZ(key);
        if (this.LJII.LIZIZ(key)) {
            callback.LIZLLL(key, strLIZ);
        } else {
            this.LJIIIIZZ.invoke().LIZIZ(key, new InterfaceC1357730lKK<ProviderEffect, String, Unit>() { // from class: X.0lKL
                @Override // X.InterfaceC1357730lKK
                public final void LIZ(int i, Object key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    callback.LIZ(i, key2);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZLLL(ProviderEffect key2, String str) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    InterfaceC1357730lKK<ProviderEffect, String, Unit> interfaceC1357730lKK = callback;
                    if (str == null) {
                        str = strLIZ;
                    }
                    interfaceC1357730lKK.LIZLLL(key2, str);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZIZ(ProviderEffect key2, String str, Unit info, long j) {
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(info, "info");
                    InterfaceC1357730lKK<ProviderEffect, String, Unit> interfaceC1357730lKK = callback;
                    if (str2 == null) {
                        str2 = strLIZ;
                    }
                    interfaceC1357730lKK.LIZIZ(key2, str2, info, j);
                }

                @Override // X.InterfaceC1357730lKK
                public final void LIZJ(ProviderEffect key2, Exception exc, Unit info, long j) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(info, "info");
                    callback.LIZJ(key2, exc, info, j);
                }
            });
        }
    }
}
