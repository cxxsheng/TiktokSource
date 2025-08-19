package X;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887240YkZ extends RecyclerView.Adapter<C887250Yka> {
    public final List<Word> a;
    public final InterfaceC887180YkT b;
    public final boolean c;
    public int d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C887250Yka(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d31bf, parent), this.b, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        boolean z;
        String strSubstring;
        CommentExtraInfo extraInfo;
        final C887250Yka holder = (C887250Yka) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Word word = this.a.get(i);
        int i3 = this.d;
        int i4 = this.e;
        holder.getClass();
        Intrinsics.checkNotNullParameter(word, "word");
        holder.g = i;
        ViewGroup.LayoutParams layoutParams = holder.e.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i3;
            layoutParams.height = i4;
        }
        if (holder.b) {
            C864730XpM.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.e);
        } else {
            C864730XpM.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.e);
        }
        RelativeLayout relativeLayout = holder.f;
        float f = 6;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final String ecomCoverImageUrl = null;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt}, null, null));
        if (TiktokSkinHelper.isNightMode()) {
            i2 = 352321535;
        } else {
            i2 = 336992291;
        }
        shapeDrawable.getPaint().setAntiAlias(true);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.getPaint().setColor(i2);
        shapeDrawable.getPaint().setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        relativeLayout.setBackground(shapeDrawable);
        C885050Yh2.LIZJ(13, holder.c);
        DmtTextView dmtTextView = holder.c;
        String word2 = word.getWord();
        if (word2 != null && word2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z) {
            strSubstring = "";
        } else {
            TextPaint paint = holder.c.getPaint();
            for (int length = word2.length(); -1 < length; length--) {
                strSubstring = word2.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (paint.measureText(strSubstring) <= i3) {
                    break;
                }
            }
            strSubstring = "";
        }
        dmtTextView.setText(strSubstring);
        Params params = word.getParams();
        if (params != null && (extraInfo = params.getExtraInfo()) != null) {
            ecomCoverImageUrl = extraInfo.getEcomCoverImageUrl();
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ConstraintLayout constraintLayout = holder.e;
        constraintLayout.setOutlineProvider(new C10838045p(iRoundToInt));
        constraintLayout.setClipToOutline(true);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(ecomCoverImageUrl)) {
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(iRoundToInt);
            CircleOptions circleOptionsBuild = builder.build();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) ecomCoverImageUrl);
            lightenImageRequestBuilderLoad.callerId("ContentImageViewHolder");
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            ScaleType scaleType = ScaleType.CENTER_CROP;
            lightenImageRequestBuilderLoad.LJIILL = R.color.__res_0x7f060040;
            lightenImageRequestBuilderLoad.LJIJ = scaleType;
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
            lightenImageRequestBuilderLoad.into(holder.d);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Ykc
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("imageUrl = ");
                    sb.append(ecomCoverImageUrl);
                    sb.append(", image load fail throwable = ");
                    String message2 = null;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    C887250Yka c887250Yka = holder;
                    String str2 = ecomCoverImageUrl;
                    if (str2 == null) {
                        str2 = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("image load fail throwable = ");
                    if (th != null) {
                        message2 = th.getMessage();
                    }
                    sb2.append(message2);
                    c887250Yka.h2(ProfileManager.VERSION, str2, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    holder.h2("0", "", "");
                }
            });
        } else {
            if (ecomCoverImageUrl != null) {
                str = ecomCoverImageUrl;
            }
            holder.h2(ProfileManager.VERSION, str, "url is empty");
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.itemView, new AbstractC1070060dqL() { // from class: X.0Ykb
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent event, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                C887250Yka c887250Yka = holder;
                InterfaceC887180YkT interfaceC887180YkT = c887250Yka.a;
                if (interfaceC887180YkT != null) {
                    int i5 = c887250Yka.g;
                    View itemView = c887250Yka.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    Word word3 = word;
                    Long realClickTime = this.a;
                    Intrinsics.checkNotNullExpressionValue(realClickTime, "realClickTime");
                    interfaceC887180YkT.LIZJ(i5, itemView, word3, realClickTime.longValue());
                }
            }
        });
    }

    public C887240YkZ(List<Word> dataList, InterfaceC887180YkT interfaceC887180YkT, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = dataList;
        this.b = interfaceC887180YkT;
        this.c = z;
        float f = 80;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
