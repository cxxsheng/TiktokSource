package X;

import Y.ACListenerS1S0201000_2;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.vivo.push.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772210UAu extends RecyclerView.Adapter<C772220UAv> {
    public final Function2<Integer, C0U9G, Unit> a;
    public List<C0U9G> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0U9G> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C772210UAu(Function2<? super Integer, ? super C0U9G, Unit> templateItemClick) {
        Intrinsics.checkNotNullParameter(templateItemClick, "templateItemClick");
        this.a = templateItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (CameraUIUnifyV1.LIZ()) {
            i2 = R.layout.__res_0x7f0d1d33;
        } else {
            i2 = R.layout.__res_0x7f0d1d32;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C772220UAv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String url;
        final String effect_id;
        final boolean z;
        UrlModel icon_url;
        List<String> url_list;
        Effect effect;
        Effect effect2;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        GenericTemplate genericTemplate3;
        CKGenericTemplateModel genericTemplateModel3;
        GenericTemplate genericTemplate4;
        CKGenericTemplateModel genericTemplateModel4;
        HashMap<String, CKGenericTemplateCover> cover_map;
        CKGenericTemplateCover cKGenericTemplateCover;
        C772220UAv holder = (C772220UAv) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C0U9G> list = this.b;
        if (list != null) {
            holder.h.setVisibility(8);
            C0U9G c0u9g = list.get(i);
            String desc = null;
            if (GenericTemplateExtKt.isGenericTemplate(c0u9g.LIZLLL)) {
                Effect effect3 = c0u9g.LIZLLL;
                if (effect3 != null && (genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel4 = genericTemplate4.getGenericTemplateModel()) != null && (cover_map = genericTemplateModel4.getCover_map()) != null && (cKGenericTemplateCover = cover_map.get("cover")) != null) {
                    url = cKGenericTemplateCover.getUrl();
                } else {
                    url = null;
                }
                Effect effect4 = c0u9g.LIZLLL;
                if (effect4 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect4)) != null && (genericTemplateModel3 = genericTemplate3.getGenericTemplateModel()) != null) {
                    effect_id = genericTemplateModel3.getTemplate_id();
                } else {
                    effect_id = null;
                }
                z = true;
            } else {
                Effect effect5 = c0u9g.LIZLLL;
                if (effect5 != null && (icon_url = effect5.getIcon_url()) != null && (url_list = icon_url.getUrl_list()) != null) {
                    url = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
                } else {
                    url = null;
                }
                Effect effect6 = c0u9g.LIZLLL;
                if (effect6 != null) {
                    effect_id = effect6.getEffect_id();
                } else {
                    effect_id = null;
                }
                z = false;
            }
            if (!Intrinsics.areEqual(holder.a.getTag(), url) && StringExtKt.isNotNullOrEmpty(url)) {
                if (z) {
                    SimpleDraweeView simpleDraweeView = holder.a;
                    Uri uri = Uri.parse(url);
                    int iLIZ = C0SOF.LIZ(56);
                    int iLIZ2 = C0SOF.LIZ(72);
                    RequestListener requestListener = new RequestListener() { // from class: X.0UA3
                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public void onProducerEvent(String str, String str2, String str3) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerStart(String str, String str2) {
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestCancellation(String str) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onUltimateProducerReached(String str, String str2, boolean z2) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final boolean requiresExtraMap(String str) {
                            return false;
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.LOAD_COVER_FINISH, effect_id, false, 0, true, false, null, 492);
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.LOAD_COVER_FINISH, effect_id, false, 0, false, false, null, 492);
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.START_LOAD_COVER, effect_id, z, 0, false, false, null, BuildConfig.VERSION_CODE);
                        }
                    };
                    AbstractC1380720lvP abstractC1380720lvP = new AbstractC1380720lvP() { // from class: X.0lvS
                    };
                    abstractC1380720lvP.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_pixel", String.valueOf(ObjectExtKt.toInt(z))));
                    AVFrescoHelper.bindImageWithListener(simpleDraweeView, uri, iLIZ, iLIZ2, requestListener, abstractC1380720lvP);
                } else {
                    SimpleDraweeView simpleDraweeView2 = holder.a;
                    Uri uri2 = Uri.parse(url);
                    int iLIZ3 = C0SOF.LIZ(56);
                    int iLIZ4 = C0SOF.LIZ(72);
                    BasePostprocessor basePostprocessor = new BasePostprocessor() { // from class: X.0wDo
                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                            boolean z2;
                            int width;
                            int width2;
                            Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                            Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                            if (sourceBitmap.getWidth() >= sourceBitmap.getHeight()) {
                                z2 = true;
                                width = sourceBitmap.getHeight();
                            } else {
                                z2 = false;
                                width = sourceBitmap.getWidth();
                            }
                            int i2 = (int) (width / 1.2d);
                            int height = (width - i2) / 2;
                            if (z2) {
                                width2 = (sourceBitmap.getWidth() - i2) / 2;
                            } else {
                                width2 = height;
                                height = (sourceBitmap.getHeight() - i2) / 2;
                            }
                            return CloseableReference.cloneOrNull(bitmapFactory.createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(sourceBitmap, width2, height, i2, i2, null, false)));
                        }
                    };
                    RequestListener requestListener2 = new RequestListener() { // from class: X.0UA3
                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public void onProducerEvent(String str, String str2, String str3) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onProducerStart(String str, String str2) {
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestCancellation(String str) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final void onUltimateProducerReached(String str, String str2, boolean z2) {
                        }

                        @Override // com.facebook.imagepipeline.producers.ProducerListener
                        public final boolean requiresExtraMap(String str) {
                            return false;
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.LOAD_COVER_FINISH, effect_id, false, 0, true, false, null, 492);
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.LOAD_COVER_FINISH, effect_id, false, 0, false, false, null, 492);
                        }

                        @Override // com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z2) {
                            NoteMobUtils.LJJJJLL(TemplateStage.START_LOAD_COVER, effect_id, z, 0, false, false, null, BuildConfig.VERSION_CODE);
                        }
                    };
                    AbstractC1380720lvP abstractC1380720lvP2 = new AbstractC1380720lvP() { // from class: X.0lvS
                    };
                    abstractC1380720lvP2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_pixel", String.valueOf(ObjectExtKt.toInt(z))));
                    AVFrescoHelper.bindImage(simpleDraweeView2, uri2, iLIZ3, iLIZ4, basePostprocessor, null, null, requestListener2, abstractC1380720lvP2);
                }
                holder.a.setTag(url);
            }
            Effect effect7 = c0u9g.LIZLLL;
            if (effect7 != null) {
                desc = effect7.getName();
            }
            if (GenericTemplateExtKt.isGenericTemplate(c0u9g.LIZLLL) && (((effect = c0u9g.LIZLLL) == null || (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (desc = genericTemplateModel2.getTitle()) == null) && ((effect2 = c0u9g.LIZLLL) == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (desc = genericTemplateModel.getDesc()) == null))) {
                desc = "";
            }
            holder.e.setText(desc);
            holder.d.setText(desc);
            holder.itemView.setContentDescription(desc);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0201000_2(i, this, c0u9g, 54));
            if (c0u9g.LIZJ) {
                if (c0u9g.LJ < 100.0f) {
                    holder.f.setVisibility(0);
                    holder.b.setVisibility(8);
                    holder.g.setProcessValue((int) c0u9g.LJ);
                } else {
                    holder.f.setVisibility(8);
                    holder.b.setVisibility(0);
                }
                holder.d.setVisibility(0);
                holder.e.setVisibility(8);
                holder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.white));
                holder.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.white));
                TaskStatus taskStatus = c0u9g.LJII;
                if (taskStatus != null && taskStatus.LJFF()) {
                    holder.i.setVisibility(0);
                    return;
                } else {
                    holder.i.setVisibility(8);
                    return;
                }
            }
            holder.b.setVisibility(8);
            holder.f.setVisibility(8);
            holder.d.setVisibility(8);
            holder.e.setVisibility(0);
            holder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060757));
            holder.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060757));
            holder.i.setVisibility(8);
        }
    }
}
