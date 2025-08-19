package X;

import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.photodraweeview.viewholder.PoiVideoVH;
import com.ss.android.ugc.aweme.poi.player.PoiVideoPlayer;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.165W, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165W extends TransitionPagerAdapter<C207593165c> {
    public List<C207595165e> k;
    public final Map<String, Map<String, String>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f4244m;
    public final Integer n;
    public final String o;
    public final String p;
    public final String q;
    public final Boolean r;
    public final Map<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public IPoiService.LongClickListener f4245t;
    public Function1<? super Integer, Unit> u;
    public boolean v;
    public final Map<Integer, WeakReference<C207593165c>> w;
    public int x;

    public C165W() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
        Iterator it = ((LinkedHashMap) this.w).values().iterator();
        while (it.hasNext()) {
            C207593165c c207593165c = (C207593165c) ((Reference) it.next()).get();
            if (c207593165c != null) {
                c207593165c.onDestroy();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.k.size() > i) {
            return this.k.get(i).LIZ;
        }
        return 0;
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        C207593165c c207593165c;
        this.x = i;
        Reference reference = (Reference) ((LinkedHashMap) this.w).get(Integer.valueOf(i));
        if (reference != null && (c207593165c = (C207593165c) reference.get()) != null) {
            c207593165c.j2();
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        C207593165c c207593165c;
        Reference reference = (Reference) ((LinkedHashMap) this.w).get(Integer.valueOf(i));
        if (reference != null && (c207593165c = (C207593165c) reference.get()) != null) {
            c207593165c.k2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d298f, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C165Y(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d29c5, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new C20576315Ws(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2904, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new PoiVideoVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d298e, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            return new C207593165c(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, 2);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d29c5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
        return new C207593165c(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5) { // from class: X.15Wr
            @Override // X.C207593165c
            public final void j2() {
                ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).LJIIIZ(PoiPlayActionType.AUTO_PLAY);
            }

            @Override // X.C207593165c
            public final void k2() {
                PoiVideoView poiVideoView = ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).e;
                if (poiVideoView != null) {
                    poiVideoView.LJ().pause();
                }
            }

            @Override // X.C207593165c
            public final void onDestroy() {
                PoiVideoView poiVideoView = ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).e;
                if (poiVideoView != null) {
                    poiVideoView.LJ().pause();
                    poiVideoView.LJ().release();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, 1);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        ResizeOptions resizeOptions;
        Map<String, String> mapEmptyMap;
        C207593165c holder = (C207593165c) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.w.put(Integer.valueOf(i), new WeakReference<>(holder));
        if (holder instanceof C165Y) {
            final C165Y c165y = (C165Y) holder;
            final String url = this.k.get(i).LIZIZ;
            final IPoiService.LongClickListener longClickListener = this.f4245t;
            Function1<? super Integer, Unit> clickListener = this.u;
            c165y.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            c165y.b.setVisibility(0);
            if (Intrinsics.areEqual(c165y.c.r, Boolean.TRUE)) {
                resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2, 10240.0f);
            } else {
                resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2);
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            Map<String, Map<String, String>> map = c165y.c.l;
            if (map == null || (mapEmptyMap = map.get(url)) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            imageRequestBuilderNewBuilderWithSource.setHttpHeader(mapEmptyMap);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            TransitionPhotoDraweeView transitionPhotoDraweeView = c165y.a;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            final C165W c165w = c165y.c;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0hpI
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    super.onFailure(str, th);
                    c165y.b.setVisibility(8);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    int height;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    super.onFinalImageSet(str, imageInfo, animatable);
                    C165Y c165y2 = c165y;
                    String str2 = c165w.q;
                    int i2 = i;
                    c165y2.getClass();
                    int width = 0;
                    if (str2 != null && str2.length() > 0 && imageInfo != null) {
                        int width2 = imageInfo.getWidth();
                        int height2 = imageInfo.getHeight();
                        int iLIZJ = C840850Wrw.LIZJ();
                        int iLIZIZ = C840850Wrw.LIZIZ();
                        if (width2 != 0 && height2 != 0 && iLIZJ != 0 && iLIZIZ != 0) {
                            int i3 = width2 * iLIZIZ;
                            int i4 = iLIZJ * height2;
                            if (i3 > i4) {
                                iLIZIZ = i4 / width2;
                            } else {
                                iLIZJ = i3 / height2;
                            }
                            Event event = new Event("gallery_on_item_show_event", System.currentTimeMillis(), null);
                            event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("uniqueId", str2), TuplesKt.to("pic_width", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZJ)))), TuplesKt.to("pic_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZIZ))))));
                            EventCenter.enqueueEvent(event);
                        }
                    }
                    if (i == 0) {
                        C165W c165w2 = c165w;
                        if (!c165w2.v) {
                            c165w2.v = true;
                            if (imageInfo != null) {
                                height = imageInfo.getHeight();
                                width = imageInfo.getWidth();
                            } else {
                                height = 0;
                            }
                            if (!TextUtils.isEmpty(c165w.o) && !TextUtils.isEmpty(c165w.p) && height > 0 && width > 0 && height / width > 0.75f) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("component", "head_image");
                                eventMapBuilderNewBuilder.appendParam("biz_code", c165w.o);
                                eventMapBuilderNewBuilder.appendParam("type", "size");
                                eventMapBuilderNewBuilder.appendParam("poi_id", c165w.p);
                                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1002310c54.LIZJ("poi_experience_report", mapBuilder);
                            }
                        }
                    }
                    c165y.b.setVisibility(8);
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = c165y.a.getHierarchy();
            C165W c165w2 = c165y.c;
            GenericDraweeHierarchy genericDraweeHierarchy = hierarchy;
            Integer num = c165w2.f4244m;
            if (num != null) {
                genericDraweeHierarchy.setFailureImage(num.intValue(), ScalingUtils.ScaleType.CENTER);
            }
            Integer num2 = c165w2.n;
            if (num2 != null) {
                genericDraweeHierarchy.setPlaceholderImage(num2.intValue(), ScalingUtils.ScaleType.CENTER);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c165y.a, new ACListenerS7S0101000_2(i, clickListener, 38));
            c165y.a.setTapListener(new GestureDetector.SimpleOnGestureListener() { // from class: X.0wsN
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent e) {
                    IPoiService.LongClickListener longClickListener2;
                    Uri uri;
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLongPress(e);
                    TransitionPhotoDraweeView transitionPhotoDraweeView2 = c165y.a;
                    if ((transitionPhotoDraweeView2 instanceof ImageView) && (longClickListener2 = longClickListener) != null) {
                        String str = url;
                        File file = null;
                        if (str != null && !str.isEmpty() && (uri = Uri.parse(str)) != null) {
                            if (ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null))) {
                                BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
                                if (resource != null) {
                                    file = ((FileBinaryResource) resource).getFile();
                                }
                            }
                        }
                        longClickListener2.LIZ(transitionPhotoDraweeView2, str, file, i);
                    }
                }
            });
            return;
        }
        if (holder instanceof C20576215Wr) {
            String url2 = this.k.get(i).LIZIZ;
            holder.getClass();
            Intrinsics.checkNotNullParameter(url2, "url");
            ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tye)).LJ(new C20577015Wz(PoiMediaStyle.POI_MEDIA_STYLE_VIDEO.getStyle(), null, null, new C0D6A(null, CollectionsKt__CollectionsKt.mutableListOf(url2), null, 0, 0, null, null), null, null, null));
            return;
        }
        if (holder instanceof PoiVideoVH) {
            final PoiVideoVH poiVideoVH = (PoiVideoVH) holder;
            C207595165e entity = this.k.get(i);
            Map<String, String> map2 = this.s;
            poiVideoVH.getClass();
            Intrinsics.checkNotNullParameter(entity, "entity");
            poiVideoVH.a = entity;
            poiVideoVH.e = entity.LJFF;
            poiVideoVH.b = map2;
            TimonTransmit.android_view_View_post(poiVideoVH.g, new Runnable() { // from class: X.165X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    PoiVideoVH poiVideoVH2 = poiVideoVH;
                    C207595165e c207595165e = poiVideoVH2.a;
                    int i3 = 0;
                    if (c207595165e != null) {
                        i2 = c207595165e.LIZLLL;
                        i3 = c207595165e.LJ;
                    } else {
                        i2 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams = poiVideoVH2.g.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiVideoVH2.g, layoutParams);
                    C840850Wrw.LIZLLL();
                    int iLIZJ = C840850Wrw.LIZJ();
                    int iLIZIZ = C840850Wrw.LIZIZ();
                    if (i2 > 0 && i3 > 0 && iLIZJ > 0 && iLIZIZ > 0) {
                        float f = i2;
                        float f2 = i3;
                        float f3 = f / f2;
                        float f4 = iLIZJ;
                        float f5 = iLIZIZ;
                        if (f3 > f4 / f5) {
                            ViewGroup.LayoutParams layoutParams2 = poiVideoVH2.h.getLayoutParams();
                            layoutParams2.width = -1;
                            layoutParams2.height = (int) (f4 * (f2 / f));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiVideoVH2.h, layoutParams2);
                            return;
                        }
                        float f6 = f5 * f3;
                        ViewGroup.LayoutParams layoutParams3 = poiVideoVH2.h.getLayoutParams();
                        layoutParams3.width = (int) f6;
                        layoutParams3.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiVideoVH2.h, layoutParams3);
                    }
                }
            });
            if (!TextUtils.isEmpty(entity.LJI) && !TextUtils.isEmpty(entity.LIZIZ)) {
                PoiSimPlayerVideoView poiSimPlayerVideoView = poiVideoVH.i;
                StringBuilder sb = StringBuilderCache.get();
                String str = entity.LIZJ;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                String str2 = entity.LJI;
                Intrinsics.checkNotNull(str2);
                sb.append(str2);
                poiSimPlayerVideoView.LIZIZ(StringBuilderCache.release(sb), entity.LJI, entity.LIZIZ);
                poiVideoVH.i.LJIIIZ(poiVideoVH);
                poiVideoVH.i.LIZ(poiVideoVH);
                poiVideoVH.i.setMute(poiVideoVH.f);
                poiVideoVH.i.LJI();
                if (Intrinsics.areEqual(poiVideoVH.i.LIZJ(), Boolean.TRUE) && !entity.LJIIIIZZ) {
                    poiVideoVH.i.LJIIJJI();
                    poiVideoVH.k.setVisibility(4);
                    poiVideoVH.j.setVisibility(4);
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) entity.LJII);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.with(poiVideoVH.itemView.getContext());
            lightenImageRequestBuilderLoad.into(poiVideoVH.j);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiVideoVH.h, new ACListenerS33S0200000_20(entity, poiVideoVH, 75));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiVideoVH.l, new ACListenerS40S0100000_2(poiVideoVH, 3389));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiVideoVH.f11733m, new ACListenerS40S0100000_2(poiVideoVH, 3390));
            return;
        }
        if (!(holder instanceof C20576315Ws)) {
            return;
        }
        ((C20576315Ws) holder).l2(i, this.x, this.k.get(i).LIZIZ);
    }

    public C165W(List itemList, Map map, String str, String str2, boolean z, String str3, Boolean bool, Map map2, int i) {
        Integer numValueOf;
        Map map3 = map2;
        Boolean bool2 = bool;
        String str4 = str3;
        String str5 = str2;
        map = (i & 2) != 0 ? null : map;
        if ((i & 4) != 0) {
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f084de8);
        } else {
            numValueOf = null;
        }
        if ((i & 16) != 0) {
            new Object() { // from class: X.165i
                {
                    new SparseArray();
                }
            };
        }
        str = (i & 32) != 0 ? null : str;
        str5 = (i & 64) != 0 ? null : str5;
        z = (i & 128) != 0 ? false : z;
        str4 = (i & 256) != 0 ? null : str4;
        bool2 = (i & 512) != 0 ? Boolean.FALSE : bool2;
        map3 = (i & 1024) != 0 ? null : map3;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.k = itemList;
        this.l = map;
        this.f4244m = numValueOf;
        this.n = null;
        this.o = str;
        this.p = str5;
        this.q = str4;
        this.r = bool2;
        this.s = map3;
        this.u = AFLambdaS365S0000000_12.get$arr$(595);
        this.w = new LinkedHashMap();
        if (z) {
            this.k.add(new C207595165e(2, 0L, null, 0, 0, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        }
    }
}
