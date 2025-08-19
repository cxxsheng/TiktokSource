package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724900SOv {
    public final Function0<Unit> LIZ;
    public final ObjectContainer LIZIZ;
    public final Function1<MusicBuzModel, Unit> LIZJ;
    public final Function0<String> LIZLLL;
    public final Function1<String, Unit> LJ;
    public final Function1<MusicBuzModel, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C724900SOv(Function0<Unit> hidePanel, ObjectContainer getObjectContainer, Function1<? super MusicBuzModel, Unit> onSoundEffectUse, Function0<String> currentCategory, Function1<? super String, Unit> onPanelTabClick, Function1<? super MusicBuzModel, Unit> onSoundEffectListen) {
        Intrinsics.checkNotNullParameter(hidePanel, "hidePanel");
        Intrinsics.checkNotNullParameter(getObjectContainer, "getObjectContainer");
        Intrinsics.checkNotNullParameter(onSoundEffectUse, "onSoundEffectUse");
        Intrinsics.checkNotNullParameter(currentCategory, "currentCategory");
        Intrinsics.checkNotNullParameter(onPanelTabClick, "onPanelTabClick");
        Intrinsics.checkNotNullParameter(onSoundEffectListen, "onSoundEffectListen");
        this.LIZ = hidePanel;
        this.LIZIZ = getObjectContainer;
        this.LIZJ = onSoundEffectUse;
        this.LIZLLL = currentCategory;
        this.LJ = onPanelTabClick;
        this.LJFF = onSoundEffectListen;
    }
}
