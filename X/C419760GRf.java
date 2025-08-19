package X;

import Y.ACListenerS6S0201000_9;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419760GRf extends PagerAdapter {
    public final Context a;
    public final InspireCategory b;
    public final Function1<String, Unit> c;
    public final Function0<AiProfileModelResponse> d;
    public final Function0<Unit> e;
    public final Function0<AiPortraitModelListResponse> f;
    public final List<InterfaceC419050GOm> g;
    public int h;
    public final C0GS8 i;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    public final int LJJ() {
        return ((ArrayList) this.g).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (((ArrayList) this.g).size() <= 1) {
            return ((ArrayList) this.g).size();
        }
        return 512;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        String stickerIdImpl;
        String strM807getTaskIdImpl;
        List<String> urlListImpl;
        String str;
        List<AigcResource> list;
        List<String> listEmptyList;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(container, "container");
        int iLJJ = i % LJJ();
        SmartImageView smartImageView = new SmartImageView(container.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
        InterfaceC419050GOm interfaceC419050GOm = (InterfaceC419050GOm) CollectionsKt___CollectionsKt.getOrNull(this.g, iLJJ);
        if (interfaceC419050GOm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS6S0201000_9(this, iLJJ, smartImageView, 0));
            List<AigcResource> list2 = null;
            if (interfaceC419050GOm instanceof C419070GOo) {
                NewFaceStickerBean effect = ((C419070GOo) interfaceC419050GOm).LIZ.getEffect();
                if (effect == null || (urlModel = effect.effectCover) == null || (listEmptyList = urlModel.getUrlList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(listEmptyList));
                lightenImageRequestBuilderLoad.callerId("AIPortraitProfileActivity");
                lightenImageRequestBuilderLoad.with(this.a);
                lightenImageRequestBuilderLoad.LJII = true;
                lightenImageRequestBuilderLoad.LJIIIZ = true;
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                lightenImageRequestBuilderLoad.LIZJ();
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            } else if (interfaceC419050GOm instanceof C419060GOn) {
                ArrayList arrayList = new ArrayList();
                C419060GOn c419060GOn = (C419060GOn) interfaceC419050GOm;
                Map<String, List<AigcResource>> resourceMapImpl = c419060GOn.LIZ.getResourceMapImpl();
                if (resourceMapImpl != null && (list = resourceMapImpl.get(AIGCResourceMapKey.COVER_IMAGES.getValue())) != null) {
                    list2 = list;
                } else {
                    Map<String, List<AigcResource>> resourceMapImpl2 = c419060GOn.LIZ.getResourceMapImpl();
                    if (resourceMapImpl2 != null) {
                        list2 = resourceMapImpl2.get(AIGCResourceMapKey.IMAGES.getValue());
                    }
                }
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        UrlStruct urlImpl = ((AigcResource) it.next()).getUrlImpl();
                        if (urlImpl != null && (urlListImpl = urlImpl.getUrlListImpl()) != null && (str = urlListImpl.get(0)) != null) {
                            arrayList.add(str);
                        }
                    }
                }
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || ((((stickerIdImpl = c419060GOn.LIZ.getStickerIdImpl()) == null || StringsKt__StringsKt.isBlank(stickerIdImpl)) && (stickerIdImpl = c419060GOn.LIZ.getUgcStickerIdImpl()) == null) || (strM807getTaskIdImpl = c419060GOn.LIZ.m807getTaskIdImpl()) == null)) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(arrayList));
                    lightenImageRequestBuilderLoad2.callerId("AIPortraitProfileActivity");
                    lightenImageRequestBuilderLoad2.with(this.a);
                    lightenImageRequestBuilderLoad2.LJII = true;
                    lightenImageRequestBuilderLoad2.LJIIIZ = true;
                    lightenImageRequestBuilderLoad2.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                    lightenImageRequestBuilderLoad2.LIZJ();
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad2.into(smartImageView);
                    lightenImageRequestBuilderLoad2.display(this.i);
                } else {
                    Iterator<T> it2 = iAICreationQueueServiceAiCreationQueueService.getPreloadImageList(arrayList, stickerIdImpl, strM807getTaskIdImpl).iterator();
                    while (it2.hasNext()) {
                        File file = new File((String) it2.next());
                        if (file.exists() && file.length() > 0) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.fromFile(file));
                            lightenImageRequestBuilderLIZJ.callerId("AIPortraitProfileActivity");
                            lightenImageRequestBuilderLIZJ.with(this.a);
                            lightenImageRequestBuilderLIZJ.LJII = true;
                            lightenImageRequestBuilderLIZJ.LJIIIZ = true;
                            lightenImageRequestBuilderLIZJ.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                            lightenImageRequestBuilderLIZJ.LIZJ();
                            lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLIZJ.into(smartImageView);
                            lightenImageRequestBuilderLIZJ.display(this.i);
                            break;
                        }
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad22 = Lighten.load(new BaseImageUrlModel(arrayList));
                    lightenImageRequestBuilderLoad22.callerId("AIPortraitProfileActivity");
                    lightenImageRequestBuilderLoad22.with(this.a);
                    lightenImageRequestBuilderLoad22.LJII = true;
                    lightenImageRequestBuilderLoad22.LJIIIZ = true;
                    lightenImageRequestBuilderLoad22.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                    lightenImageRequestBuilderLoad22.LIZJ();
                    lightenImageRequestBuilderLoad22.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad22.into(smartImageView);
                    lightenImageRequestBuilderLoad22.display(this.i);
                }
            }
        }
        container.addView(smartImageView);
        return smartImageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if ((object instanceof SmartImageView) && (view = (View) object) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0GS8] */
    public C419760GRf(Context context, InspireCategory category, Function1<? super String, Unit> onClickLoraWall, Function0<AiProfileModelResponse> aiLoraPortraitModelProvider, Function0<Unit> loraWallFirstShow, Function0<AiPortraitModelListResponse> aiLoraMultiPortraitModelListProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(onClickLoraWall, "onClickLoraWall");
        Intrinsics.checkNotNullParameter(aiLoraPortraitModelProvider, "aiLoraPortraitModelProvider");
        Intrinsics.checkNotNullParameter(loraWallFirstShow, "loraWallFirstShow");
        Intrinsics.checkNotNullParameter(aiLoraMultiPortraitModelListProvider, "aiLoraMultiPortraitModelListProvider");
        this.a = context;
        this.b = category;
        this.c = onClickLoraWall;
        this.d = aiLoraPortraitModelProvider;
        this.e = loraWallFirstShow;
        this.f = aiLoraMultiPortraitModelListProvider;
        this.g = new ArrayList();
        this.i = new DummyImageDisplayListener() { // from class: X.0GS8
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                this.LIZIZ.e.invoke();
            }
        };
    }
}
