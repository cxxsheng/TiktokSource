package X;

import O.O;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowAvatarFirst;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327450kXU extends AbsGuideFillFlowManager {
    public final C1327490kXY LIZJ;

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final boolean LJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJFF() {
        this.LIZJ.getClass();
        C1327490kXY.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final List<InterfaceC1327290kXE> LIZ() {
        if (((Boolean) ProfileGuideFillFlowAvatarFirst.LIZ.getValue()).booleanValue()) {
            return AbsGuideFillFlowManager.LJIIIIZZ(new String[]{"avatar", "nickname"}, null);
        }
        return AbsGuideFillFlowManager.LJIIIIZZ(new String[]{"nickname", "avatar"}, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1327450kXU(InterfaceC1327330kXI scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = C1327490kXY.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final String LIZJ(List<? extends InterfaceC1327290kXE> delegates) {
        String str;
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        ArrayList arrayList = (ArrayList) delegates;
        if (arrayList.size() == 1) {
            Object obj = arrayList.get(0);
            if (obj instanceof C1323880kRj) {
                str = "昵称";
            } else {
                if (!(obj instanceof C1324090kS4)) {
                    return null;
                }
                str = "头像";
            }
        } else {
            if (arrayList.size() == 2 && !delegates.isEmpty()) {
                Iterator<? extends InterfaceC1327290kXE> it = delegates.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next() instanceof C1323880kRj) {
                        if (!delegates.isEmpty()) {
                            Iterator<? extends InterfaceC1327290kXE> it2 = delegates.iterator();
                            while (it2.hasNext()) {
                                if (it2.next() instanceof C1324090kS4) {
                                    str = "昵称和头像";
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }
        return O.C("设置", str, ", ", RelationService.INSTANCE.abService().LJIIIIZZ());
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJ(boolean z, boolean z2) {
        if (!z) {
            this.LIZJ.getClass();
            C1327490kXY.LIZJ();
        }
    }
}
