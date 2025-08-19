package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20645515jm extends RecyclerView.Adapter<C20645615jn> {
    public RecyclerView a;
    public int b;
    public List<C20646115js> c;
    public InterfaceC20645715jo d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C20646115js> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d37, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        C20645615jn c20645615jn = new C20645615jn(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS19S0200000_6(c20645615jn, this, 68));
        return c20645615jn;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Integer numLJFF;
        LinearLayout linearLayout;
        GradientDrawable gradientDrawableLIZIZ;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        C20645615jn holder = (C20645615jn) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C20646115js> list = this.c;
        if (list != null && i >= 0 && i < list.size()) {
            C20646115js item = list.get(i);
            int i2 = this.b;
            holder.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            holder.a.setText(item.LJ());
            holder.b.setVisibility(8);
            LinearLayout linearLayout2 = holder.c;
            if (linearLayout2 != null) {
                linearLayout2.setPadding(0, 0, 0, 0);
            }
            C09FK.LIZ(holder.a, 10.0f);
            if (PoiBigFontExperiment.LIZ()) {
                LinearLayout linearLayout3 = holder.c;
                if (linearLayout3 != null) {
                    layoutParams3 = linearLayout3.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    layoutParams3 = null;
                }
                LinearLayout linearLayout4 = holder.c;
                if (linearLayout4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, layoutParams3);
                }
            }
            Integer numLJFF2 = item.LJFF();
            if ((numLJFF2 != null && numLJFF2.intValue() == 0) || ((numLJFF = item.LJFF()) != null && numLJFF.intValue() == 1)) {
                if (PoiBigFontExperiment.LIZ()) {
                    LinearLayout linearLayout5 = holder.c;
                    if (linearLayout5 != null && (layoutParams2 = linearLayout5.getLayoutParams()) != null) {
                        layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.c, layoutParams2);
                    }
                } else {
                    LinearLayout linearLayout6 = holder.c;
                    if (linearLayout6 != null && (layoutParams = linearLayout6.getLayoutParams()) != null) {
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.c, layoutParams);
                    }
                }
            }
            Integer numLJFF3 = item.LJFF();
            if (numLJFF3 != null && numLJFF3.intValue() == 1) {
                DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                if (fontSync == null) {
                    fontSync = Typeface.DEFAULT;
                }
                holder.a.setTypeface(fontSync);
                String strLJI = item.LJI();
                if (strLJI != null) {
                    DuxTextView textView = holder.a;
                    Intrinsics.checkNotNullParameter(textView, "textView");
                    try {
                        C1909460zgD.LIZ(textView, strLJI);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.w.GradientDrawableUtil", "applyGradientToTextSafety", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                C09FK.LIZ(holder.a, 12.0f);
            } else {
                holder.a.setTypeface(Typeface.DEFAULT);
            }
            if (i == i2) {
                DuxTextView duxTextView = holder.a;
                int i3 = holder.e;
                duxTextView.setPadding(i3, 0, i3, 0);
                Integer numLJFF4 = item.LJFF();
                if (numLJFF4 != null) {
                    if (numLJFF4.intValue() == 0) {
                        holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")});
                        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 9.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1345910l1G.LIZIZ("#FFFFFF"));
                        LinearLayout linearLayout7 = holder.c;
                        if (linearLayout7 != null) {
                            linearLayout7.setBackground(gradientDrawable);
                        }
                        DuxTextView duxTextView2 = holder.a;
                        duxTextView2.setTypeface(duxTextView2.getTypeface(), 1);
                        C09FK.LIZ(holder.a, 11.0f);
                        holder.a.setGravity(17);
                        if (item.LIZLLL() > 1) {
                            holder.a.setPadding(0, 0, 0, 0);
                            LinearLayout linearLayout8 = holder.c;
                            if (linearLayout8 != null) {
                                int i4 = holder.e;
                                linearLayout8.setPadding(i4, 0, i4, 0);
                            }
                            DuxTextView duxTextView3 = holder.b;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(item.LJIIIIZZ);
                            sb.append('/');
                            sb.append(item.LIZLLL());
                            duxTextView3.setText(StringBuilderCache.release(sb));
                            holder.b.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (numLJFF4.intValue() == 1) {
                        String strLIZ = item.LIZ();
                        if (strLIZ != null && (linearLayout = holder.c) != null) {
                            try {
                                gradientDrawableLIZIZ = C1909460zgD.LIZIZ(strLIZ);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.lo.p.new1.w.GradientDrawableUtil", "parseCssToGradientDrawableSafety", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                gradientDrawableLIZIZ = (GradientDrawable) objCreateFailure;
                            }
                            if (gradientDrawableLIZIZ != null) {
                                gradientDrawableLIZIZ.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 9.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                gradientDrawableLIZIZ.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1345910l1G.LIZIZ("#33FFEAAC"));
                            } else {
                                gradientDrawableLIZIZ = null;
                            }
                            linearLayout.setBackground(gradientDrawableLIZIZ);
                        }
                        C09FK.LIZ(holder.a, 12.0f);
                        return;
                    }
                }
                LinearLayout linearLayout9 = holder.c;
                if (linearLayout9 == null) {
                    return;
                }
                linearLayout9.setBackgroundResource(R.drawable.__res_0x7f080de6);
                return;
            }
            DuxTextView duxTextView4 = holder.a;
            int i5 = holder.d;
            duxTextView4.setPadding(i5, 0, i5, 0);
            holder.a.setBackground(null);
            LinearLayout linearLayout10 = holder.c;
            if (linearLayout10 != null) {
                linearLayout10.setBackground(null);
            }
            Integer numLJFF5 = item.LJFF();
            if (numLJFF5 == null || numLJFF5.intValue() != 0) {
                return;
            }
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D9FFFFFF"));
            C09FK.LIZ(holder.a, 11.0f);
        }
    }
}
