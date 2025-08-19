package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.punished.CreativePunishedPromptComponent;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673820QOj extends CreativePunishedPromptComponent {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer b;
    public final int c;
    public final C673820QOj d;
    public boolean e;
    public final C680160QfL f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C673820QOj.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.punished.CreativePunishedPromptComponent
    public final void s0(String str) {
        super.s0(str);
        ToolsLogUtil.i(C530450KkS.LIZIZ, "CreativeAlbumPunishedPromptComponent", "realShowPrompt");
    }

    @Override // X.InterfaceC683370QkW
    public final void z31(String source) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        Intrinsics.checkNotNullParameter(source, "source");
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = g;
        ShortVideoContext shortVideoContext = (ShortVideoContext) c680160QfL.getValue(this, kPropertyArr[0]);
        if ((shortVideoContext == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null || !Intrinsics.areEqual(feature.getDisableAlbumPunishedPrompt(), Boolean.TRUE)) && (i = this.c) != 3 && i != 4 && i != 43 && i != 17 && i != 27) {
            ShortVideoContext shortVideoContext2 = (ShortVideoContext) this.f.getValue(this, kPropertyArr[0]);
            if ((shortVideoContext2 != null && C701330RWe.LJJJJI(shortVideoContext2)) || this.e) {
                return;
            }
            this.e = true;
            ToolsLogUtil.i(C530450KkS.LIZIZ, "CreativeAlbumPunishedPromptComponent", "tryShowPrompt");
            t0(source);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C673820QOj(int i, ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = i;
        this.d = this;
        this.f = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
    }
}
