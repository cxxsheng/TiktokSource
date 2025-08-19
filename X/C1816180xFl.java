package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816180xFl extends RecyclerView.Adapter<C1816170xFk> {
    public final ArrayList<C1816190xFm> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1000;
    }

    static {
        new Object() { // from class: X.0xFn
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return super.getItemId(i);
    }

    public C1816180xFl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1816170xFk(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1816170xFk holder = (C1816170xFk) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1816190xFm c1816190xFm = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c1816190xFm, "get(...)");
        C1816190xFm c1816190xFm2 = c1816190xFm;
        final OvalClipImageView ovalClipImageView = holder.b;
        Intrinsics.checkNotNullExpressionValue(ovalClipImageView, "<get-userAvatarView>(...)");
        final int iLIZJ = C1814110xCQ.LIZJ(24);
        c1816190xFm2.getClass();
        XrExternalUserInfo xrExternalUserInfo = c1816190xFm2.LIZJ;
        if (xrExternalUserInfo != null) {
            ovalClipImageView.LJI(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZJ), xrExternalUserInfo.getAvatar());
            return;
        }
        Long l = c1816190xFm2.LIZ;
        if (l == null) {
            return;
        }
        l.longValue();
        XrUserManager.LJI(c1816190xFm2.LIZ.longValue(), c1816190xFm2.LIZIZ, new InterfaceC1818620xJh() { // from class: X.0xBX
            @Override // X.InterfaceC1818620xJh
            public final void onFail(String str) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ChatUserAvatarModel", "onFail", 1);
            }

            @Override // X.InterfaceC1818620xJh
            public final void LIZ(C1824700xTV user) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(user, "user");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindUser, user = ");
                sb.append(user.LIZJ());
                sb.append(", Url = ");
                C20956082t c20956082tLIZ = user.LIZ();
                String strLIZ2 = null;
                if (c20956082tLIZ != null) {
                    strLIZ = c20956082tLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                sb.append(strLIZ);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "ChatUserAvatarModel", StringBuilderCache.release(sb), 1);
                OvalClipImageView ovalClipImageView2 = ovalClipImageView;
                C20956082t c20956082tLIZ2 = user.LIZ();
                if (c20956082tLIZ2 != null) {
                    strLIZ2 = c20956082tLIZ2.LIZ();
                }
                ovalClipImageView2.LJI(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZJ), strLIZ2);
            }
        });
    }
}
