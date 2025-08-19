package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425410GfQ implements InterfaceC738130Sqe, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738130Sqe
    public final int LIZ() {
        return MobUtilsKt.LJJJJZ(LIZLLL());
    }

    @Override // X.InterfaceC738130Sqe
    public final Map<String, Map<String, String>> LIZIZ() {
        return LIZLLL().getPassThroughData().getComposerMob();
    }

    public final CreationData LIZLLL() {
        return (CreationData) this.b.getValue(this, c[0]);
    }

    @Override // X.InterfaceC738130Sqe
    public final String getContentSource() {
        return CreationReviewerExtKt.LJJIJLIJ(LIZLLL());
    }

    @Override // X.InterfaceC738130Sqe
    public final String getContentType() {
        return CreationReviewerExtKt.LJJIL(LIZLLL());
    }

    @Override // X.InterfaceC738130Sqe
    public final String getEnterFrom() {
        return VideoPublishEditModelExtKt.LJJIJ(LIZLLL());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C425410GfQ.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC738130Sqe
    public final Pair<Integer, Integer> LIZJ() {
        C711530Roq mediaCount = LIZLLL().getEditorData().getMediaCount();
        return TuplesKt.to(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
    }

    public C425410GfQ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
