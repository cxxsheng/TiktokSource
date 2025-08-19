package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ixigua.xgmediachooser.chooser.view.medias.ByteNumberTextView;
import com.ixigua.xgmediachooser.chooser.view.medias.MediaChooserGridAdapter$autoLoadSizeData$1;
import com.ixigua.xgmediachooser.other.BucketType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* renamed from: X.0wCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775790wCc extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements CoroutineScope {
    public RecyclerView b;
    public final TransmitHandler g;
    public boolean h;
    public View i;
    public BucketType j;
    public int k;
    public final List<InterfaceC1775710wCU> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<C1775800wCd> f3745m;
    public final CoroutineContext a = Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public final List<AlbumInfoSet$MediaInfo> c = new ArrayList();
    public final CopyOnWriteArrayList<AlbumInfoSet$MediaInfo> d = new CopyOnWriteArrayList<>();
    public final int e = C1775600wCJ.LIZIZ(72);
    public final int f = C1775600wCJ.LIZIZ(4);

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLJI() {
        View view = this.i;
        if (view != null) {
            if (this.h) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    public C1775790wCc() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MediaChooserGridAdapter_<init>_handler");
        this.g = transmitHandler;
        this.j = BucketType.MEDIA_ALL;
        this.l = new ArrayList();
        this.f3745m = new LinkedHashSet();
    }

    public final void LLLLIL(C1775620wCL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.l).contains(listener)) {
            return;
        }
        ((ArrayList) this.l).add(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        TypeIntrinsics.asMutableCollection(this.f3745m).remove(holder);
    }

    public final void setData(List<? extends AlbumInfoSet$MediaInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.c);
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
        final List<AlbumInfoSet$MediaInfo> list2 = this.c;
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0wCe
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return list2.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return mutableList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(mutableList.get(i), list2.get(i2));
            }
        }).dispatchUpdatesTo(this);
        this.g.post(new Runnable() { // from class: X.0wCf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = this.a.b;
                if (recyclerView != null) {
                    recyclerView.invalidateItemDecorations();
                }
            }
        });
        LLLLJI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4506, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        int i2 = this.k;
        layoutParams.width = i2;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return new C1775800wCd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String strRelease;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1775800wCd) {
            this.f3745m.add(holder);
            if (!this.c.isEmpty()) {
                if (i >= ((ArrayList) this.c).size()) {
                    return;
                }
                C1775800wCd c1775800wCd = (C1775800wCd) holder;
                final AlbumInfoSet$MediaInfo media = (AlbumInfoSet$MediaInfo) ((ArrayList) this.c).get(i);
                c1775800wCd.getClass();
                Intrinsics.checkNotNullParameter(media, "media");
                if (media.getShowImagePath() != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(media.getShowImagePath());
                    lightenImageRequestBuilderLIZJ.into(c1775800wCd.a);
                    lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER);
                    lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
                    int i2 = c1775800wCd.c.e;
                    lightenImageRequestBuilderLIZJ.resize(i2, i2);
                    lightenImageRequestBuilderLIZJ.transform(new ITransform() { // from class: X.0wCi
                        public final int LIZ = C1775600wCJ.LIZIZ(72);

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final String getKey() {
                            return "top_bottom_black_transform_new";
                        }

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                            char c;
                            Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                            Intrinsics.checkNotNullParameter(factory, "factory");
                            int width = srcBitmap.getWidth();
                            int height = srcBitmap.getHeight();
                            if (width > height) {
                                c = 1;
                            } else if (width < height) {
                                c = 2;
                            } else {
                                c = 0;
                            }
                            int i3 = this.LIZ;
                            BitmapSupplier bitmapSupplierLIZ = factory.LIZ(i3, i3, Bitmap.Config.ARGB_8888);
                            Bitmap bitmap = bitmapSupplierLIZ.getBitmap();
                            if (c != 0) {
                                if (c != 1) {
                                    Matrix matrix = new Matrix();
                                    float fMax = Math.max((bitmap.getWidth() * 0.7f) / srcBitmap.getWidth(), (bitmap.getHeight() * 1.0f) / srcBitmap.getHeight());
                                    matrix.postScale(fMax, fMax);
                                    matrix.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMax)) / 2.0f, (bitmap.getHeight() - (fMax * srcBitmap.getHeight())) / 2.0f);
                                    Canvas canvas = new Canvas(bitmap);
                                    canvas.clipRect(canvas.getWidth() * 0.15f, 0.0f, canvas.getWidth() * 0.85f, canvas.getHeight() * 1.0f);
                                    canvas.drawBitmap(srcBitmap, matrix, null);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    float fMax2 = Math.max((bitmap.getWidth() * 1.0f) / srcBitmap.getWidth(), (bitmap.getHeight() * 0.7f) / srcBitmap.getHeight());
                                    matrix2.postScale(fMax2, fMax2);
                                    matrix2.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMax2)) / 2.0f, (bitmap.getHeight() - (fMax2 * srcBitmap.getHeight())) / 2.0f);
                                    Canvas canvas2 = new Canvas(bitmap);
                                    canvas2.clipRect(0.0f, canvas2.getHeight() * 0.15f, canvas2.getWidth() * 1.0f, canvas2.getHeight() * 0.85f);
                                    canvas2.drawBitmap(srcBitmap, matrix2, null);
                                }
                            } else {
                                Matrix matrix3 = new Matrix();
                                float fMin = Math.min((bitmap.getWidth() * 1.0f) / srcBitmap.getWidth(), (bitmap.getHeight() * 1.0f) / srcBitmap.getHeight());
                                matrix3.postScale(fMin, fMin);
                                matrix3.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMin)) / 2.0f, (bitmap.getHeight() - (fMin * srcBitmap.getHeight())) / 2.0f);
                                new Canvas(bitmap).drawBitmap(srcBitmap, matrix3, null);
                            }
                            Intrinsics.checkNotNull(bitmapSupplierLIZ);
                            return bitmapSupplierLIZ;
                        }
                    });
                    lightenImageRequestBuilderLIZJ.display();
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ2 = Lighten.LIZJ(media.getShowImagePath());
                    lightenImageRequestBuilderLIZJ2.into(c1775800wCd.a);
                    lightenImageRequestBuilderLIZJ2.bitmapConfig(Bitmap.Config.RGB_565);
                    lightenImageRequestBuilderLIZJ2.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLIZJ2.placeholder(R.drawable.__res_0x7f0848be);
                    lightenImageRequestBuilderLIZJ2.bitmapConfig(Bitmap.Config.RGB_565);
                    int i3 = c1775800wCd.c.k;
                    lightenImageRequestBuilderLIZJ2.resize(i3, i3);
                    lightenImageRequestBuilderLIZJ2.transform(new ITransform() { // from class: X.0wCi
                        public final int LIZ = C1775600wCJ.LIZIZ(72);

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final String getKey() {
                            return "top_bottom_black_transform_new";
                        }

                        @Override // com.bytedance.lighten.core.listener.ITransform
                        public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                            char c;
                            Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                            Intrinsics.checkNotNullParameter(factory, "factory");
                            int width = srcBitmap.getWidth();
                            int height = srcBitmap.getHeight();
                            if (width > height) {
                                c = 1;
                            } else if (width < height) {
                                c = 2;
                            } else {
                                c = 0;
                            }
                            int i32 = this.LIZ;
                            BitmapSupplier bitmapSupplierLIZ = factory.LIZ(i32, i32, Bitmap.Config.ARGB_8888);
                            Bitmap bitmap = bitmapSupplierLIZ.getBitmap();
                            if (c != 0) {
                                if (c != 1) {
                                    Matrix matrix = new Matrix();
                                    float fMax = Math.max((bitmap.getWidth() * 0.7f) / srcBitmap.getWidth(), (bitmap.getHeight() * 1.0f) / srcBitmap.getHeight());
                                    matrix.postScale(fMax, fMax);
                                    matrix.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMax)) / 2.0f, (bitmap.getHeight() - (fMax * srcBitmap.getHeight())) / 2.0f);
                                    Canvas canvas = new Canvas(bitmap);
                                    canvas.clipRect(canvas.getWidth() * 0.15f, 0.0f, canvas.getWidth() * 0.85f, canvas.getHeight() * 1.0f);
                                    canvas.drawBitmap(srcBitmap, matrix, null);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    float fMax2 = Math.max((bitmap.getWidth() * 1.0f) / srcBitmap.getWidth(), (bitmap.getHeight() * 0.7f) / srcBitmap.getHeight());
                                    matrix2.postScale(fMax2, fMax2);
                                    matrix2.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMax2)) / 2.0f, (bitmap.getHeight() - (fMax2 * srcBitmap.getHeight())) / 2.0f);
                                    Canvas canvas2 = new Canvas(bitmap);
                                    canvas2.clipRect(0.0f, canvas2.getHeight() * 0.15f, canvas2.getWidth() * 1.0f, canvas2.getHeight() * 0.85f);
                                    canvas2.drawBitmap(srcBitmap, matrix2, null);
                                }
                            } else {
                                Matrix matrix3 = new Matrix();
                                float fMin = Math.min((bitmap.getWidth() * 1.0f) / srcBitmap.getWidth(), (bitmap.getHeight() * 1.0f) / srcBitmap.getHeight());
                                matrix3.postScale(fMin, fMin);
                                matrix3.postTranslate((bitmap.getWidth() - (srcBitmap.getWidth() * fMin)) / 2.0f, (bitmap.getHeight() - (fMin * srcBitmap.getHeight())) / 2.0f);
                                new Canvas(bitmap).drawBitmap(srcBitmap, matrix3, null);
                            }
                            Intrinsics.checkNotNull(bitmapSupplierLIZ);
                            return bitmapSupplierLIZ;
                        }
                    });
                    lightenImageRequestBuilderLIZJ2.display();
                    if (media instanceof AlbumInfoSet$VideoInfo) {
                        c1775800wCd.b.setVisibility(0);
                        ByteNumberTextView byteNumberTextView = c1775800wCd.b;
                        long duration = ((AlbumInfoSet$VideoInfo) media).getDuration();
                        long j = 3600000;
                        long j2 = duration / j;
                        long j3 = duration % j;
                        long j4 = 60000;
                        long j5 = j3 / j4;
                        long jCoerceAtLeast = (duration % j4) / 1000;
                        if (j2 <= 0 && j5 <= 0) {
                            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCoerceAtLeast, 1L);
                        }
                        DecimalFormat decimalFormat = new DecimalFormat("00");
                        StringBuffer stringBuffer = new StringBuffer();
                        if (j2 > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(decimalFormat.format(j2));
                            sb.append(':');
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "";
                        }
                        stringBuffer.append(strRelease);
                        stringBuffer.append(decimalFormat.format(j5));
                        stringBuffer.append(Constants.COLON_SEPARATOR);
                        stringBuffer.append(decimalFormat.format(jCoerceAtLeast));
                        String string = stringBuffer.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        byteNumberTextView.setText(string);
                    } else {
                        c1775800wCd.b.setVisibility(4);
                    }
                    C1775790wCc c1775790wCc = c1775800wCd.c;
                    c1775790wCc.getClass();
                    if (media.getDecodeStatus() == 0) {
                        BuildersKt__Builders_commonKt.launch$default(c1775790wCc, null, null, new MediaChooserGridAdapter$autoLoadSizeData$1(media, null), 3, null);
                    }
                    SmartImageView smartImageView = c1775800wCd.a;
                    final C1775790wCc c1775790wCc2 = c1775800wCd.c;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new AbstractViewOnClickListenerC680810QgO() { // from class: X.0wCT
                        @Override // X.AbstractViewOnClickListenerC680810QgO
                        public final void LIZ(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            if (this.e.d.contains(media)) {
                                C1775790wCc c1775790wCc3 = this.e;
                                AlbumInfoSet$MediaInfo media2 = media;
                                c1775790wCc3.getClass();
                                Intrinsics.checkNotNullParameter(media2, "media");
                                if (c1775790wCc3.d.contains(media2)) {
                                    c1775790wCc3.d.remove(media2);
                                    Iterator it = ((ArrayList) c1775790wCc3.l).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC1775710wCU) it.next()).LIZ(media2);
                                    }
                                    return;
                                }
                                return;
                            }
                            C1775790wCc c1775790wCc4 = this.e;
                            AlbumInfoSet$MediaInfo media3 = media;
                            c1775790wCc4.getClass();
                            Intrinsics.checkNotNullParameter(media3, "media");
                            if (!c1775790wCc4.d.contains(media3)) {
                                Iterator it2 = ((ArrayList) c1775790wCc4.l).iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC1775710wCU) it2.next()).LIZIZ(media3);
                                }
                            }
                        }
                    });
                }
            }
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0wCg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            });
        }
    }
}
