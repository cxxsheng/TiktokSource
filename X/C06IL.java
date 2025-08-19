package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.chatroom.replay.descriptor.schedule.ReplayDescriptorScheduleList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06IL {
    public static final /* synthetic */ int LJII = 0;
    public final C06IF LIZ;
    public final InterfaceC1564405xf LIZIZ;
    public final LayerDescriptorList LIZJ;
    public final List<ElementType> LIZLLL;
    public final List<ElementType> LJ;
    public final List<ElementType> LJFF;
    public final List<ElementType> LJI;

    public C06IL(C06IF mLayerContext, InterfaceC1564405xf mLayerManager) {
        Intrinsics.checkNotNullParameter(mLayerContext, "mLayerContext");
        Intrinsics.checkNotNullParameter(mLayerManager, "mLayerManager");
        this.LIZ = mLayerContext;
        this.LIZIZ = mLayerManager;
        C06IK c06ik = mLayerContext.LJ;
        LayerDescriptorList layerDescriptorList = new ReplayDescriptorScheduleList().LJII;
        layerDescriptorList.add(new C06II(Boolean.TRUE));
        this.LIZJ = layerDescriptorList;
        c06ik.getClass();
        ElementType elementType = C06IK.LJJIIJ;
        ElementType elementType2 = C06IK.LJJIIJZLJL;
        this.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(C06IK.LJJIL, C06IK.LJIJ, C06IK.LJIIL, C06IK.LJII, C06IK.LJIIIIZZ, C06IK.LJJII, elementType, elementType2, C06IK.LJJI);
        ElementType elementType3 = C06IK.LJIJI;
        this.LJ = CollectionsKt__CollectionsKt.mutableListOf(elementType3, C06IK.LJIIIZ, C06IK.LIZIZ);
        this.LJFF = CollectionsKt__CollectionsKt.mutableListOf(C06IK.LJJIJL, C06IK.LJIJJ, elementType, elementType2, elementType3, C06IK.LIZLLL);
        this.LJI = CollectionsKt__CollectionsKt.mutableListOf(C06IK.LJ, C06IK.LJIILIIL, C06IK.LJJ, C06IK.LJIL);
    }
}
