package X;

import Y.ACListenerS14S0101000_22;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925540a5F extends RecyclerView.Adapter<C925550a5G> {
    public final Context a;
    public final VSProgramViewModel b;
    public final List<C925560a5H> c;
    public final InterfaceC925530a5E d;
    public int e;
    public long f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d228a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C925550a5G(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLIL(RecyclerView recyclerView, String str) {
        int i;
        Boolean boolValueOf;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int i2 = 0;
        if (str != null && str.length() != 0) {
            for (Object obj : this.c) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (TextUtils.equals(((C925560a5H) obj).LIZ(), str) && i2 != (i = this.e)) {
                    this.e = i2;
                    notifyItemChanged(i);
                    notifyItemChanged(this.e);
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(this.e)) != null) {
                        boolValueOf = Boolean.valueOf(viewFindViewByPosition.getGlobalVisibleRect(new Rect()));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                        recyclerView.scrollToPosition(i2);
                    }
                }
                i2 = i3;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C925550a5G vh = (C925550a5G) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        String strLIZIZ = this.c.get(i).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        AppCompatTextView appCompatTextView = vh.a;
        boolean z = false;
        if (strLIZIZ.length() > 6) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strLIZIZ.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strLIZIZ = StringBuilderCache.release(sb);
        }
        appCompatTextView.setText(strLIZIZ);
        C913390Zle.LIZLLL(vh.a, Float.valueOf(13.0f));
        if (i == this.e) {
            z = true;
        }
        vh.itemView.setSelected(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.itemView, new ACListenerS14S0101000_22(this, i, 1));
    }

    public C925540a5F(FragmentActivity mContext, VSProgramViewModel mViewModel, List mList, C930940aDx mOnItemSelectedListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        Intrinsics.checkNotNullParameter(mList, "mList");
        Intrinsics.checkNotNullParameter(mOnItemSelectedListener, "mOnItemSelectedListener");
        this.a = mContext;
        this.b = mViewModel;
        this.c = mList;
        this.d = mOnItemSelectedListener;
    }
}
