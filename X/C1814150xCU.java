package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814150xCU extends RecyclerView.Adapter<C1814160xCV> {
    public final ArrayList<Long> a;
    public final ArrayList<String> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return super.getItemId(i);
    }

    public C1814150xCU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1814160xCV(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C1814160xCV holder = (C1814160xCV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder imUid: ");
        sb.append(holder.b);
        sb.append(", secUid: ");
        sb.append(holder.c);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FeedShareMultiAvatarAdapter", StringBuilderCache.release(sb), 1);
        Long l = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(l, "get(...)");
        long jLongValue = l.longValue();
        String str = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        holder.b = jLongValue;
        XrUserManager.LJI(jLongValue, str, new InterfaceC1818620xJh() { // from class: X.0xC3
            @Override // X.InterfaceC1818620xJh
            public final void onFail(String str2) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FeedShareMultiAvatarAdapter", "onFail", 1);
            }

            @Override // X.InterfaceC1818620xJh
            public final void LIZ(C1824700xTV user) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(user, "user");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bindUser, user = ");
                sb2.append(user.LIZJ());
                sb2.append(", Url = ");
                C20956082t c20956082tLIZ = user.LIZ();
                String strLIZ2 = null;
                if (c20956082tLIZ != null) {
                    strLIZ = c20956082tLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                sb2.append(strLIZ);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "FeedShareMultiAvatarAdapter", StringBuilderCache.release(sb2), 1);
                if (this.LIZ.a.size() > 1) {
                    holder.d.setStrokeStyle(1);
                } else {
                    holder.d.setStrokeStyle(0);
                }
                OvalClipImageView ovalClipImageView = holder.d;
                C20956082t c20956082tLIZ2 = user.LIZ();
                if (c20956082tLIZ2 != null) {
                    strLIZ2 = c20956082tLIZ2.LIZ();
                }
                ovalClipImageView.LJI(Integer.valueOf(C1814110xCQ.LIZJ(28)), Integer.valueOf(C1814110xCQ.LIZJ(28)), strLIZ2);
            }
        });
    }
}
