package X;

import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CutBasePostprocessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306341F9h extends RecyclerView.ViewHolder {
    public final Function0<Boolean> a;
    public final Function0<Boolean> b;
    public final boolean c;
    public final InterfaceC707370Ri8 d;
    public final StickerIconOptiConfig e;
    public final boolean f;
    public final boolean g;
    public final Function0<AbstractC1390720mBX> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public final SimpleDraweeView h2() {
        return (SimpleDraweeView) this.i.getValue();
    }

    public final void i2(GenericTemplate genericTemplate) {
        String url;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        HashMap<String, CKGenericTemplateCover> cover_map;
        CKGenericTemplateCover cKGenericTemplateCover;
        float fDip2Px;
        float fDip2Px2;
        Postprocessor c1776660wE1;
        String template_id;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        CKGenericTemplateModel genericTemplateModel2;
        HashMap<String, CKGenericTemplateCover> cover_map2;
        CKGenericTemplateCover cKGenericTemplateCover2;
        if (genericTemplate != null) {
            CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel3 != null && (cover_map2 = genericTemplateModel3.getCover_map()) != null && (cKGenericTemplateCover2 = cover_map2.get("icon")) != null) {
                url = cKGenericTemplateCover2.getUrl();
            } else {
                url = null;
            }
            if (url != null && url.length() != 0 && !this.c && this.g) {
                z = true;
            } else {
                z = false;
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (cover_map = genericTemplateModel.getCover_map()) != null && (cKGenericTemplateCover = cover_map.get("cover")) != null) {
                    url = cKGenericTemplateCover.getUrl();
                }
            }
            if (url != null) {
                if (this.c && this.f) {
                    fDip2Px = UIUtils.dip2Px(50.0f);
                    fDip2Px2 = UIUtils.dip2Px(66.0f);
                } else {
                    fDip2Px = -1.0f;
                    fDip2Px2 = -1.0f;
                }
                SimpleDraweeView simpleDraweeViewH2 = h2();
                Uri uri = Uri.parse(url);
                int i = (int) fDip2Px;
                int i2 = (int) fDip2Px2;
                if ((genericTemplate != null && GenericTemplateExtKt.isEffectTypeOfGenericTemplate(genericTemplate)) || z) {
                    c1776660wE1 = new CutBasePostprocessor();
                } else {
                    c1776660wE1 = new C1776660wE1();
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
                C707350Ri6 c707350Ri6 = new C707350Ri6(this.d);
                InterfaceC707370Ri8 interfaceC707370Ri8 = this.d;
                boolean z2 = this.c;
                if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel2.getTemplate_id();
                } else {
                    template_id = null;
                }
                C707360Ri7 c707360Ri7 = new C707360Ri7(interfaceC707370Ri8, template_id, z2, true);
                Function0<AbstractC1390720mBX> function0 = this.h;
                if (function0 != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                    abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "generic_template"));
                } else {
                    abstractC1390720mBXInvoke = null;
                }
                AVFrescoHelper.bindImage(simpleDraweeViewH2, uri, i, i2, c1776660wE1, config, c707350Ri6, c707360Ri7, abstractC1390720mBXInvoke);
                return;
            }
        }
        h2().setActualImageResource(R.color.transparent);
    }

    public final void j2(Effect effect, boolean z) {
        CutBasePostprocessor cutBasePostprocessor;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        AbstractC1390720mBX abstractC1390720mBXInvoke2;
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        if (str != null) {
            AbstractC1390720mBX abstractC1390720mBX = null;
            if (this.e.getEnable()) {
                SimpleDraweeView simpleDraweeViewH2 = h2();
                Intrinsics.checkNotNullExpressionValue(simpleDraweeViewH2, "<get-ivIcon>(...)");
                AVFresco.FrescoConfig frescoConfig = new AVFresco.FrescoConfig(simpleDraweeViewH2);
                frescoConfig.url(str);
                SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
                frescoConfig.requestListener(new C707360Ri7(this.d, effect.getEffect_id(), this.c, false));
                frescoConfig.controllerListener(new C707350Ri6(this.d));
                if (!NoteTemplateExtKt.isNoteTemplate(effect) && z) {
                    frescoConfig.postprocessor(new CutBasePostprocessor());
                }
                if (this.e.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                } else {
                    frescoConfig.config(Bitmap.Config.ARGB_8888);
                }
                if (this.e.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                AVFresco aVFresco = AVFresco.INSTANCE;
                Function0<AbstractC1390720mBX> function0 = this.h;
                if (function0 != null && (abstractC1390720mBXInvoke2 = function0.invoke()) != null) {
                    abstractC1390720mBXInvoke2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "effect_opt"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke2;
                }
                aVFresco.getClass();
                AVFresco.LIZ(frescoConfig, abstractC1390720mBX);
                return;
            }
            SimpleDraweeView simpleDraweeViewH22 = h2();
            Uri uri = Uri.parse(str);
            if (z) {
                cutBasePostprocessor = new CutBasePostprocessor();
            } else {
                cutBasePostprocessor = null;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            SlipBottomStatus slipBottomStatus2 = C707340Ri5.LIZ;
            C707350Ri6 c707350Ri6 = new C707350Ri6(this.d);
            C707360Ri7 c707360Ri7 = new C707360Ri7(this.d, effect.getEffect_id(), this.c, false);
            Function0<AbstractC1390720mBX> function02 = this.h;
            if (function02 != null && (abstractC1390720mBXInvoke = function02.invoke()) != null) {
                abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "effect"));
            } else {
                abstractC1390720mBXInvoke = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeViewH22, uri, -1, -1, cutBasePostprocessor, config, c707350Ri6, c707360Ri7, abstractC1390720mBXInvoke);
            return;
        }
        h2().setActualImageResource(R.color.transparent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306341F9h(View itemView, Function0 onStickerViewShow, Function0 optimizeForbidIcon, boolean z, InterfaceC707370Ri8 interfaceC707370Ri8, StickerIconOptiConfig iconConfig, boolean z2, boolean z3, Function0 function0) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onStickerViewShow, "onStickerViewShow");
        Intrinsics.checkNotNullParameter(optimizeForbidIcon, "optimizeForbidIcon");
        Intrinsics.checkNotNullParameter(iconConfig, "iconConfig");
        this.a = onStickerViewShow;
        this.b = optimizeForbidIcon;
        this.c = z;
        this.d = interfaceC707370Ri8;
        this.e = iconConfig;
        this.f = z2;
        this.g = z3;
        this.h = function0;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 299));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(itemView, 213));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(itemView, 212));
    }
}
