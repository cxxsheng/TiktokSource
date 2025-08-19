package X;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.depend.IMarkdownConfig;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import com.larus.business.markdown.impl.MarkdownServiceImpl;
import io.noties.markwon.inject.IInjectParser;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;

/* renamed from: X.1Ets, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300131Ets implements MarkdownService {
    public static final C2300131Ets LIZIZ = new C2300131Ets();
    public final /* synthetic */ MarkdownServiceImpl LIZ = new MarkdownServiceImpl();

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void clearMarkdownDrawableCachePool() {
        this.LIZ.clearMarkdownDrawableCachePool();
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final IMarkwonStruct createCacheMarkwonStruct(Context context, Integer num, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return this.LIZ.createCacheMarkwonStruct(context, num, customMarkDownInfo, map, z);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final MarkdownContent createMarkdownContent(Context context, int i, String text, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, CharSequence charSequence, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return this.LIZ.createMarkdownContent(context, i, text, z, customMarkDownInfo, iMarkwonStruct, charSequence, map);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    @Deprecated(message = "尽量使用不包含TextView的同名类")
    public final MarkdownContent createMarkdownContent(IMarkdownTextView iMarkdownTextView, String text, boolean z, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return this.LIZ.createMarkdownContent(iMarkdownTextView, text, z, customMarkDownInfo, map);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final MarkdownContent createMarkdownContentFromNode(Context context, int i, Node node, boolean z, CustomMarkDownInfo customMarkDownInfo, CharSequence charSequence, Map<String, ? extends Object> map, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return this.LIZ.createMarkdownContentFromNode(context, i, node, z, customMarkDownInfo, charSequence, map, iMarkwonStruct, function1);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final Node createMarkdownNode(Context context, String content, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        return this.LIZ.createMarkdownNode(context, content, z, customMarkDownInfo, iMarkwonStruct, function1);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void createMarkdownWidget(Context context, int i, boolean z, Node rootNode, ViewGroup viewGroup, Node node, List<? extends IMarkdownWidgetHandler> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ.createMarkdownWidget(context, i, z, rootNode, viewGroup, node, list);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final List<Node> createMarkdownWidgets(Context context, int i, Node markdownRootNode, boolean z, boolean z2, CustomMarkDownInfo customMarkDownInfo, ViewGroup viewGroup, List<? extends Node> list, List<? extends IMarkdownWidgetHandler> list2, boolean z3, IMarkwonStruct iMarkwonStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownRootNode, "markdownRootNode");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return this.LIZ.createMarkdownWidgets(context, i, markdownRootNode, z, z2, customMarkDownInfo, viewGroup, list, list2, z3, iMarkwonStruct);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final String formatCopyText(MarkdownContent markdownContent) {
        Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
        return this.LIZ.formatCopyText(markdownContent);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final String getNodeReportName(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return this.LIZ.getNodeReportName(node);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void init(Application context, IMarkdownConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.init(context, config);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void registerInjectParser(IInjectParser iInjectParser) {
        this.LIZ.registerInjectParser(iInjectParser);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void registerLinkResolver(InterfaceC2298331Eqy resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.LIZ.registerLinkResolver(resolver);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public final void registerLinkResolver(Function3<? super View, ? super String, ? super Boolean, Unit> resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.LIZ.registerLinkResolver(resolver);
    }
}
