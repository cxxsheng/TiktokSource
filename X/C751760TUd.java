package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751760TUd extends AbstractC429590GmA<InfiniAudioModel> {
    public final Function1<InfiniAudioModel, Object> LIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<InfiniAudioModel, Object> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C751760TUd(Function1<? super InfiniAudioModel, ? extends Object> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    @Override // X.AbstractC429590GmA
    public final InfiniAudioModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.audio(new ALambdaS902S0100000_18(draft, 760));
        InfiniAudioModel infiniAudioModel = new InfiniAudioModel();
        infiniAudioModel.restoreFirstTime(infiniComposer.getAudio());
        return infiniAudioModel;
    }
}
