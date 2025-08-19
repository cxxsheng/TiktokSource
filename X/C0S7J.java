package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MusicType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S7J, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S7J extends LogicComponent<C0S7G> implements C0S7G, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final int b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S7J.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1G59.LIZJ(C432510Gqs.LIZIZ, "EditMusicTypeComponent -> onDestroy");
        IAIChooseMusicManager iAIChooseMusicManagerLJJIII = MusicServiceV2Impl.LIZJ().LJJIII();
        iAIChooseMusicManagerLJJIII.LJIIIIZZ(false);
        iAIChooseMusicManagerLJJIII.LJIIJJI(0);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditMusicTypeComponent -> onCreate  music_type: ");
        sb.append(this.b);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        IAIChooseMusicManager iAIChooseMusicManagerLJJIII = MusicServiceV2Impl.LIZJ().LJJIII();
        iAIChooseMusicManagerLJJIII.LJIIIIZZ(true);
        iAIChooseMusicManagerLJJIII.LJIIJJI(this.b);
    }

    public C0S7J(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = ((VideoPublishEditModel) C680170QfM.LIZ(diContainer, VideoPublishEditModel.class).getValue(this, c[0])).getEditMusicModel().getHotMusicFetchType() == MusicType.Commercial.getMusicType() ? 2 : 0;
    }
}
