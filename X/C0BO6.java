package X;

import Y.ACListenerS7S0300000_6;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.SimpleTextTemplateStickerView;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0BO6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BO6 extends AbstractC288060BAr<C733600SjL> {
    public final View a;
    public final InterfaceC288020BAn b;
    public final SimpleTextTemplateStickerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BO6(View view, InterfaceC288020BAn interfaceC288020BAn) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = interfaceC288020BAn;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SimpleTextTemplateStickerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC288060BAr
    public final void h2(BaseSticker baseSticker, boolean z) {
        Typeface typeface;
        C733600SjL sticker = (C733600SjL) baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.a.setSelected(z);
        SimpleTextTemplateStickerView simpleTextTemplateStickerView = this.c;
        TextTemplateStickerModel config = sticker.L.LIZIZ;
        simpleTextTemplateStickerView.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        simpleTextTemplateStickerView.setMaxLines(1);
        simpleTextTemplateStickerView.setEllipsize(TextUtils.TruncateAt.END);
        List<TextContent> textList = config.getTextList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textList, 10));
        Iterator<T> it = textList.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextContent) it.next()).getValue());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        simpleTextTemplateStickerView.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "\n", "", false, 4, (Object) null), " ", "", false, 4, (Object) null));
        simpleTextTemplateStickerView.setTextSize(1, 11.0f);
        if (!TextUtils.isEmpty(config.getFontType()) && (typeface = (Typeface) C0T3F.LIZIZ.get(config.getFontType())) != null) {
            simpleTextTemplateStickerView.setTypeface(typeface);
        }
        simpleTextTemplateStickerView.setTextColor(-1);
        simpleTextTemplateStickerView.a = config;
        simpleTextTemplateStickerView.invalidate();
        View view = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS7S0300000_6(view, this, sticker, 60));
    }
}
