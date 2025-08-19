package X;

import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.depend.IMarkdownSettings;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1Etq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300111Etq implements IMarkdownSettings {
    public IMarkdownSettings LIZ;

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean clearDrawablePoolAfterRender() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.clearDrawablePoolAfterRender();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enableCMarkParser() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.enableCMarkParser();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enableMarkdownLatexOpt() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.enableMarkdownLatexOpt();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enablePreheatMarkdown() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.enablePreheatMarkdown();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Integer getAutoLinkMaxLimit() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getAutoLinkMaxLimit();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getBlockLatexEnable() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getBlockLatexEnable();
        }
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final ICitationHandler getCitationHandler() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getCitationHandler();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final List<ICustomDataHandler> getCustomDataHandlers() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getCustomDataHandlers();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final ICustomImgHandler getCustomImgHandler() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getCustomImgHandler();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final String getCustomizedSingleDollarLatexPattern() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getCustomizedSingleDollarLatexPattern();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Map<String, HtmlCssStyle> getHtmlStyleClass() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getHtmlStyleClass();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Function2<String, OnLatexUrlCallBack, Unit> getLatexFallbackAbility() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getLatexFallbackAbility();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final int getMarkdownLatexPatternStrategy() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getMarkdownLatexPatternStrategy();
        }
        return 0;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getMarkdownStructRenderCache() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getMarkdownStructRenderCache();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getTexIconReuseEnable() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getTexIconReuseEnable();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final List<String> getUnSupportLatexCommandList() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.getUnSupportLatexCommandList();
        }
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isDisableLatex() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.isDisableLatex();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isDisableLatexSplit() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.isDisableLatexSplit();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isLatexFallbackEnable() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.isLatexFallbackEnable();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isMarkdownListBlockOptimized() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.isMarkdownListBlockOptimized();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isMarkdownStreamOptimized() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.isMarkdownStreamOptimized();
        }
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final int markdownDrawableLruCacheSize() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.markdownDrawableLruCacheSize();
        }
        return 20;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean removeSynchronized() {
        IMarkdownSettings iMarkdownSettings = this.LIZ;
        if (iMarkdownSettings != null) {
            return iMarkdownSettings.removeSynchronized();
        }
        return false;
    }
}
