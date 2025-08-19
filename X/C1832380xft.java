package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.ActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.HighlightStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.HintNotice;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832380xft {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DuxTextView textView, String conversationId, HintNotice hintNotice) {
        SpannableStringBuilder spannableStringBuilder;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(hintNotice, "hintNotice");
        final Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String template = hintNotice.getTemplate();
        if (template == null) {
            spannableStringBuilder = null;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(template);
            HashMap<String, HighlightStruct> highlightStructMap = hintNotice.getHighlightStructMap();
            if (highlightStructMap != null) {
                for (Map.Entry<String, HighlightStruct> entry : highlightStructMap.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{{");
                    sb.append(entry.getKey());
                    sb.append("}}");
                    String strRelease = StringBuilderCache.release(sb);
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strRelease, 0, false, 6, (Object) null);
                    int length = strRelease.length() + iIndexOf$default;
                    String name = entry.getValue().getName();
                    if (name == null) {
                        name = "";
                    }
                    spannableStringBuilder.replace(iIndexOf$default, length, (CharSequence) name);
                    String value = entry.getValue().getValue();
                    if (value != null && value.length() != 0 && entry.getValue().getName() != null) {
                        final HighlightStruct value2 = entry.getValue();
                        ClickableSpan clickableSpan = new ClickableSpan(context, value2) { // from class: X.0xfu
                            public final HighlightStruct a;
                            public final int b;
                            public final Context c;

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setColor(this.b);
                                ds.bgColor = 0;
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                try {
                                    IMModuleTag iMModuleTag = IMModuleTag.ROUTE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("CommonHintMessageLinkSpan onclick ");
                                    sb2.append(this.a);
                                    String value3 = null;
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                    HighlightStruct highlightStruct = this.a;
                                    if (highlightStruct != null) {
                                        numValueOf = Integer.valueOf(highlightStruct.getActionType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    int value4 = ActionType.OPEN_SCHEMA.getValue();
                                    if (numValueOf != null && numValueOf.intValue() == value4) {
                                        HighlightStruct highlightStruct2 = this.a;
                                        if (highlightStruct2 != null) {
                                            value3 = highlightStruct2.getValue();
                                        }
                                        C1726060uuP.LIZJ(value3, "common_hint_message_link_schema", "smart_router");
                                        return;
                                    }
                                    C1745020vOz.LJII(this.c, R.string.__res_0x7f114cac, 0, 12);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.hin1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                                    IMModuleTag iMModuleTag2 = IMModuleTag.ERROR;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("CommonHintMessageLinkSpan onclick error");
                                    sb3.append(th.getMessage());
                                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(value2, "linkItem");
                                this.a = value2;
                                this.c = context;
                                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2);
                            }
                        };
                        String name2 = entry.getValue().getName();
                        Intrinsics.checkNotNull(name2);
                        spannableStringBuilder.setSpan(clickableSpan, iIndexOf$default, name2.length() + iIndexOf$default, 33);
                    }
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
    }
}
