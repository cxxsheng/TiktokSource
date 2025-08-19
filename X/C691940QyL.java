package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0QyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691940QyL implements ReadOnlyProperty<Object, AlbumPreMusicComponent> {
    public AlbumPreMusicComponent a;
    public final /* synthetic */ ObjectContainer b;

    public C691940QyL(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadOnlyProperty
    public final AlbumPreMusicComponent getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        AlbumPreMusicComponent albumPreMusicComponent = this.a;
        if (albumPreMusicComponent == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(AlbumPreMusicComponent.class);
            AlbumPreMusicComponent albumPreMusicComponent2 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, AlbumPreMusicComponent.class);
                albumPreMusicComponent2 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = albumPreMusicComponent2;
            return albumPreMusicComponent2;
        }
        return albumPreMusicComponent;
    }
}
