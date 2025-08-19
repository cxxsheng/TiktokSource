package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0veZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754680veZ extends C1857580yKX {
    public final int A;
    public final HashMap<String, String> B;
    public final LifecycleOwner C;
    public final Set<String> D;
    public final boolean z;

    public final int LLLLZIL(IMConsultSession iMConsultSession) {
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(((AbstractC1859050yMu) this.mItems.get(i)).LJIIZILJ(), iMConsultSession.v)) {
                return i;
            }
        }
        return -1;
    }

    public final void LLLLZLL(final List<IMConsultSession> list, final List<IMConsultSession> list2) {
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0yMt
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getNewListSize: ");
                sb.append(list2.size());
                IMLog.i(StringBuilderCache.release(sb));
                return list2.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOldListSize: ");
                sb.append(list.size());
                IMLog.i(StringBuilderCache.release(sb));
                return list.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                String str = list.get(i).v;
                String str2 = list2.get(i2).v;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("areItemsTheSame: oldPos: ");
                sb.append(i);
                sb.append("  sessionId: ");
                sb.append(str);
                sb.append(",\n newPos: ");
                sb.append(i2);
                sb.append("  newSessionId: ");
                sb.append(str2);
                IMLog.i(StringBuilderCache.release(sb));
                return Intrinsics.areEqual(str, str2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                IMConsultSession iMConsultSession = list.get(i);
                IMConsultSession iMConsultSession2 = list2.get(i2);
                boolean z = true;
                if (iMConsultSession != iMConsultSession2 && (iMConsultSession == null || iMConsultSession2 == null || !TextUtils.equals(iMConsultSession.v, iMConsultSession2.v) || !TextUtils.equals(iMConsultSession.LJJLJ(), iMConsultSession2.LJJLJ()) || !Intrinsics.areEqual(iMConsultSession.LJJLJLI(), iMConsultSession2.LJJLJLI()) || !TextUtils.equals(iMConsultSession.LJJZ(), iMConsultSession2.LJJZ()) || iMConsultSession.LJJJLZIJ() != iMConsultSession2.LJJJLZIJ() || iMConsultSession.LJJLI() != iMConsultSession2.LJJLI() || iMConsultSession.LJJLIIIJILLIZJL() != iMConsultSession2.LJJLIIIJILLIZJL() || iMConsultSession.LJJLIIIJ() != iMConsultSession2.LJJLIIIJ() || iMConsultSession.LIZJ() != iMConsultSession2.LIZJ() || !TextUtils.equals(iMConsultSession.LJFF(), iMConsultSession2.LJFF()) || iMConsultSession.LJII() != iMConsultSession2.LJII() || iMConsultSession.LJIIIIZZ() != iMConsultSession2.LJIIIIZZ() || iMConsultSession.LJJIIZI() != iMConsultSession2.LJJIIZI() || !TextUtils.equals(iMConsultSession.LJIIIZ(), iMConsultSession2.LJIIIZ()) || iMConsultSession.LJIILL() != iMConsultSession2.LJIILL() || iMConsultSession.LJIJJ() != iMConsultSession2.LJIJJ() || iMConsultSession.LJIL() != iMConsultSession2.LJIL() || iMConsultSession.LJJII() != iMConsultSession2.LJJII() || iMConsultSession.LJJIJIIJIL() != iMConsultSession2.LJJIJIIJIL() || iMConsultSession.LJJZZI() != iMConsultSession2.LJJZZI())) {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("areContentsTheSame: oldPos: ");
                sb.append(i);
                sb.append("  newPos: ");
                sb.append(i2);
                sb.append(",  same=");
                sb.append(z);
                IMLog.i(StringBuilderCache.release(sb));
                return z;
            }
        }, true);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.mItems.clear();
        this.mItems.addAll(list2);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // X.C1857580yKX, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onBindBasicViewHolder(viewHolder, i);
        View view = viewHolder.itemView;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(0, 0, 0, 0);
        }
    }

    @Override // X.C1857580yKX, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (i >= 0 && i < this.mItems.size()) {
            AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) this.mItems.get(i);
            if (abstractC1859050yMu instanceof IMConsultSession) {
                IMConsultSession iMConsultSession = (IMConsultSession) abstractC1859050yMu;
                if (!this.D.contains(iMConsultSession.v) && iMConsultSession.LJJII() > 0) {
                    Set<String> set = this.D;
                    String str2 = iMConsultSession.v;
                    Intrinsics.checkNotNullExpressionValue(str2, "getSessionID(...)");
                    set.add(str2);
                    HashMap<String, String> map = this.B;
                    if (map != null) {
                        boolean zLJJZZI = iMConsultSession.LJJZZI();
                        String str3 = ProfileManager.VERSION;
                        if (!zLJJZZI) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        map.put("is_on_top", str);
                        if (!iMConsultSession.LJJIJIIJIL()) {
                            str3 = "0";
                        }
                        map.put("is_not_disturb", str3);
                        map.put("message_num", String.valueOf(iMConsultSession.LJJII()));
                        C1866710yZG.LJFF("livesdk_im_dialog_bubble_show", map);
                    }
                }
            }
        }
    }

    @Override // X.C1857580yKX, X.C0B7U
    public final void LLILII(int i, int i2, Context context, AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        if (session instanceof IMConsultSession) {
            IMConsultSession iMConsultSession = (IMConsultSession) session;
            iMConsultSession.C = this.z;
            iMConsultSession.LJLIIIL(this.B);
            iMConsultSession.E = this.A;
        }
        super.LLILII(i, i2, context, session);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1754680veZ(boolean z, int i, RecyclerView recyclerView, HashMap<String, String> map, LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner, recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.z = z;
        this.A = i;
        this.B = map;
        this.C = lifecycleOwner;
        this.D = new LinkedHashSet();
        setData(new ArrayList());
    }
}
