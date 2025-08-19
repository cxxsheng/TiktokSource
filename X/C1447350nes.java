package X;

import Y.ACListenerS7S0101000_2;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447350nes extends RecyclerView.Adapter<C1447360net> {
    public final List<C1447340ner> a;
    public final Function1<Integer, Unit> b;
    public final Function1<Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e03, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1447360net(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1447360net holder = (C1447360net) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1447340ner c1447340ner = this.a.get(i);
        holder.b.setText(c1447340ner.LIZ.getTitle());
        if (c1447340ner.LIZIZ == null) {
            ImageUtil.LJIILL(holder.a, c1447340ner.LIZJ, -1, -1);
        } else if (new SettingKey<Boolean>() { // from class: X.080e
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            HSImageView hSImageView = holder.a;
            IImageModel iImageModel = c1447340ner.LIZIZ;
            int i2 = c1447340ner.LIZJ;
            if (ImageUtil.LIZIZ(hSImageView.getContext())) {
                C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(hSImageView.getContext());
                c1615680s2NLJIIJJI.LJI = iImageModel;
                c1615680s2NLJIIJJI.LJIIJ();
                c1615680s2NLJIIJJI.LIZLLL = new Postprocessor() { // from class: X.0wDq
                    public final String LIZ;

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "ContentCirclePostprocessor";
                    }

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        return new SimpleCacheKey(this.LIZ);
                    }

                    {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("content_circle_");
                        sb.append(10);
                        this.LIZ = StringBuilderCache.release(sb);
                    }

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                        Rect rect;
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap;
                        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                        int width = sourceBitmap.getWidth();
                        int height = sourceBitmap.getHeight();
                        int iMax = -1;
                        int iMin = width;
                        int iMin2 = height;
                        int iMax2 = -1;
                        for (int i3 = 0; i3 < height; i3++) {
                            for (int i4 = 0; i4 < width; i4++) {
                                if (Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(sourceBitmap, i4, i3)) > 10) {
                                    double d = i4;
                                    iMin = (int) Math.min(iMin, d);
                                    double d2 = i3;
                                    iMin2 = (int) Math.min(iMin2, d2);
                                    iMax = (int) Math.max(iMax, d);
                                    iMax2 = (int) Math.max(iMax2, d2);
                                }
                            }
                        }
                        if (iMax >= iMin && iMax2 >= iMin2) {
                            rect = new Rect(iMin, iMin2, iMax + 1, iMax2 + 1);
                        } else {
                            rect = new Rect();
                        }
                        if (rect.isEmpty()) {
                            closeableReferenceCreateBitmap = bitmapFactory.createBitmap(1, 1);
                            try {
                                closeableReferenceCreateBitmap.get().eraseColor(0);
                                return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.livesource.bro.pre2.w.focus.ContentCirclePostprocessor", "pr", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("EXCEPTION IS ");
                                sb.append(e.getMessage());
                                ALogger.e("ContentCirclePostprocessor", StringBuilderCache.release(sb));
                            } finally {
                            }
                        }
                        int iMax3 = Math.max(rect.width(), rect.height());
                        closeableReferenceCreateBitmap = bitmapFactory.createBitmap(iMax3, iMax3);
                        try {
                            Canvas canvas = new Canvas(closeableReferenceCreateBitmap.get());
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            float f = iMax3;
                            float fMin = (float) Math.min(f / rect.width(), f / rect.height());
                            Matrix matrix = new Matrix();
                            matrix.setScale(fMin, fMin);
                            matrix.postTranslate(((f - (rect.width() * fMin)) / 2.0f) - (rect.left * fMin), ((f - (rect.height() * fMin)) / 2.0f) - (rect.top * fMin));
                            canvas.drawBitmap(sourceBitmap, matrix, new Paint(3));
                            return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                        } finally {
                        }
                    }
                };
                c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
                if (i2 > 0) {
                    c1615680s2NLJIIJJI.LJIIIIZZ(i2);
                }
                c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
                c1615680s2NLJIIJJI.LJFF(hSImageView);
            }
        } else {
            LiveImageUtils.LJIJJLI(holder.a, c1447340ner.LIZIZ, c1447340ner.LIZJ);
        }
        this.c.invoke(Integer.valueOf(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 68));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1447350nes(List<C1447340ner> items, Function1<? super Integer, Unit> onItemClick, Function1<? super Integer, Unit> onItemShow) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        this.a = items;
        this.b = onItemClick;
        this.c = onItemShow;
    }
}
