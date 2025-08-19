package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rR6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592570rR6 extends RecyclerView.Adapter<C782440Ufv> {
    public C1588990rLK b;
    public List<? extends Spannable> a = CollectionsKt__CollectionsKt.emptyList();
    public float c = UtilityKotlinExtentionsKt.LJIIIZ(12);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CharSequence charSequence;
        String strRelease;
        GradientDrawable gradientDrawable;
        C782440Ufv holder = (C782440Ufv) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Spannable spannable = this.a.get(i);
        Drawable background = holder.a.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setCornerRadius(this.c);
        }
        C1588990rLK c1588990rLK = this.b;
        TextView textView = holder.a;
        String strValueOf = "";
        if (spannable == null) {
            charSequence = "";
        } else {
            charSequence = spannable;
        }
        textView.setText(charSequence);
        if (c1588990rLK != null) {
            c1588990rLK.LIZ(holder.a, true);
        }
        holder.a.setAlpha(1.0f);
        C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
        TextView textView2 = holder.a;
        c1592560rR5.getClass();
        if (textView2 != null && spannable != null) {
            C1597000rYF[] c1597000rYFArr = (C1597000rYF[]) C1594530rUG.LIZ(spannable.length(), spannable, C1597000rYF.class);
            if (c1597000rYFArr == null || c1597000rYFArr.length == 0) {
                strRelease = "";
                strValueOf = String.valueOf(textView2.getText());
            } else {
                strRelease = "";
                int i2 = 0;
                int i3 = 0;
                int spanStart = 0;
                int spanEnd = 0;
                while (i2 < spannable.length()) {
                    if (i3 < c1597000rYFArr.length) {
                        spanStart = spannable.getSpanStart(c1597000rYFArr[i3]);
                        spanEnd = spannable.getSpanEnd(c1597000rYFArr[i3]);
                    }
                    if (spanStart <= i2 && i2 <= spanEnd) {
                        String str = c1597000rYFArr[i3].a;
                        if (str != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(str);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strValueOf);
                            sb2.append((Object) spannable.subSequence(spanStart, spanEnd));
                            strValueOf = StringBuilderCache.release(sb2);
                        }
                        i2 = spanEnd + 1;
                        i3++;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strValueOf);
                        sb3.append(spannable.charAt(i2));
                        strValueOf = StringBuilderCache.release(sb3);
                        i2++;
                    }
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strValueOf);
            sb4.append(strRelease);
            LiveAccessibilityHelper.LIZ(textView2, StringBuilderCache.release(sb4));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        NoMoreSpaceTextView noMoreSpaceTextView = new NoMoreSpaceTextView(parent.getContext());
        noMoreSpaceTextView.setId(R.id.text);
        SceneContextHookUtil.setViewInvokePoint(noMoreSpaceTextView, "com.bytedance.android.livesdk.interactivity.publicscreen.ui.mock.FakeMessageListAdapter.onCreateViewHolder()");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(12));
        gradientDrawable.setColor(C1588470rKU.LIZIZ);
        noMoreSpaceTextView.setBackground(gradientDrawable);
        noMoreSpaceTextView.setMinimumHeight(UtilityKotlinExtentionsKt.LJIIJ(24));
        noMoreSpaceTextView.setLineSpacing(PublicScreenStyleHelper.LJI, noMoreSpaceTextView.getLineSpacingMultiplier());
        noMoreSpaceTextView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(8), UtilityKotlinExtentionsKt.LJIIJ(3), UtilityKotlinExtentionsKt.LJIIJ(8), UtilityKotlinExtentionsKt.LJIIJ(3));
        noMoreSpaceTextView.setTextIsSelectable(false);
        noMoreSpaceTextView.setTextAlignment(5);
        noMoreSpaceTextView.setGravity(16);
        noMoreSpaceTextView.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout relativeLayout = new RelativeLayout(parent.getContext());
        relativeLayout.setId(R.id.cg);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.bytedance.android.livesdk.interactivity.publicscreen.ui.mock.FakeMessageListAdapter.onCreateViewHolder()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        relativeLayout.setImportantForAccessibility(2);
        relativeLayout.addView(noMoreSpaceTextView);
        return new C782440Ufv(relativeLayout);
    }
}
