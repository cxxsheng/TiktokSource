package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357600lK7 extends AbstractCukaieDownloader<Effect, Effect, C318960CVn> implements InterfaceC1357350lJi {
    public final InterfaceC1357230lJW LJII;
    public final Function0<InterfaceC1357540lK1> LJIIIIZZ;

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final String LJII(Effect effect) {
        Effect key = effect;
        Intrinsics.checkNotNullParameter(key, "key");
        String effectId = key.getEffectId();
        if (effectId.length() <= 0) {
            return key.getId();
        }
        return effectId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357600lK7(C1357400lJn fileService, Function0 downloaderSuppler) {
        super(3);
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(downloaderSuppler, "downloaderSuppler");
        this.LJII = fileService;
        this.LJIIIIZZ = downloaderSuppler;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final void LJ(Object obj, C1358060lKr callback) {
        Effect key = (Effect) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJII.LIZ(key)) {
            callback.LIZLLL(key, key);
        } else {
            this.LJIIIIZZ.invoke().LIZIZ(key, callback);
        }
    }
}
