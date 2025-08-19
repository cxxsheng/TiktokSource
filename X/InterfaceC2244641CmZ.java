package X;

import android.graphics.PointF;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import kotlin.Pair;

/* renamed from: X.1CmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2244641CmZ {
    Pair<Integer, Integer> getDialogWidthHeight();

    PointF getDressUpCardLocation();

    LifecycleOwner getLifecycleOwner();

    void normalDismiss();

    void setDialogMarkOffset(float f);

    void setDialogMarkStartPoint(PointF pointF);

    void setDressIconScale(float f);

    void setSeeSelfTransitionManager(InterfaceC957380aub interfaceC957380aub, ProfileMode profileMode);

    void setTransitionDialogInfo(C957030au2 c957030au2);

    void show(FragmentManager fragmentManager, String str);
}
