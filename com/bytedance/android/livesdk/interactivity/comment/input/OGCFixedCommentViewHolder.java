package com.bytedance.android.livesdk.interactivity.comment.input;

import Y.ATListenerS613S0100000_2;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OGCFixedCommentViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final IImageModel b;
    public final IImageModel c;
    public final Integer d;
    public final Integer e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final void h2(boolean z) {
        TextView textView;
        TextView textView2;
        if (this.f != 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OGCFixedCommentViewHolder[");
        sb.append(hashCode());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("index:");
        sb2.append(getAdapterPosition());
        sb2.append(",switch to ");
        sb2.append(z);
        ALogger.d(strRelease, StringBuilderCache.release(sb2));
        if (z) {
            View view = (View) this.h.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            View view2 = (View) this.i.getValue();
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
            if (this.e != null && (textView2 = (TextView) this.j.getValue()) != null) {
                textView2.setTextColor(this.e.intValue());
                return;
            }
            return;
        }
        View view3 = (View) this.h.getValue();
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        View view4 = (View) this.i.getValue();
        if (view4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view4);
        }
        if (this.d == null || (textView = (TextView) this.j.getValue()) == null) {
            return;
        }
        textView.setTextColor(this.d.intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OGCFixedCommentViewHolder(View rootView, IImageModel iImageModel, IImageModel iImageModel2, Integer num, Integer num2) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = iImageModel;
        this.c = iImageModel2;
        this.d = num;
        this.e = num2;
        this.f = 2;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 109));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 111));
        this.h = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 112));
        this.i = lazy2;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 110));
        ATListenerS613S0100000_2 aTListenerS613S0100000_2 = new ATListenerS613S0100000_2(this, 0);
        if (iImageModel2 != null) {
            Intrinsics.checkNotNullExpressionValue(iImageModel2.getUrls(), "<get-urls>(...)");
            if (!r0.isEmpty()) {
                LiveImageUtils.LJIJI((View) lazy2.getValue(), iImageModel2, false, null);
            }
        }
        if (iImageModel != null) {
            Intrinsics.checkNotNullExpressionValue(iImageModel.getUrls(), "<get-urls>(...)");
            if (!r0.isEmpty()) {
                LiveImageUtils.LJIJI((View) lazy.getValue(), iImageModel, false, null);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, aTListenerS613S0100000_2);
    }
}
