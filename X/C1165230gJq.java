package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugGoodsIcon;
import com.ss.android.ugc.aweme.discover.commodity.entity.FeedsIconText;
import com.ss.android.ugc.aweme.discover.commodity.entity.SegmentsData;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1165230gJq {
    public final ConstraintLayout LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final Set<AbstractC1164970gJQ> LJ;
    public final SearchSugGoodsIcon LJFF;

    public void LIZIZ() {
    }

    public void LIZJ(int i, SearchSugEntity entity, String str, String str2) {
        Intrinsics.checkNotNullParameter(entity, "entity");
    }

    public Set<AbstractC1164970gJQ> LIZ() {
        return this.LJ;
    }

    public C1165230gJq(View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh2);
        final SmartImageView dynamicIconView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh4);
        final DmtTextView textIconView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zii);
        View completionView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3);
        this.LIZIZ = completionView;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kbl);
        View searchGoodsView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh7);
        this.LIZLLL = searchGoodsView;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Intrinsics.checkNotNullExpressionValue(dynamicIconView, "dynamicIconView");
        linkedHashSet.add(new AbstractC1164970gJQ(dynamicIconView) { // from class: X.0gKp
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1164970gJQ
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1164970gJQ
            public final boolean LIZIZ(SearchSugEntity entity) {
                UrlModel dynamicIcon;
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (super.LIZIZ(entity) && entity.LJ() != null) {
                    SugExtraInfo sugExtraInfoLJ = entity.LJ();
                    String uri = null;
                    if (sugExtraInfoLJ != null && sugExtraInfoLJ.getDynamicIcon() != null) {
                        SugExtraInfo sugExtraInfoLJ2 = entity.LJ();
                        if (sugExtraInfoLJ2 != null && (dynamicIcon = sugExtraInfoLJ2.getDynamicIcon()) != null) {
                            uri = dynamicIcon.getUri();
                        }
                        if (StringExtKt.isNotNullOrEmpty(uri)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
            @Override // X.AbstractC1164970gJQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity r10) {
                /*
                    Method dump skipped, instructions count: 270
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1165840gKp.LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
            }
        });
        linkedHashSet.add(new AbstractC1164970gJQ(dynamicIconView) { // from class: X.0gYC
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1164970gJQ
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1164970gJQ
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

            @Override // X.AbstractC1164970gJQ
            public final void LIZLLL(SearchSugEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                super.LIZLLL(entity);
                if (this.LIZLLL.getTag() == null) {
                    this.LIZLLL.setTag(Boolean.TRUE);
                    Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(R.drawable.search_ic_living)).build();
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriBuild);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                    this.LIZLLL.setController(abstractDraweeControllerBuild);
                }
                ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
                int i = AbstractC1164970gJQ.LIZJ;
                layoutParams.width = i;
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZLLL, layoutParams);
                this.LIZIZ++;
            }
        });
        Intrinsics.checkNotNullExpressionValue(textIconView, "textIconView");
        linkedHashSet.add(new AbstractC1164970gJQ(textIconView) { // from class: X.0gJO
            public final DmtTextView LIZLLL;
            public final List<String> LJ;

            @Override // X.AbstractC1164970gJQ
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(textIconView);
                Intrinsics.checkNotNullParameter(textIconView, "view");
                this.LIZLLL = textIconView;
                this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"douyin_rel_friend_text", "douyin_rel_follow_text", "douyin_rel_fan_text"});
            }

            @Override // X.AbstractC1164970gJQ
            public final boolean LIZIZ(SearchSugEntity entity) {
                String specialType;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ = entity.LJ();
                if (sugExtraInfoLJ == null || (specialType = sugExtraInfoLJ.getSpecialType()) == null) {
                    specialType = "";
                }
                if (super.LIZIZ(entity) && this.LJ.contains(specialType)) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1164970gJQ
            public final void LIZLLL(SearchSugEntity entity) {
                String tagText;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ = entity.LJ();
                if (sugExtraInfoLJ != null && (tagText = sugExtraInfoLJ.getTagText()) != null) {
                    super.LIZLLL(entity);
                    DmtTextView dmtTextView = this.LIZLLL;
                    dmtTextView.setBackground(ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.__res_0x7f0856d7));
                    dmtTextView.setText(tagText);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL.getContext(), R.color.__res_0x7f060198));
                    int iDp2px = UnitUtils.dp2px(3.0d);
                    int iDp2px2 = UnitUtils.dp2px(3.0d);
                    int iDp2px3 = UnitUtils.dp2px(1.0d);
                    int iDp2px4 = UnitUtils.dp2px(1.0d);
                    dmtTextView.setPadding(iDp2px, 0, iDp2px2, 0);
                    Context context = dmtTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (C1163720gHP.LIZ(context)) {
                        dmtTextView.getLayoutParams().height = -2;
                        AnonymousClass0852.LIZIZ(dmtTextView, 11, FeedFontMode.SCALE_115.getValue());
                        dmtTextView.setPadding(iDp2px, iDp2px3, iDp2px2, iDp2px4);
                    }
                    dmtTextView.setVisibility(0);
                    this.LIZIZ++;
                }
            }
        });
        linkedHashSet.add(new AbstractC1164970gJQ(dynamicIconView) { // from class: X.0gKk
            public final SmartImageView LIZLLL;

            @Override // X.AbstractC1164970gJQ
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dynamicIconView);
                Intrinsics.checkNotNullParameter(dynamicIconView, "view");
                this.LIZLLL = dynamicIconView;
            }

            @Override // X.AbstractC1164970gJQ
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
            @Override // X.AbstractC1164970gJQ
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
                    int r0 = X.AbstractC1164970gJQ.LIZJ
                    float r0 = (float) r0
                    float r1 = r1 * r0
                    int r2 = (int) r1
                    if (r2 > 0) goto L4c
                L4a:
                    int r2 = X.AbstractC1164970gJQ.LIZJ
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
                throw new UnsupportedOperationException("Method not decompiled: X.C1165790gKk.LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchSugEntity):void");
            }
        });
        linkedHashSet.add(new AbstractC1164970gJQ(textIconView) { // from class: X.0gL7
            public final DmtTextView LIZLLL;
            public final List<String> LJ;

            @Override // X.AbstractC1164970gJQ
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(textIconView);
                Intrinsics.checkNotNullParameter(textIconView, "view");
                this.LIZLLL = textIconView;
                this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sub_text", "sub_goods", "qrec_newcomer_coupon"});
            }

            @Override // X.AbstractC1164970gJQ
            public final boolean LIZIZ(SearchSugEntity entity) {
                String specialType;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ = entity.LJ();
                if (sugExtraInfoLJ == null || (specialType = sugExtraInfoLJ.getSpecialType()) == null) {
                    specialType = "";
                }
                if (super.LIZIZ(entity) && this.LJ.contains(specialType)) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1164970gJQ
            public final void LIZLLL(SearchSugEntity entity) {
                String feedsIconText;
                List<SegmentsData> segmentsDataList;
                SugExtraInfo sugExtraInfoLJ;
                Map<String, String> trackerExtra;
                SegmentsData segmentsData;
                Intrinsics.checkNotNullParameter(entity, "entity");
                SugExtraInfo sugExtraInfoLJ2 = entity.LJ();
                if (sugExtraInfoLJ2 != null && (feedsIconText = sugExtraInfoLJ2.getFeedsIconText()) != null) {
                    String specialType = null;
                    try {
                        FeedsIconText feedsIconText2 = (FeedsIconText) GsonUtil.getGson().fromJson(feedsIconText, new TypeToken<FeedsIconText>() { // from class: X.0gL8
                        }.getType());
                        if (feedsIconText2 != null && (segmentsDataList = feedsIconText2.getSegmentsDataList()) != null && segmentsDataList.size() > 0) {
                            super.LIZLLL(entity);
                            DmtTextView dmtTextView = this.LIZLLL;
                            dmtTextView.setVisibility(0);
                            if (feedsIconText2.getShowStyle() == 0) {
                                String tagBgColor = feedsIconText2.getTagBgColor();
                                if (tagBgColor != null) {
                                    GradientDrawable gradientDrawable = new GradientDrawable();
                                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tagBgColor));
                                    gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    dmtTextView.setBackground(gradientDrawable);
                                }
                            } else {
                                List<String> gradientColors = feedsIconText2.getGradientColors();
                                if (gradientColors != null && gradientColors.size() <= 3) {
                                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gradientColors, 10));
                                    Iterator<T> it = gradientColors.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(Integer.valueOf(ColorUtils.rgbaStrToArgbInt((String) it.next(), -65536)));
                                    }
                                    GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, CollectionsKt___CollectionsKt.toIntArray(arrayList));
                                    gradientDrawable2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    dmtTextView.setBackground(gradientDrawable2);
                                }
                                dmtTextView.getLayoutParams().height = -2;
                                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), 0, dmtTextView.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            List<SegmentsData> segmentsDataList2 = feedsIconText2.getSegmentsDataList();
                            if (segmentsDataList2 != null && (segmentsData = segmentsDataList2.get(0)) != null) {
                                dmtTextView.setText(segmentsData.getTagText());
                                try {
                                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(segmentsData.getTagTextColor()));
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sug1.sea114", "s", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            if (this.LIZLLL.getVisibility() == 0) {
                                SugExtraInfo sugExtraInfoLJ3 = entity.LJ();
                                if (sugExtraInfoLJ3 != null) {
                                    specialType = sugExtraInfoLJ3.getSpecialType();
                                }
                                if (Intrinsics.areEqual(specialType, "qrec_newcomer_coupon") && (sugExtraInfoLJ = entity.LJ()) != null && (trackerExtra = sugExtraInfoLJ.getTrackerExtra()) != null) {
                                    trackerExtra.put("tag_type", "coupon_new_user");
                                }
                            }
                            this.LIZIZ++;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.sea114", "s", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        this.LJ = linkedHashSet;
        Intrinsics.checkNotNullExpressionValue(searchGoodsView, "searchGoodsView");
        Intrinsics.checkNotNullExpressionValue(completionView, "completionView");
        this.LJFF = new SearchSugGoodsIcon(searchGoodsView, completionView, interfaceC1164900gJJ);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    public void LIZLLL(int i, SearchSugEntity entity, String str, String str2) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        for (AbstractC1164970gJQ icon : LIZ()) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            icon.LIZ.setVisibility(8);
        }
        SearchSugGoodsIcon icon2 = this.LJFF;
        Intrinsics.checkNotNullParameter(icon2, "icon");
        icon2.LIZ.setVisibility(8);
        LIZIZ();
        Iterator<AbstractC1164970gJQ> it = LIZ().iterator();
        while (it.hasNext() && !LJ(it.next(), entity, str, i, str2)) {
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(LJ(this.LJFF, entity, str, i, str2));
        }
        callScope.getCallResult();
        LIZJ(i, entity, str, str2);
        this.LIZ.requestLayout();
    }

    public static boolean LJ(AbstractC1164970gJQ icon, SearchSugEntity entity, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (icon.LIZIZ(entity)) {
            icon.LIZJ(i, entity, str);
            return true;
        }
        return false;
    }
}
