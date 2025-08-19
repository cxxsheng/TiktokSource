package X;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0Cxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334910Cxq extends RecyclerView.Adapter<C334920Cxr> {
    public final Context a;
    public final List<String> b;
    public final int c;
    public final List<Function1<Float, Unit>> d;
    public final int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLIL(float f) {
        int i = this.c;
        int iRint = ((int) Math.rint((f - (i / 2)) / (i + this.e))) + 1;
        int i2 = iRint - 1;
        int i3 = iRint + 1;
        if (i2 > i3) {
            return;
        }
        while (true) {
            int i4 = this.c;
            float fMin = 1.0f - Math.min(1.0f, Math.abs((((i2 - 1) * (this.e + i4)) + (i4 / 2)) - f) / (this.c + this.e));
            Function1 function1 = (Function1) CollectionsKt___CollectionsKt.getOrNull(this.d, i2);
            if (function1 != null) {
                function1.invoke(Float.valueOf(fMin));
            }
            if (i2 != i3) {
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ce9, parent, false);
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.0Cxs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = viewInflate;
                C334910Cxq c334910Cxq = this;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = c334910Cxq.c;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        });
        return new C334920Cxr(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        final String strRelease;
        final ViewGroup viewGroup;
        C334920Cxr holder = (C334920Cxr) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<Function1<Float, Unit>> list = this.d;
        String title = this.b.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._1rz_res_0x7f0ab494);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.bo5);
        final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._1r0_res_0x7f0ab495);
        if (textView != null) {
            textView.setText(title);
        }
        if (textView2 != null) {
            if (title.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "";
            if (!z) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C333640Cvn.LIZJ(R.string.__res_0x7f112770));
                sb.append(' ');
                sb.append(title);
                strRelease = StringBuilderCache.release(sb);
            }
            ViewParent parent = textView2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                if (strRelease != null) {
                    textView2.setVisibility(4);
                    textView2.setText(strRelease);
                    TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.044L
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final TextView textView3 = textView2;
                            final ViewGroup viewGroup2 = viewGroup;
                            final String str2 = strRelease;
                            TimonTransmit.android_view_View_post(textView3, new Runnable() { // from class: X.044K
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    float width = (viewGroup2.getWidth() - viewGroup2.getPaddingLeft()) - viewGroup2.getPaddingRight();
                                    StringBuilder sb2 = new StringBuilder();
                                    int i2 = 0;
                                    while (i2 < str2.length()) {
                                        TextPaint paint = textView3.getPaint();
                                        String str3 = str2;
                                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1, paint.breakText(str3, i2, str3.length(), true, width, null)) + i2;
                                        sb2.append(str2.subSequence(i2, iCoerceAtLeast));
                                        if (iCoerceAtLeast < str2.length()) {
                                            sb2.append("\n");
                                        }
                                        i2 = iCoerceAtLeast;
                                    }
                                    textView3.setText(sb2.toString());
                                    textView3.setVisibility(0);
                                }
                            });
                        }
                    });
                }
            } else if (strRelease != null) {
                str = strRelease;
            }
            textView2.setText(str);
        }
        C334920Cxr.h2(Float.valueOf(0.0f), textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((ArrayList) list).set(i, new ALambdaS87S0400000_7(holder, textView, textView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8));
    }

    public C334910Cxq(Context ctx, List<String> titles, int i) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(titles, "titles");
        this.a = ctx;
        this.b = titles;
        this.c = i;
        int itemCount = getItemCount();
        ArrayList arrayList = new ArrayList(itemCount);
        for (int i2 = 0; i2 < itemCount; i2++) {
            arrayList.add(null);
        }
        this.d = arrayList;
        this.e = C357840Dtj.LIZIZ(32);
        ScreenUtils.getScreenWidth2(this.a);
    }
}
