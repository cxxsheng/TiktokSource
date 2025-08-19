package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.vr.VrMediaViewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06OW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06OW {
    public static boolean LIZ = true;
    public static final List<C06OX> LIZIZ = new ArrayList();
    public static final List<Animator> LIZJ = new ArrayList();

    public static void LIZJ(boolean z) {
        RoomContext roomContextLIZLLL;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        float fLJIIIZ;
        float fLJIIIZ2;
        float fLJIIIZ3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (interfaceC1162204ZtEn1 = roomContextLIZLLL2.En1()) != null && interfaceC1162204ZtEn1.getValue().booleanValue()) || ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1162204ZtKn1 = roomContextLIZLLL.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue())) {
            z2 = false;
        } else {
            z2 = z;
        }
        if (LIZ != z2) {
            ((ArrayList) LIZJ).clear();
            Iterator it = ((ArrayList) LIZIZ).iterator();
            while (it.hasNext()) {
                C06OX c06ox = (C06OX) it.next();
                if (z && c06ox.LIZ.getVisibility() != 0) {
                    c06ox.LIZ.setVisibility(0);
                }
                float f = 1.0f;
                if (c06ox.LIZIZ == VrMediaViewType.TOP) {
                    if (z2) {
                        fLJIIIZ = 0.0f;
                    } else {
                        fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(-65);
                    }
                    View view = c06ox.LIZ;
                    Animator animatorLIZIZ = LIZIZ(view, 300L, view.getTranslationY(), fLJIIIZ);
                    View view2 = c06ox.LIZ;
                    if (!z2) {
                        f = 0.0f;
                    }
                    Animator animatorLIZ = LIZ(view2, f, 300L);
                    ArrayList arrayList = (ArrayList) LIZJ;
                    arrayList.add(animatorLIZIZ);
                    arrayList.add(animatorLIZ);
                } else {
                    if (z2) {
                        fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(105);
                        fLJIIIZ3 = 0.0f;
                    } else {
                        fLJIIIZ2 = 0.0f;
                        fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(105);
                    }
                    Animator animatorLIZIZ2 = LIZIZ(c06ox.LIZ, 300L, fLJIIIZ2, fLJIIIZ3);
                    View view3 = c06ox.LIZ;
                    if (!z2) {
                        f = 0.0f;
                    }
                    Animator animatorLIZ2 = LIZ(view3, f, 300L);
                    ArrayList arrayList2 = (ArrayList) LIZJ;
                    arrayList2.add(animatorLIZIZ2);
                    arrayList2.add(animatorLIZ2);
                }
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(LIZJ);
            animatorSet.start();
            LIZ = z2;
        }
    }

    public static Animator LIZ(View view, float f, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public static void LIZLLL(View view, boolean z, VrMediaViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (view == null) {
            return;
        }
        if (z) {
            Iterator it = ((ArrayList) LIZIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C06OX) next).LIZ, view)) {
                    if (next != null) {
                        return;
                    }
                }
            }
            ((ArrayList) LIZIZ).add(new C06OX(view, type));
            return;
        }
        Iterator it2 = ((ArrayList) LIZIZ).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((C06OX) next2).LIZ, view)) {
                if (next2 != null) {
                    ((ArrayList) LIZIZ).remove(next2);
                    return;
                }
                return;
            }
        }
    }

    public static Animator LIZIZ(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }
}
