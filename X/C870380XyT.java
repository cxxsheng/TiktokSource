package X;

import Y.ACListenerS3S0201000_4;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.PoiWord;
import com.ss.android.ugc.aweme.feed.model.search.PoiWords;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870380XyT extends AbstractC880060YXp<PoiWord> {
    public final Aweme b;
    public final ItemMobParam c;
    public final int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C870390XyU.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31b6, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C870390XyU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC880060YXp
    public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) throws NumberFormatException {
        final C870390XyU c870390XyU;
        float f;
        PoiWord poiWord = (PoiWord) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (poiWord != null) {
            ViewGroup.LayoutParams layoutParams = null;
            if ((holder instanceof C870390XyU) && (c870390XyU = (C870390XyU) holder) != null) {
                String word = poiWord.getWord();
                if (word != null) {
                    if (word.length() <= 15) {
                        TextView textView = c870390XyU.a;
                        if (textView != null) {
                            textView.setText(word);
                        }
                    } else {
                        TextView textView2 = c870390XyU.a;
                        if (textView2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((Object) word.subSequence(0, 15));
                            sb.append("...");
                            textView2.setText(StringBuilderCache.release(sb));
                        }
                    }
                    String iconWidth = poiWord.getIconWidth();
                    float f2 = 0.0f;
                    if (iconWidth != null) {
                        f = Float.parseFloat(iconWidth);
                    } else {
                        f = 0.0f;
                    }
                    String iconHeight = poiWord.getIconHeight();
                    if (iconHeight != null) {
                        f2 = Float.parseFloat(iconHeight);
                    }
                    SmartImageView smartImageView = c870390XyU.b;
                    if (smartImageView != null && (layoutParams = smartImageView.getLayoutParams()) != null) {
                        layoutParams.width = (int) UIUtils.dip2Px(c870390XyU.itemView.getContext(), f);
                        layoutParams.height = (int) UIUtils.dip2Px(c870390XyU.itemView.getContext(), f2);
                    }
                    SmartImageView smartImageView2 = c870390XyU.b;
                    if (smartImageView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(poiWord.getIcon()));
                    lightenImageRequestBuilderLoad.with(c870390XyU.itemView.getContext());
                    lightenImageRequestBuilderLoad.into(c870390XyU.b);
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0XyV
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            c870390XyU.getClass();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            int width;
                            SmartImageView smartImageView3 = c870390XyU.b;
                            if (smartImageView3 != null) {
                                ViewGroup.LayoutParams layoutParams2 = smartImageView3.getLayoutParams();
                                if (layoutParams2 != null) {
                                    layoutParams2.height = (int) C938603ev.LIZ(16);
                                    int height = 0;
                                    if (imageInfo != null) {
                                        width = imageInfo.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    float f3 = width;
                                    float f4 = layoutParams2.height;
                                    if (imageInfo != null) {
                                        height = imageInfo.getHeight();
                                    }
                                    layoutParams2.width = (int) (f3 * (f4 / (height * 1.0f)));
                                } else {
                                    layoutParams2 = null;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams2);
                            }
                        }
                    });
                }
                View view = c870390XyU.itemView;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS3S0201000_4(i, poiWord, this, 26));
                }
            }
        }
    }

    public C870380XyT(int i, Aweme aweme, PoiWords poiWords, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(poiWords, "poiWords");
        this.b = aweme;
        this.c = itemMobParam;
        this.d = i;
    }
}
