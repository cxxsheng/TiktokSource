package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.search.common.result.sug.icon.ECSearchSugGuideRobotIcon;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165320gJz {
    public final View LIZ;
    public final ImageView LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final Set<AbstractC1165810gKm> LJ;
    public final ECSearchSugGuideRobotIcon LJFF;

    public C1165320gJz(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View completionView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3);
        this.LIZ = completionView;
        final SmartImageView dynamicIconView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zii);
        this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kbl);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh7);
        View ecomGuideRobotView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hdw);
        this.LIZLLL = ecomGuideRobotView;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Intrinsics.checkNotNullExpressionValue(dynamicIconView, "dynamicIconView");
        linkedHashSet.add(new AbstractC1165810gKm(dynamicIconView) { // from class: X.0gYD
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1165810gKm
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1165810gKm
            public final boolean LIZIZ(SearchSugEntity entity) {
                String specialType;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ = entity.LJ();
                if (super.LIZIZ(entity)) {
                    if (sugExtraInfoLJ == null || (specialType = sugExtraInfoLJ.getSpecialType()) == null) {
                        specialType = "";
                    }
                    if (Intrinsics.areEqual("live", specialType)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1165810gKm
            public final void LIZLLL(SearchSugEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                super.LIZLLL(entity);
                if (this.LIZLLL.getTag() == null) {
                    this.LIZLLL.setTag(Boolean.TRUE);
                    Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(R.drawable.__res_0x7f081a64)).build();
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriBuild);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                    this.LIZLLL.setController(abstractDraweeControllerBuild);
                }
                ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
                int i = AbstractC1165810gKm.LIZJ;
                layoutParams.width = i;
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZLLL, layoutParams);
                this.LIZIZ++;
            }
        });
        linkedHashSet.add(new AbstractC1165810gKm(dynamicIconView) { // from class: X.0gKo
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1165810gKm
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1165810gKm
            public final boolean LIZIZ(SearchSugEntity entity) {
                SugExtraInfo sugExtraInfoLJ;
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (super.LIZIZ(entity) && entity.LJ() != null && (sugExtraInfoLJ = entity.LJ()) != null && sugExtraInfoLJ.getDynamicIcon() != null) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
            @Override // X.AbstractC1165810gKm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "entity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    super.LIZLLL(r9)
                    com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r9.LJ()
                    r1 = 1
                    r6 = 0
                    if (r0 == 0) goto Lb9
                    boolean r0 = r0.getCanUseLongTag()
                    if (r0 != r1) goto Lb9
                    r0 = 1
                L17:
                    r4 = 0
                    if (r0 == 0) goto Lad
                    com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r9.LJ()
                    if (r0 == 0) goto Lbc
                    com.ss.android.ugc.aweme.base.model.UrlModel r7 = r0.getDynamicIconLong()
                L24:
                    if (r7 == 0) goto Lbc
                    java.lang.Integer r0 = r7.getHeight()
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L58
                    java.lang.Integer r0 = r7.getWidth()
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L58
                    int r3 = X.AbstractC1165810gKm.LIZJ
                    float r5 = (float) r3
                    java.lang.Integer r0 = r7.getWidth()
                    int r0 = r0.intValue()
                    float r2 = (float) r0
                    java.lang.Integer r1 = r7.getHeight()
                    java.lang.String r0 = "getHeight(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    float r0 = r1.floatValue()
                    float r2 = r2 / r0
                    float r5 = r5 * r2
                    int r2 = (int) r5
                    if (r2 > 0) goto L5b
                L58:
                    int r3 = X.AbstractC1165810gKm.LIZJ
                    r2 = r3
                L5b:
                    com.bytedance.lighten.loader.SmartImageView r0 = r8.LIZLLL
                    r0.setVisibility(r6)
                    com.bytedance.lighten.loader.SmartImageView r0 = r8.LIZLLL
                    android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                    boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
                    if (r0 == 0) goto L73
                    r4 = r1
                    android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
                    if (r4 == 0) goto L73
                    r4.width = r2
                    r4.height = r3
                L73:
                    boolean r0 = X.C1165310gJy.LJIIIIZZ(r9)
                    if (r0 == 0) goto La2
                    if (r4 == 0) goto L83
                    r0 = 4611686018427387904(0x4000000000000000, double:2.0)
                    int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                    r4.leftMargin = r0
                L83:
                    com.bytedance.lighten.loader.SmartImageView r0 = r8.LIZLLL
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r4)
                    X.08hE r0 = X.C2227308hI.LIZ(r7)
                    com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
                    r1.resize(r2, r3)
                    com.bytedance.lighten.loader.SmartImageView r0 = r8.LIZLLL
                    r1.into(r0)
                    r1.display()
                    int r0 = r8.LIZIZ
                    int r0 = r0 + 1
                    r8.LIZIZ = r0
                    return
                La2:
                    if (r4 == 0) goto L83
                    r0 = 4616189618054758400(0x4010000000000000, double:4.0)
                    int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                    r4.leftMargin = r0
                    goto L83
                Lad:
                    com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r9.LJ()
                    if (r0 == 0) goto Lbc
                    com.ss.android.ugc.aweme.base.model.UrlModel r7 = r0.getDynamicIcon()
                    goto L24
                Lb9:
                    r0 = 0
                    goto L17
                Lbc:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1165830gKo.LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
            }
        });
        linkedHashSet.add(new AbstractC1165810gKm(dynamicIconView) { // from class: X.0gKl
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1165810gKm
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1165810gKm
            public final boolean LIZIZ(SearchSugEntity entity) {
                String specialType;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ = entity.LJ();
                if (super.LIZIZ(entity)) {
                    if (sugExtraInfoLJ == null || (specialType = sugExtraInfoLJ.getSpecialType()) == null) {
                        specialType = "";
                    }
                    if (Intrinsics.areEqual("douyin_hot", specialType)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
            @Override // X.AbstractC1165810gKm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "entity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    super.LIZLLL(r5)
                    com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo r0 = r5.LJ()
                    if (r0 == 0) goto L7c
                    com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getHotIcon()
                L12:
                    r3 = 0
                    if (r1 == 0) goto L4a
                    java.lang.Integer r0 = r1.getHeight()
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L4a
                    java.lang.Integer r0 = r1.getWidth()
                    int r0 = r0.intValue()
                    if (r0 <= 0) goto L4a
                    java.lang.Integer r0 = r1.getWidth()
                    int r2 = r0.intValue()
                    java.lang.Integer r1 = r1.getHeight()
                    java.lang.String r0 = "getHeight(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r0 = r1.intValue()
                    int r2 = r2 / r0
                    float r1 = (float) r2
                    r0 = 1065353216(0x3f800000, float:1.0)
                    float r1 = r1 * r0
                    int r0 = X.AbstractC1165810gKm.LIZJ
                    float r0 = (float) r0
                    float r1 = r1 * r0
                    int r2 = (int) r1
                    if (r2 > 0) goto L4c
                L4a:
                    int r2 = X.AbstractC1165810gKm.LIZJ
                L4c:
                    com.bytedance.lighten.loader.SmartImageView r0 = r4.LIZLLL
                    r0.setVisibility(r3)
                    com.bytedance.lighten.loader.SmartImageView r0 = r4.LIZLLL
                    android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                    java.lang.String r0 = "getLayoutParams(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r1.width = r2
                    com.bytedance.lighten.loader.SmartImageView r0 = r4.LIZLLL
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
                    com.bytedance.lighten.loader.SmartImageView r2 = r4.LIZLLL
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r1 = r0.getApplicationContext()
                    r0 = 2131252756(0x7f085614, float:1.8122195E38)
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                    r2.setImageDrawable(r0)
                    int r0 = r4.LIZIZ
                    int r0 = r0 + 1
                    r4.LIZIZ = r0
                    return
                L7c:
                    r1 = 0
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1165800gKl.LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
            }
        });
        this.LJ = linkedHashSet;
        Intrinsics.checkNotNullExpressionValue(ecomGuideRobotView, "ecomGuideRobotView");
        Intrinsics.checkNotNullExpressionValue(completionView, "completionView");
        this.LJFF = new ECSearchSugGuideRobotIcon(ecomGuideRobotView, completionView);
    }
}
