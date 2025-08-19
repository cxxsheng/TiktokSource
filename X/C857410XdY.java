package X;

import Y.ACListenerS12S0201000_20;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857410XdY extends RecyclerView.Adapter<C857480Xdf> {
    public final ViewGroup a;
    public final boolean b;
    public final String c;
    public final ArrayList<C857420XdZ> d;
    public VideoItemParams e;
    public final HashMap<Integer, C857470Xde> f;
    public boolean g;
    public final int h;
    public float i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d085e, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new RecyclerView.LayoutParams(-2, -1));
        if ((viewInflate instanceof LinearLayout) && this.b) {
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            linearLayout.setGravity(17);
            linearLayout.setBackground(ContextCompat.getDrawable(parent.getContext(), R.drawable.__res_0x7f0813bb));
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        return new C857480Xdf(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        TextPaint paint;
        boolean z;
        float fMeasureText;
        C857480Xdf holder = (C857480Xdf) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        DuxTextView duxTextView = holder.a;
        if (duxTextView != null) {
            C1111104Gc.LIZJ(duxTextView, 15.0f);
        }
        if (this.g) {
            DuxTextView duxTextView2 = holder.a;
            if (duxTextView2 != null) {
                paint = duxTextView2.getPaint();
            } else {
                paint = null;
            }
            boolean z2 = false;
            if (!DppPauseBottomWordExp.LIZIZ()) {
                this.f.clear();
                int width = this.a.getWidth();
                if (!this.d.isEmpty()) {
                    if (this.d.size() == 1) {
                        this.f.put(0, new C857470Xde(width, false));
                    } else {
                        float f = 0.0f;
                        this.i = 0.0f;
                        Iterator<C857420XdZ> it = this.d.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            C857420XdZ next = it.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            float fRoundToInt = width;
                            float fMax = Math.max(f, fRoundToInt - this.i);
                            CharSequence charSequence = next.LIZ;
                            if (charSequence instanceof String) {
                                if (paint != null) {
                                    fMeasureText = paint.measureText((String) charSequence);
                                } else {
                                    fMeasureText = 0.0f;
                                }
                                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + fMeasureText;
                            }
                            if (fRoundToInt > fMax) {
                                z = true;
                            } else {
                                z = false;
                                fMax = fRoundToInt;
                            }
                            this.f.put(Integer.valueOf(i3), new C857470Xde((int) fMax, z));
                            this.i += fMax;
                            if (i3 < this.d.size() - 1) {
                                this.i += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            i3 = i4;
                            z2 = false;
                            f = 0.0f;
                        }
                    }
                }
            }
            this.g = z2;
        }
        if (this.d.size() == 1) {
            DuxImageView duxImageView = holder.b;
            if (duxImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxImageView);
            }
        } else {
            DuxImageView duxImageView2 = holder.b;
            if (duxImageView2 != null) {
                ViewExtensionsKt.makeGone(duxImageView2);
            }
        }
        CharSequence charSequence2 = this.d.get(i).LIZ;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.LJIIIIZZ(itemView);
        DuxTextView duxTextView3 = holder.a;
        if (duxTextView3 != null) {
            duxTextView3.setText(charSequence2);
        }
        View view = holder.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i != 0) {
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (!DppPauseBottomWordExp.LIZIZ()) {
            C857470Xde c857470Xde = this.f.get(Integer.valueOf(i));
            if (c857470Xde != null) {
                int i5 = c857470Xde.LIZ;
                marginLayoutParams.width = i5;
                if (c857470Xde.LIZIZ && i5 < this.h) {
                    View itemView2 = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    ViewExtensionsKt.LJII(itemView2);
                }
            }
        } else {
            if (this.d.size() == 1) {
                i2 = -1;
            } else {
                i2 = -2;
            }
            marginLayoutParams.width = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        View itemView3 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView3, new ACListenerS12S0201000_20(itemView3, this, i, 4));
    }

    public C857410XdY(String btnType, RecyclerView parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        this.a = parent;
        this.b = z;
        this.c = btnType;
        this.d = new ArrayList<>();
        this.f = new HashMap<>();
        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
