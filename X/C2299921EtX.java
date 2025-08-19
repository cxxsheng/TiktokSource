package X;

import androidx.core.util.PatternsCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Link;

/* renamed from: X.1EtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2299921EtX implements InterfaceC2299401Esh {
    public static final Pattern LIZ;

    static {
        Pattern pattern = PatternsCompat.IP_ADDRESS;
        if (pattern == null) {
            Intrinsics.throwNpe();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(https?:\\/\\/)?");
        sb.append('(');
        sb.append("[a-zA-Z@]+(\\.[-\\da-zA-Z@:]+)*\\.([a-zA-Z]{2,6})");
        sb.append('|');
        sb.append(pattern);
        sb.append(')');
        sb.append("(:\\d+)?");
        sb.append("(\\/[\\da-zA-Z-%\\$.~:_()+!]*)*");
        sb.append("(\\?[\\da-zA-Z-@%.&()=+!{}|;^_]*)?");
        sb.append("(#[\\da-zA-Z-@%.&()=+!{}|;^_]*)?");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
        Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(\"$scheme…ort$path$query$fragment\")");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    @Override // X.InterfaceC2299401Esh
    public void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, String str, int i) {
        SpanFactory spanFactoryLIZ = ((C2299831EtO) interfaceC2299621Et3.LJJIIZI().LJFF).LIZ(Link.class);
        if (spanFactoryLIZ != null) {
            Matcher matcher = LIZ.matcher(str);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                String strGroup = matcher.group();
                if (!PatternsCompat.EMAIL_ADDRESS.matcher(strGroup).find()) {
                    RenderProps renderPropsLJJI = interfaceC2299621Et3.LJJI();
                    Intrinsics.checkExpressionValueIsNotNull(renderPropsLJJI, "visitor.renderProps()");
                    C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                    Intrinsics.checkExpressionValueIsNotNull(c2299081EsBBuilder, "visitor.builder()");
                    renderPropsLJJI.LIZJ(CoreProps.LJI, strGroup);
                    C2299081EsB.LJFF(c2299081EsBBuilder, spanFactoryLIZ.getSpans(interfaceC2299621Et3.LJJIIZI(), renderPropsLJJI), iStart + i, iEnd + i);
                }
            }
        }
    }
}
