package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.text.Spanned;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.depend.IMarkdownConfig;
import com.larus.business.markdown.api.depend.IMarkdownSettings;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.extplugin.image.ICustomImgLoader;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.api.extplugin.image.ICustomImgWidget;
import com.larus.business.markdown.api.extplugin.image.ImageLoaderInfo;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Etc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299971Etc {
    public static MarkdownService LIZ;

    public static CustomMarkDownInfo LIZIZ(Message message, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060103);
        int iDp2px = UnitUtils.dp2px(context, 2.0d);
        return new CustomMarkDownInfo(0, null, null, null, false, false, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0.0f, 0, 0, 0, null, 0.0f, Float.valueOf(1.0f), 0, 0, null, Integer.valueOf(iDp2px), null, null, null, null, null, null, null, CollectionsKt__CollectionsJVMKt.listOf(new C2298771Erg(message)), null, null, null, null, null, null, -33693761, null);
    }

    public static MarkdownContent LIZ(C1CRP c1crp, String text, boolean z, CustomMarkDownInfo customMarkDownInfo, Map map) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        if (LIZ == null) {
            MarkdownService markdownServiceCreateService = MarkdownService.Companion.createService();
            if (markdownServiceCreateService != null) {
                markdownServiceCreateService.init(C1740710vI2.LIZIZ(), new IMarkdownConfig() { // from class: X.1IML
                    @Override // com.larus.business.markdown.api.depend.IMarkdownConfig
                    public final IMarkdownSettings getMarkdownSettings() {
                        return new IMarkdownSettings() { // from class: X.1IMJ
                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean clearDrawablePoolAfterRender() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean enableCMarkParser() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean enableMarkdownLatexOpt() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean enablePreheatMarkdown() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final Integer getAutoLinkMaxLimit() {
                                return null;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean getBlockLatexEnable() {
                                return true;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final ICitationHandler getCitationHandler() {
                                return null;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final Map<String, HtmlCssStyle> getHtmlStyleClass() {
                                return null;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final Function2<String, OnLatexUrlCallBack, Unit> getLatexFallbackAbility() {
                                return null;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final int getMarkdownLatexPatternStrategy() {
                                return 0;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean getMarkdownStructRenderCache() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean getTexIconReuseEnable() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final List<String> getUnSupportLatexCommandList() {
                                return null;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean isDisableLatex() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean isDisableLatexSplit() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean isLatexFallbackEnable() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean isMarkdownStreamOptimized() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final int markdownDrawableLruCacheSize() {
                                return 20;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean removeSynchronized() {
                                return false;
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final ICustomImgHandler getCustomImgHandler() {
                                return new ICustomImgHandler() { // from class: X.0XIW
                                    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgHandler
                                    public final ICustomImgLoader getCustomImgLoader() {
                                        return new ICustomImgLoader() { // from class: X.0XIY
                                            public boolean LIZ = true;
                                            public boolean LIZIZ;

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final boolean getEnableCustomHandle() {
                                                return this.LIZ;
                                            }

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final boolean getEnableSuccessImgClick() {
                                                return this.LIZIZ;
                                            }

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final void handleSuccessImgClick(ImageLoaderInfo imageLoaderInfo) {
                                                ICustomImgLoader.DefaultImpls.handleSuccessImgClick(this, imageLoaderInfo);
                                            }

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final void setEnableCustomHandle(boolean z2) {
                                                this.LIZ = z2;
                                            }

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final void setEnableSuccessImgClick(boolean z2) {
                                                this.LIZIZ = z2;
                                            }

                                            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgLoader
                                            public final void handle(ImageLoaderInfo info) {
                                                Intrinsics.checkNotNullParameter(info, "info");
                                                View imageView = info.getImageView();
                                                String url = info.getSpan().getUrl();
                                                if (imageView != null) {
                                                    C555440Ljf c555440Ljf = new C555440Ljf((ImageView) imageView);
                                                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                                    frescoLoadParams.LIZLLL = url;
                                                    frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_CROP;
                                                    c555440Ljf.LIZ("cause_CustomSingleImageWidget");
                                                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(info, 2431));
                                                }
                                            }
                                        };
                                    }

                                    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgHandler
                                    public final ICustomImgWidget getWidget(FrameLayout frameLayout, TextView textView, Spanned spanned, ICustomImgSpan iCustomImgSpan) {
                                        return ICustomImgHandler.DefaultImpls.getWidget(this, frameLayout, textView, spanned, iCustomImgSpan);
                                    }
                                };
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final String getCustomizedSingleDollarLatexPattern() {
                                return IMarkdownSettings.DefaultImpls.getCustomizedSingleDollarLatexPattern(this);
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final boolean isMarkdownListBlockOptimized() {
                                return IMarkdownSettings.DefaultImpls.isMarkdownListBlockOptimized(this);
                            }

                            @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                            public final List<ICustomDataHandler> getCustomDataHandlers() {
                                ArrayList arrayList = new ArrayList();
                                getClass();
                                IMLog.i("IMAIMarkdownConfig", String.valueOf(arrayList.size()));
                                return arrayList;
                            }
                        };
                    }
                });
                markdownServiceCreateService.registerLinkResolver(new InterfaceC2298331Eqy() { // from class: X.15Wn
                    @Override // X.InterfaceC2298331Eqy
                    public final boolean LIZLLL(Uri uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        return true;
                    }

                    @Override // X.InterfaceC2298131Eqe
                    public final void LIZIZ(View view, String link) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(link, "link");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resolve: ");
                        sb.append(link);
                        IMLog.LIZIZ("IMMarkdownLinkResolverWithStyle", StringBuilderCache.release(sb));
                        C1726060uuP.LIZJ(link, "markdown_msg_open", "smart_router");
                    }

                    @Override // X.InterfaceC2298331Eqy
                    public final void LIZ(View view, String link, boolean z2) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(link, "link");
                        if (z2) {
                            LIZIZ(view, link);
                        }
                    }
                });
            } else {
                markdownServiceCreateService = null;
            }
            LIZ = markdownServiceCreateService;
        }
        MarkdownService markdownService = LIZ;
        if (markdownService == null) {
            return null;
        }
        return markdownService.createMarkdownContent(c1crp, text, z, customMarkDownInfo, map);
    }
}
