package X;

import com.ss.android.ugc.aweme.tools.biz.effect.GenericEffectMessageEditBlockList;
import com.ss.android.ugc.aweme.tools.biz.effect.GenericEffectMessageRecordBlockList;
import com.ss.android.ugc.aweme.tools.biz.effect.GenericEffectMessageScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714710Rty {
    public final GenericEffectMessageScene LIZ;
    public final CopyOnWriteArrayList<InterfaceC714720Rtz> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC714720Rtz> LIZJ;

    public C714710Rty(GenericEffectMessageScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    public final void LIZ(InterfaceC714720Rtz handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.LIZ == GenericEffectMessageScene.RECORD) {
            this.LIZIZ.add(handler);
        }
        if (this.LIZ == GenericEffectMessageScene.EDIT) {
            this.LIZJ.add(handler);
        }
    }

    public final boolean LIZIZ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message.LIZLLL;
        if (str == null || str.length() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = C714700Rtx.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (!this.LIZJ.isEmpty()) {
                    arrayList2.addAll(this.LIZJ);
                }
                Lazy lazy = GenericEffectMessageEditBlockList.LIZIZ;
                if (((String[]) lazy.getValue()).length != 0) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Object[]) lazy.getValue());
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (!this.LIZIZ.isEmpty()) {
                arrayList2.addAll(this.LIZIZ);
            }
            Lazy lazy2 = GenericEffectMessageRecordBlockList.LIZIZ;
            if (((String[]) lazy2.getValue()).length != 0) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Object[]) lazy2.getValue());
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!arrayList.contains(((InterfaceC714720Rtz) next).LIZ())) {
                    arrayList3.add(next);
                }
            }
            arrayList2 = arrayList3;
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC714720Rtz interfaceC714720Rtz = (InterfaceC714720Rtz) it2.next();
            if (interfaceC714720Rtz.LIZJ(message)) {
                interfaceC714720Rtz.LIZIZ(message);
                return true;
            }
        }
        return false;
    }
}
