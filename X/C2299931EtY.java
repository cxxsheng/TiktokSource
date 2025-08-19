package X;

import androidx.core.util.PatternsCompat;
import com.GlobalProxyLancet;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.commonmark.node.Link;

/* renamed from: X.1EtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299931EtY extends C2300001Etf {
    public final Integer LIZ;

    public C2299931EtY(Integer num) {
        this.LIZ = num;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configure(InterfaceC2221811Bqq registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        new InterfaceC2221801Bqp() { // from class: X.1EtV
            @Override // X.InterfaceC2221801Bqp
            public final void LIZ(MarkwonPlugin markwonPlugin) {
                C2299211EsO corePlugin = (C2299211EsO) markwonPlugin;
                Intrinsics.checkNotNullParameter(corePlugin, "corePlugin");
                final Integer num = this.LIZ.LIZ;
                ((ArrayList) corePlugin.LIZ).add(new C2299921EtX(num) { // from class: X.1EtW
                    public static final Pattern LIZJ;
                    public final Integer LIZIZ;

                    static {
                        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-Z]*\\.[a-zA-Z]*");
                        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(\"[a-zA-Z]*\\\\.[a-zA-Z]*\")");
                        LIZJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    }

                    {
                        this.LIZIZ = num;
                    }

                    @Override // X.C2299921EtX, X.InterfaceC2299401Esh
                    public final void LIZ(InterfaceC2299621Et3 visitor, String text, int i) {
                        SpanFactory spanFactoryLIZ;
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(text, "text");
                        if ((this.LIZIZ != null && text.length() > this.LIZIZ.intValue()) || (spanFactoryLIZ = ((C2299831EtO) visitor.LJJIIZI().LJFF).LIZ(Link.class)) == null) {
                            return;
                        }
                        Matcher matcher = C2299921EtX.LIZ.matcher(text);
                        while (matcher.find()) {
                            int iStart = matcher.start();
                            int iEnd = matcher.end();
                            String url = matcher.group();
                            Intrinsics.checkNotNullExpressionValue(url, "url");
                            if (!StringsKt__StringsJVMKt.startsWith$default(url, "@", false, 2, null) && !LIZJ.matcher(url).matches() && !PatternsCompat.EMAIL_ADDRESS.matcher(url).find()) {
                                RenderProps renderPropsLJJI = visitor.LJJI();
                                Intrinsics.checkNotNullExpressionValue(renderPropsLJJI, "visitor.renderProps()");
                                C2299081EsB c2299081EsBBuilder = visitor.builder();
                                Intrinsics.checkNotNullExpressionValue(c2299081EsBBuilder, "visitor.builder()");
                                renderPropsLJJI.LIZJ(CoreProps.LJI, url);
                                Prop<String> prop = C2299221EsP.LIZJ;
                                prop.getClass();
                                renderPropsLJJI.LIZLLL(prop);
                                C2299081EsB.LJFF(c2299081EsBBuilder, spanFactoryLIZ.getSpans(visitor.LJJIIZI(), renderPropsLJJI), iStart + i, iEnd + i);
                            }
                        }
                    }
                });
            }
        }.LIZ(((C2221791Bqo) registry).LIZJ(C2299211EsO.class));
    }
}
