package X;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0m29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384900m29 implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public ConstraintLayout c;
    public ConstraintLayout d;
    public AtFriendViewDelegate e;
    public HashTagStickerListView f;
    public TextView g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel LIZ() {
        return (VideoPublishEditModel) this.b.getValue(this, j[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1384900m29.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    public C1384900m29(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC719620S4n.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
    }
}
