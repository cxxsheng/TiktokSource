package X;

import android.os.Bundle;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Byy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310130Byy extends DiffUtil.Callback {
    public final List<C310120Byx> a;
    public final List<C310120Byx> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    public C310130Byy(List<C310120Byx> oldDatas, List<C310120Byx> newDatas) {
        Intrinsics.checkNotNullParameter(oldDatas, "oldDatas");
        Intrinsics.checkNotNullParameter(newDatas, "newDatas");
        this.a = oldDatas;
        this.b = newDatas;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        if (this.a.get(i).LIZ == this.b.get(i2).LIZ) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        C310120Byx c310120Byx = this.a.get(i);
        C310120Byx c310120Byx2 = this.b.get(i2);
        String idString2 = null;
        if (c310120Byx != null && (iLinkPlayerInfoBridge2 = c310120Byx.LIZIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        if (c310120Byx2 != null && (iLinkPlayerInfoBridge = c310120Byx2.LIZIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString2 = user.getIdString();
        }
        if (!Intrinsics.areEqual(idString, idString2)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        C310120Byx c310120Byx = this.a.get(i);
        C310120Byx c310120Byx2 = this.b.get(i2);
        Bundle bundle = new Bundle();
        boolean z = c310120Byx.LIZ;
        boolean z2 = c310120Byx2.LIZ;
        if (z != z2) {
            bundle.putBoolean("payload_key_guest_selected_state_update", z2);
        }
        return bundle;
    }
}
